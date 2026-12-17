About Project :-
This project is about managing the prices of different cycle parts.
Earlier, the prices of cycle components were maintained in Excel sheets. Whenever prices changed, the sales team had to update the Excel sheet and share it with salespeople.
So, I am developing this system to make price management easier. The sales team can manage cycles and their components, and salespeople can check the latest prices.


Features:-

  - User registration
  - Password encryption using BCrypt
  - Login authentication using Spring Security and HTTP Basic
  - Different access for Sales Team and Salesperson
  - Add and view cycle details
  - Add and view cycle components
  - Update component prices
  - Delete cycles and components
  - Automatically calculate 18% tax
  - Salesperson can enter discount percentage and get the updated final price
  - Password is not displayed in API responses


Technologies Used :-

 - Java
 - Spring Boot
 - Spring Security
 - Spring Data JPA
 - MySQL
 - Maven
 - Postman
 - Git and GitHub


Project Structure :-

  I have divided the backend into different packages:
   - Entity: Contains User, Cycle and Component classes.
   - Repository: Used for database operations.
   - Service: Contains the logic of the application.
   - Controller: Handles API requests.
   - Security: Handles authentication and role-based access.


User Roles :-

 1) Sales Team
   - Add and delete cycles.
   - Add and delete components.
   - Update component prices.
   - Manage users.

 2) Salesperson
   - View cycle details.
   - View component details and prices.
   - Calculate final price by entering a discount percentage.


Additional Features :- 
    
    Apart from the features mentioned in the document, I have also implemented a few additional features to improve the application's functionality and security.

  1) Tax and Discount Calculation 
   - The original document did not include tax and discount features. I added automatic 18% tax calculation and discount calculation to get the final component price.

  2) User Registration
   - I created AuthController and AuthService to handle user registration and save user details in the database.

  3) Security Configuration
   - I created SecurityConfig to implement HTTP Basic Authentication and role-based authorization for Sales Team and Salesperson.

  4) Password Protection
   - I used BCrypt to encrypt passwords before storing them and added password protection so they are not displayed in API responses.