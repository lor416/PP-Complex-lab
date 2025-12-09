# PP-Complex-lab
This assignment involves using the results of the previous XML assignment as the back-end. Information about books is stored in a file library.xml
1. Develop a web application for two categories (roles) of users: Librarian; Reader.
2. Access to the application is closed for anonymous users, they are immediately sent for registration or logging (if they are already registered). User data (accounts) should be stored either in a database table(s) (MySQL, Access, etc.), or in a separate XML document(s).
3. After logging into the application, users of different categories (roles) should receive different opportunities for further work (different HTML pages).
   
3.1 The librarian. Menu with items 

3.1.1. Output of all information about books in the form of a table

3.1.2. Adding a new book

3.1.3 Revaluation of individual books (price change)

3.1.4. Emulating the delivery of a book to the reader. It is expressed by reducing the number of copies of the book available by one unit; by recording information about the issued book in the reader's account.

3.1.5 Viewing the list of readers and accounts of each of them

3.2 The reader. Menu with items

3.2.1. Output of all information about books in the form of a table

3.2.2. Book search by author; book search by year of publication; book search by category.

3.2.3 Viewing your account.

Remarks. 
1. It is mandatory to use the XML technology stack (DOM/SAX/StAX parser, XPath, XSD/DTD, etc.).
2. To organize the web interface, it is allowed (recommended) to use additional third-party tools, such as Spring Boot (https://spring.io/quickstart ).
