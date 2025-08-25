# E-commerce Console Application

This is a Java-based console application with a Swing GUI for login and registration, simulating an e-commerce system. It supports both regular members and administrators, offering different functionalities based on the user role.

## Features

### Member Features
- **User Authentication**: Login and register new accounts.
- **Product Browsing**: View products categorized into Footwear, Clothes, and Accessories.
- **Shopping Cart**: Add, remove, and clear items from the cart.
- **Order Placement**: Select items from the cart to place an order.
- **Order History**: View past orders.
- **Payment**: Make payments for orders.

### Admin Features
- **Promo Management**: Add, remove, and display promotions.
- **Product Management**: Add, remove, and display products across different categories (Accessories, Footwear, Clothes).
- **Reporting**:
    - Top Selling Products
    - Monthly Sales Revenue
    - Top Active Customers
    - Type of Payment analysis

## Technologies Used

- Java
- Swing (for Login/Registration GUI)
- File I/O (for data persistence)

## Setup and Installation

1. **Clone the repository:**
   ```bash
   git clone [repository_url]
   ```
2. **Compile the Java files:**
   Navigate to the project directory and compile all `.java` files.
   ```bash
   javac *.java
   ```
3. **Run the application:**
   ```bash
   java Main
   ```

## File Structure

- `Main.java`: Contains the main application logic, including GUI setup for login/registration and console-based menus for member and admin functionalities.
- `Accessories.java`, `Clothes.java`, `Footwear.java`: Product classes extending a base `Product` class.
- `Cart.java`: Manages shopping cart operations.
- `CreditCard.java`, `Ewallet.java`, `Payment.java`: Handle payment processing.
- `Member.java`: Manages user accounts and authentication.
- `Order.java`, `ProductLine.java`: Handle order creation and product lines within orders.
- `Promo.java`: Manages promotional offers.
- `.txt` files (e.g., `accessories.txt`, `cartLine.txt`, `clothes.txt`, `footwear.txt`, `member.txt`, `order.txt`, `orderLine.txt`, `payment.txt`, `promo.txt`): Used for data persistence.

## Usage

1. **Login/Register**: Upon starting the application, you will be presented with a Swing GUI for login or registration.
2. **Member Actions**:
   - After logging in as a member, you can browse products, add them to your cart, manage your cart, place orders, and view your order history.
3. **Admin Actions**:
   - After logging in as an administrator (using the "ADMIN" username and a valid password), you can manage promotions, products, and generate various sales reports.

## Contributing

Feel free to fork this repository and submit pull requests.

## License

This project is open-source and available under the [MIT License](LICENSE).