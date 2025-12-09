package org.example.library4.service;

import org.example.library4.model.User;
import org.springframework.stereotype.Service;
import org.example.library4.model.Role;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Service
public class XmlUserService {

    private static final String XML_FILE = "users.xml";
    private List<User> users = new ArrayList<>();

    public XmlUserService() {
        loadUsers();
    }

    private void loadUsers() {
        try {
            File file = new File(XML_FILE);
            if (file.exists()) {
                JAXBContext context = JAXBContext.newInstance(UsersWrapper.class);
                Unmarshaller unmarshaller = context.createUnmarshaller();
                UsersWrapper wrapper = (UsersWrapper) unmarshaller.unmarshal(file);
                users = wrapper.getUsers();
            } else {
                // Тестовые пользователи
                users.add(new User("admin", "admin", Role.LIBRARIAN));
                users.add(new User("user", "user", Role.VISITOR));
                saveUsers();
            }
        } catch (Exception e) {
            System.err.println("Ошибка загрузки: " + e.getMessage());
        }
    }

    public void saveUsers() {
        try {
            JAXBContext context = JAXBContext.newInstance(UsersWrapper.class);
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

            UsersWrapper wrapper = new UsersWrapper();
            wrapper.setUsers(users);

            marshaller.marshal(wrapper, new File(XML_FILE));
        } catch (Exception e) {
            System.err.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    public void registerUser(User user) {
        users.add(user);
        saveUsers();
    }

    public User findUser(String username) {
        return users.stream()
                .filter(u -> u.getUsername().equals(username))
                .findFirst()
                .orElse(null);
    }

    public boolean userExists(String username) {
        return findUser(username) != null;
    }

    // Обёртка для XML
    @jakarta.xml.bind.annotation.XmlRootElement(name = "users")
    public static class UsersWrapper {
        private List<User> users;

        @jakarta.xml.bind.annotation.XmlElement(name = "user")
        public List<User> getUsers() { return users; }
        public void setUsers(List<User> users) { this.users = users; }
    }
}