import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.InputMismatchException;
import java.util.Scanner;

import java.awt.*;
import java.awt.event.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.*;

public class Main {

    public static final Color DARK_GREEN = new Color(0, 153, 0);
    private static final Object lock = new Object();
    private static boolean buttonPressed = false;


    private static JFrame loginFrame;
    private static JFrame registerFrame;
    private static Font labelFont = new Font("Comic Sans MS", Font.BOLD, 40);
    private static JLabel loginLabel;
    private static JLabel registerLabel;

    private static JLabel userLabel;
    private static JTextField userText;
    private static JLabel pwdLabel;
    private static JPasswordField pwdText;
    private static JButton loginBtn;
    private static JLabel successLogin;
    private static JButton registerBtn;
    private static JButton returnLoginBtn;

    private static JLabel phoneLabel;
    private static JTextField phoneText;
    private static JLabel gmailLabel;
    private static JTextField gmailText;
    private static JLabel validation;
    private static Member loginMember;

    public static void cls(){
        System.out.flush();
    }

    public static void cartLogo()
    {
        System.out.println("--------------------CART PAGE--------------------");
        System.out.printf("                    ----  \n");
        System.out.printf("                   /  \n");
        System.out.printf(" _________________/  \n");
        System.out.printf(" \\---------------/    \n");
        System.out.printf("  \\-------------/    \n");
        System.out.printf("   \\-----------/    \n");
        System.out.printf("    -----------\n");
        System.out.printf("    O          O\n");
        System.out.printf("\033[0m");
    }
    public static void logo(){
        System.out.printf("\n");
        System.out.println("  __     __      _________         __");
        System.out.println(" /  \\___/  \\    |____|____|     __|  |");
        System.out.println("/           \\   |    |    |    |  |  |___");
        System.out.println("\\/|       |\\/   |    |    |    |  |___   )   ");
        System.out.println("  |       |     |   / \\   |    (      )MM");
        System.out.println("  |_______|     |__/   \\__|     MMMMMM");
        System.out.println("-----------------------------------------------------------------\n\t\t\tWelcome\n-----------------------------------------------------------------");        
    }

    public static void main (String[] args)
    {
        Scanner scan = new Scanner(System.in);
        Product productObj = new Accessories();
        Clothes clothesObj = new Clothes();
        Footwear footwearObj = new Footwear();
        Promo promoObj = new Promo();


        //LOGIN/REGISTER
        int selection;
        boolean isAdmin, isInvalid;

        do {
            //LOOP FOR LOGIN/REGISTER MENU
            do {
                buttonPressed = false;
                selection = 0;
                loginMember = null; //CHECK IF USER SUCCESSFULLY LOGIN OR PRESS BACK
                isAdmin = false;
                isInvalid = false;

                SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        loginPage();
                    }
                });
        
                // Wait for the button press
                synchronized (lock) {
                    while (!buttonPressed) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }if(loginMember == null){
                    System.out.println("\nLogin fail");
                } else {
                    System.out.println("\nSuccessfully logged in as " + loginMember.getMemName());
                    System.out.println(loginMember);
                }


            } while (loginMember == null);
                    // USER NOT LOGIN
            logo();

            //CHECK IF THE ACCOUNT IS ADMIN
            if (loginMember.getMemID().equals("ADMIN"))
            {
                System.out.println("-----------YOU ARE NOW AN ADMIN-----------");
                isAdmin = true;
            }
            //Member memberObj = new Member(loginMemberID);
            Cart cartObj = new Cart(loginMember);
            Order orderObj = new Order(loginMember);
            //IF USER (NORMAL ACCOUNT) CHOOSES LOGIN OR REGISTER, SYSTEM WILL PROCEED USER TO ORDER SECTION
            if (isAdmin == false)
            {
            
                do {
                    isInvalid = false;

                    //PROMPT ORDER SECTION MENU
                    try{
                        System.out.print("\n1. Products\n2. Cart\n3. Order History\n0. Logout\nYour selection: ");
                        selection = scan.nextInt();
                    }
                    catch (Exception e){
                        System.out.println( "You can only enter Integer!\n");
                        isInvalid = true;
                        scan.nextLine();
                        continue;
                    }


                    if (selection == 1) //PRODUCT PAGE
                    {
                        do {//LOOP WHEN USER PRESS BACK
                            //CHOOSE PRODUCT CATEGORY
                            isInvalid = false;
                            try{
                                System.out.print("\nCategory:\n1. Footwear\n2. Clothes\n3. Accessories\n0. Back\nYour selection: ");
                                selection = scan.nextInt();
                            }
                            catch (Exception e){
                                scan.nextLine();
                                isInvalid = true;
                            }
                            
                            if (isInvalid == true){
                                System.out.println( "Invalid selection");
                                continue;
                            }

                            if (selection == 1)
                            {
                                footwearObj.displayProductDetails();
                            }
                            else if (selection == 2)
                            {
                                clothesObj.displayProductDetails();
                            }
                            else if (selection == 3)
                            {
                                productObj.displayProductDetails();
                            }
                            else if (selection == 0)
                            {
                                break;
                            }
                            else
                            {
                                System.out.print("\nInvalid selection\n");
                                isInvalid = true;
                                continue;
                            }

                            //PROMPT ADD TO CART
                            do {
                                isInvalid = false;
                                try{
                                    System.out.print("\nDo you want to add to cart? (1. Yes, 0. Back)\nYour selection: ");
                                    selection = scan.nextInt();
                                }
                                catch (Exception e){
                                    System.out.println( "\nInvalid selection\n");
                                    scan.nextLine();
                                    isInvalid = true;
                                }

                                if (isInvalid == true){
                                    continue;
                                }

                                if (selection == 1)
                                {
                                    addItem(loginMember);
                                    selection = 0;
                                }
                                else if (selection == 0)
                                {
                                    break;
                                }
                                else
                                {
                                    System.out.println( "\nInvalid selection\n");
                                    isInvalid = true;
                                    continue;
                                }
                            } while (isInvalid == true);
                            
                            

                        } while(isInvalid == true || selection == 0);
                    }
                    else if (selection == 2) //CART PAGE
                    {
                        cartLogo();
                        do {//LOOP WHEN USER PRESS BACK
                            isInvalid = false;
                            scan.nextLine();
                            try{
                                System.out.print("1. Remove product\n2. Clear cart\n3. Order\n4. Display cart\n0. Back\nYour selection: ");
                                selection = scan.nextInt();
                            }
                            catch (Exception e){
                                System.out.println( "\nInvalid selection\n");
                                isInvalid = true;
                                scan.nextLine();
                            }

                            if(isInvalid == true){
                                continue;
                            }

                            if (selection == 1)
                            {
                                askRemove(loginMember);
                            }
                            else if (selection == 2)
                            {
                                askClear(loginMember);
                            }
                            else if (selection == 3)
                            {
                                selectFromCart(loginMember);
                            }
                            else if(selection == 4)
                            {
                                cartObj.printCart();
                            }
                            else if (selection == 0)
                            {
                                break;
                            }
                            else
                            {
                                System.out.print("\nInvalid selection\n");
                                isInvalid = true;
                                continue;
                            }
                        } while (isInvalid == true || selection != 0);

                    }
                    else if(selection == 3){
                        orderObj.orderHistory();
                        selection = 0;
                    }
                    else if (selection == 0) //LOGOUT
                    {
                        loginMember = null;
                        cls();
                        break;
                    }
                    else // INVALID RANGE
                    {
                       System.out.print("\nInvalid selection\n");
                       isInvalid = true;
                    }
                }while(isInvalid == true || selection == 0);

            }



            //IF USER IS ADMIN
            else if (isAdmin == true)
            {
                do {
                    isInvalid = false;
                    try{
                        System.out.print("\n1. Promo\n2. Product\n3. Reports\n0. Logout\nYour selection: ");
                        selection = scan.nextInt();
                    }
                    catch(Exception e){
                        isInvalid = true;
                        System.out.println( "\nInvalid selection\n");
                        scan.nextLine();
                    }

                    if (isInvalid == true){
                        continue;
                    }

                    if (selection == 1) //PROMO SECTION
                    {
                        do {
                            isInvalid = false;
                            try{
                            System.out.print("\n1. Add Promo\n2. Remove Promo\n3. Display Promo\n0. Back\nYour selection: ");
                            selection = scan.nextInt();
                            }
                            catch (Exception e){
                                System.out.println( "\nYou can only enter Integer!\n");
                                isInvalid = true;
                                scan.nextLine();
                                continue;
                            }

                            if (selection == 1) //ADD PROMO
                            {
                                do {
                                    isInvalid = false;
                                    addPromoToFile();
                                    do {
                                        isInvalid = false;
                                        try{
                                        System.out.print("Continue to add promo? (1 = Yes, 0 = No)\nYour selection: ");
                                        selection = scan.nextInt();
                                        }
                                        catch (Exception e){
                                            isInvalid = true;
                                            System.out.println( "You can only enter integer!\n");
                                            scan.nextLine();
                                            continue;
                                        }

                                        if (selection != 1 && selection != 0)
                                        {
                                            System.out.println( "\nInvalid option\n");
                                            isInvalid = true;
                                        }
                                    } while (isInvalid == true);

                                }while(selection == 1);
                            }
                            else if (selection == 2) //REMOVE PROMO
                            {
                                do {
                                    isInvalid = false;
                                    removePromoFromFile();
                                    do {
                                        isInvalid = false;
                                        try{
                                        System.out.print("Continue to remove promo? (1 = Yes, 0 = No)\nYour selection: ");
                                        selection = scan.nextInt();
                                        }
                                        catch (Exception e){
                                            isInvalid = true;
                                            System.out.println( "\nYou can only enter integer!\n");
                                            scan.nextLine();
                                            continue;
                                        }

                                        if (selection != 1 && selection != 0)
                                        {
                                            System.out.println("\nInvalid option\n");
                                            isInvalid = true;
                                        }
                                    } while (isInvalid == true);
                                }while(selection == 1);
                            }
                            else if (selection == 3){ //DISPLAY PROMO
                                do {
                                    isInvalid = false;
                                    promoObj.displayPromoDetails();
                                    do {
                                        isInvalid = false;
                                        try{
                                        System.out.print("Continue to display promo? (1 = Yes, 0 = No)\nYour selection: ");
                                        selection = scan.nextInt();
                                        }
                                        catch (Exception e){
                                            isInvalid = true;
                                            System.out.println( "\nYou can only enter Integer!\n");
                                            scan.nextLine();
                                            continue;
                                        }

                                        if (selection != 1 && selection != 0)
                                        {
                                            System.out.println( "\nInvalid option\n");
                                            isInvalid = true;
                                        }
                                    } while (isInvalid == true);
                                }while(selection == 1);
                            }
                            else if (selection == 0) //BACK
                            {
                                break;
                            }
                            else //INVALID OPTION
                            {
                                System.out.println("\nInvalid option!\n");
                                isInvalid = true;
                                continue;
                            }
                        }while(selection == 0 || isInvalid == true);
                    }
                    else if (selection == 2) //PRODUCT SECTION
                    {
                        do {
                            isInvalid = false;
                            try{
                            System.out.print("\n1. Add Product\n2. Remove Product\n3. Display Product\n0. Back\nYour selection: ");
                            selection = scan.nextInt();
                            }
                            catch (Exception e){
                                System.out.println( "\nYou can only enter Integer!\n");
                                isInvalid = true;
                                scan.nextLine();
                                continue;
                            }
                            
                            if (selection == 1) //ADD PRODUCT
                            {
                                do {
                                    isInvalid = false;
                                    try{
                                    System.out.print("\nAdd which category of product? (1 = Accessories, 2 = Footwear, 3 = Clothes, 0 = Back)\nYour selection: ");
                                    selection = scan.nextInt();
                                    }
                                    catch(Exception e){
                                        System.out.println( "\nYou can only enter Integer!\n");
                                        isInvalid = true;
                                        scan.nextLine();
                                    }

                                    if(isInvalid == true){
                                        continue;
                                    }

                                    if (selection == 1)
                                    {
                                        writeProductsToFile();
                                    }
                                    else if (selection == 2)
                                    {
                                        writeFootwearsToFile();
                                    }
                                    else if (selection == 3)
                                    {
                                        writeClothesToFile();
                                    }
                                    else if (selection == 0)
                                    {
                                        break;
                                    }
                                    else
                                    {
                                        System.out.println( "\nInvalid option!\n");
                                        isInvalid = true;
                                        continue;
                                    }

                                    //PROMPT TO CONTINUE ADD
                                    do {
                                        isInvalid = false;
                                        try{
                                        System.out.print("\nContinue to add product? (1 = Yes, 0 = No)\nYour selection: ");
                                        selection = scan.nextInt();
                                        }
                                        catch (Exception e){
                                            isInvalid = true;
                                            System.out.println( "\nYou can only enter Integer!\n");
                                            scan.nextLine();
                                            continue;
                                        }

                                        if (selection != 1 && selection != 0)
                                        {
                                            System.out.println("\nInvalid option\n");
                                            isInvalid = true;
                                        }
                                    } while (isInvalid == true);


                                }while(selection == 1 || isInvalid == true);
                            }
                            else if (selection == 2) //REMOVE PRODUCT
                            {
                                do {
                                    isInvalid = false;
                                    try{
                                    System.out.print("\nRemove which category of product? (1 = Accessories, 2 = Footwear, 3 = Clothes, 0 = Back)\nYour selection: ");
                                    selection = scan.nextInt();
                                    }
                                    catch (Exception e){
                                        System.out.print("\nInvalid selection\n");
                                        isInvalid = true;
                                        scan.nextLine();
                                    }

                                    if(isInvalid == true){
                                        continue;
                                    }

                                    if (selection == 1)
                                    {
                                        removeProductsFromFile();
                                    }
                                    else if (selection == 2)
                                    {
                                        removeFootwearsFromFile();
                                    }
                                    else if (selection == 3)
                                    {
                                        removeClothesFromFile();
                                    }
                                    else if (selection == 0)
                                    {
                                        break;
                                    }
                                    else
                                    {
                                        System.out.println( "\nInvalid option\n");
                                        isInvalid = true;
                                        continue;
                                    }

                                    //PROMPT TO CONTINUE REMOVE
                                    do {
                                        isInvalid = false;
                                        try{
                                        System.out.print("\nContinue to remove product? (1 = Yes, 0 = Back)\nYour selection: ");
                                        selection = scan.nextInt();
                                        }
                                        catch(Exception e){
                                            System.out.println( "\nYou can only enter Integer!\n");
                                            isInvalid = true;
                                            scan.nextLine();
                                            continue;
                                        }

                                        if (selection != 1 && selection !=0)
                                        {
                                            System.out.println( "\nInvalid selection!\n");
                                            isInvalid = true;
                                        }

                                    } while (isInvalid == true);

                                }while(selection == 1 || isInvalid == true);
                            }
                            else if (selection == 3) //DISPLAY PRODUCT
                            {
                                do {
                                    isInvalid = false;
                                    try{
                                    System.out.print("\nDisplay which category of product? (1 = Accessories, 2 = Footwear, 3 = Clothes, 0 = Back)\nYour selection: ");
                                    selection = scan.nextInt();
                                    }
                                    catch (Exception e){
                                        System.out.println( "You can only enter Integer!\n");
                                        scan.nextLine();
                                        isInvalid = true;
                                    }

                                    if(isInvalid == true){
                                        continue;
                                    }

                                    if (selection == 1)
                                    {
                                        productObj.displayProductDetails();
                                    }
                                    else if (selection == 2)
                                    {
                                        footwearObj.displayProductDetails();
                                    }
                                    else if (selection == 3)
                                    {
                                        clothesObj.displayProductDetails();
                                    }
                                    else if (selection == 0)
                                    {
                                        break;
                                    }
                                    else
                                    {
                                        System.out.println("\nInvalid option\n");
                                        isInvalid = true;
                                        continue;
                                    }

                                    //PROMPT TO CONTINUE DISPLAY
                                    do {
                                        isInvalid = false;
                                        try{
                                        System.out.print("\nContinue to display product? (1 = Yes, 0 = Back)\nYour selection: ");
                                        selection = scan.nextInt();
                                        }
                                        catch(Exception e){
                                            System.out.println( "You can only enter Integer!\n");
                                            isInvalid = true;
                                            scan.nextLine();
                                            continue;
                                        }

                                        if (selection != 1 && selection !=0)
                                        {
                                            System.out.println( "\nInvalid selection\n");
                                            isInvalid = true;
                                        }

                                    } while (isInvalid == true);

                                }while(selection == 1 || isInvalid == true);
                            }
                            else if (selection == 0) //BACK
                            {
                                break;
                            }
                            else //INVALID RANGE
                            {
                                System.out.println( "\nInvalid option\n");
                                isInvalid = true;
                            }
                        }while(selection == 0 || isInvalid == true);
                    }
                    else if (selection == 3) // REPORT SECTION
                    {
                        do{
                            isInvalid = false;
                            try{
                                System.out.print("\nReports\n1. Top Selling Products\n2. Monthly Sales Revenue\n3. Top Active Customers\n4. Type of Payment\n0. Back\nYour selection: ");
                                selection = scan.nextInt();
                            }
                            catch(Exception e){
                                System.out.println( "\nYou can only enter Integer!\n");
                                scan.nextLine();
                                isInvalid = true;
                                continue;
                            }
                            

                            if (selection == 1) //TOP SELLING PRODUCTS
                            {
                                topSellingItem();
                            }
                            else if (selection == 2) //MONTHLY SALES REVENUE
                            {
                                salesRevenue();
                            }
                            else if (selection == 3) //TOP ACTIVE CUSTOMER
                            {
                                topActiveCustomer();
                            }
                            else if (selection == 4) //TYPE OF PAYMENT
                            {                                   
                            int month=0;
                            do{
                                try{
                                    System.out.print("Enter the month of report: ");
                                    month = scan.nextInt();
                                    scan.nextLine();
                                }catch(InputMismatchException e){
                                System.out.println( "You can only enter integer.");
                                scan.nextLine();
                                }
                                if(month == 0 || month > 12){
                                    System.out.println("Enter within month 1-12.\n");
                                }	
                            }while(month == 0 || month > 12); 
                                typeOfPayment(month);
                            }
                            else if (selection == 0) //BACK
                            {
                                break;
                            }
                            else //INVALID SELECTION
                            {
                                isInvalid = true;
                                System.out.println( "\nInvalid Selection\n");
                                continue;
                            }

                            do {
                                isInvalid = false;
                                try{
                                System.out.print("\nContinue to view reports? (1 = Yes, 0 = Back)\nYour selection: ");
                                selection = scan.nextInt();
                                }
                                catch(Exception e){
                                    System.out.println( "\nYou can only enter Integer!\n");
                                    isInvalid = true;
                                    scan.nextLine();
                                    continue;
                                }

                                if (selection != 1 && selection !=0)
                                {
                                    System.out.println( "\nInvalid selection\n");
                                    isInvalid = true;
                                }

                            } while (isInvalid == true);

                        } while(selection == 1 || isInvalid == true);
                       
                    }
                    else if (selection == 0) //LOGOUT
                    {
                        loginMember = null;
                        cls();
                        break;
                    }
                    else
                    {
                        System.out.println( "\nInvalid option\n");
                        isInvalid = true;
                        continue;
                    }
                }while(isInvalid == true || selection == 0);
            }
        
              
        }while (loginMember == null);
    }

    //read payment for report
  	public static void typeOfPayment(int month) {
        Payment payment = new Payment();
    	String filePath = "payment.txt"; // Provide the correct file path
		String month1 = String.format("%02d", month);

    	int tngCount=0,boostCount=0,grabCount=0,others=0,tngCount1=0,boostCount1=0,grabCount1=0,others1=0;
    	int publicCount=0,islamicCount=0,cimbCount=0,ocbcCount=0,maybankCount=0,cardOthers=0,publicCount1=0,islamicCount1=0,cimbCount1=0,ocbcCount1=0,maybankCount1=0,cardOthers1=0;	 
		System.out.println("\n\t\t\t-------------------------------------------------------------------\n\t\t\t\t\tANALYSIS PAYMENT TYPE REPORT FOR " + Main.printMonth(month1).toUpperCase()+"\n\t\t\t-------------------------------------------------------------------");
		try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
	        String line;
	        while ((line = reader.readLine()) != null) {
	            // Process each line as needed
	            String[] parts = line.split(",");
	            if (parts.length >= 7) { // Ensure there are enough fields
	                String dateTime = parts[3];
	                String paymentMethod = parts[5];
	                String pymtDesc = parts[6];
					
	                int paymentMonth = payment.getMonthFromDateTime(dateTime);
	                if (paymentMonth == month && pymtDesc.equals("TOUCH N GO")) {	                   	
	           			      tngCount++;
	                  }else if(paymentMonth == month &&pymtDesc.equals("BOOST PAY")){         	
	           				boostCount++;
	                    }else if(paymentMonth == month &&pymtDesc.equals("GRAB PAY")){         	
		           			grabCount++;
	                    }else if(paymentMonth == month&&paymentMethod.equals("E-WALLET")){
	                    	others++;
	                 }
	                 if (paymentMonth == month-1 && pymtDesc.equals("TOUCH N GO")) {
	           			      tngCount1++;
	                  }else if(paymentMonth == month-1 &&pymtDesc.equals("BOOST PAY")){         	
	           				boostCount1++;
	                    }else if(paymentMonth == month-1 &&pymtDesc.equals("GRAB PAY")){         	
		           			grabCount1++;
	                    }else if(paymentMonth == month-1&&paymentMethod.equals("E-WALLET")){
	                    	others1++;
	                 }
	                 if (paymentMonth == month && pymtDesc.equals("PUBLIC BANK")) {
	           			      publicCount++;
	                  }else if(paymentMonth == month &&pymtDesc.equals("MAYBANK")){         	
	           				maybankCount++;
	                    }else if(paymentMonth == month &&pymtDesc.equals("OCBC BANK")){         	
		           			ocbcCount++;
	                    }else if(paymentMonth == month &&pymtDesc.equals("ISLAMIC BANK")){         	
		           			islamicCount++;
	                    }else if(paymentMonth == month &&pymtDesc.equals("CIMB BANK")){         	
		           			cimbCount++;
	                    }else if(paymentMonth == month&&paymentMethod.equals("CREDIT CARD")){
	                    	cardOthers++;
	                 }
	                 if (paymentMonth == month-1 && pymtDesc.equals("PUBLIC BANK")) {
	           			      publicCount1++;
	                  }else if(paymentMonth == month-1 &&pymtDesc.equals("MAYBANK")){         	
	           				maybankCount1++;
	                    }else if(paymentMonth == month-1 &&pymtDesc.equals("OCBC BANK")){         	
		           			ocbcCount1++;
	                    }else if(paymentMonth == month-1 &&pymtDesc.equals("ISLAMIC BANK")){         	
		           			islamicCount1++;
	                    }else if(paymentMonth == month-1 &&pymtDesc.equals("CIMB BANK")){         	
		           			cimbCount1++;
	                    }else if(paymentMonth == month-1&&paymentMethod.equals("CREDIT CARD")){
	                    	cardOthers1++;
	                 }
	                }
             }
	          
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	    String difference;
	    
	    //e-wallet
	    System.out.println("------------------------------------------------------------------------------------------------------------------------------");	
	    System.out.printf("|%-30s|%-20s|%20s|%20s|%30s|\n","Payment method","Payment Type","Number of Count","Last Month","Increase or Decrease");
		System.out.println("------------------------------------------------------------------------------------------------------------------------------");
		if(boostCount>=boostCount1)
	    	difference ="INCREASE";
	    else
	    	difference ="DECREASE";
	    System.out.printf("|%-30s|%-20s|%20s|%20s|%30s|\n" ,"E-WALLET ","BOOST PAY",boostCount,boostCount1,difference);
	    if(grabCount>=grabCount1)
	    	difference ="INCREASE";
	    else
	    	difference ="DECREASE";
	    System.out.printf("|%-30s|%-20s|%20s|%20s|%30s|\n"," ","GRAB PAY",grabCount,grabCount1,difference);
	    if(tngCount>=tngCount1)
	    	difference ="INCREASE";
	    else
	    	difference ="DECREASE";	
	    System.out.printf("|%-30s|%-20s|%20s|%20s|%30s|\n"," ","TOUCH N GO",tngCount,tngCount1,difference);		
	    if(others>=others1)
	    	difference ="INCREASE";
	    else
	    	difference ="DECREASE";	
	    System.out.printf("|%-30s|%-20s|%20s|%20s|%30s|\n"," ","OTHERS",others,others1,difference);		
	    System.out.println("|------------------------------|--------------------|--------------------|--------------------|------------------------------|");
	    
		//credit card
	    if(publicCount>=publicCount1)
	    	difference ="INCREASE";
	    else
	    	difference ="DECREASE";
	    System.out.printf("|%-30s|%-20s|%20s|%20s|%30s|\n", "CREDIT CARD / DEBIT CARD ","PUBLIC BANK",publicCount,publicCount1,difference);	
	    if(maybankCount>=maybankCount1)
	    	difference ="INCREASE";
	    else
	    	difference ="DECREASE";
	    System.out.printf("|%-30s|%-20s|%20s|%20s|%30s|\n"," ","MAYBANK",maybankCount,maybankCount1,difference);	
	    if(ocbcCount>=ocbcCount1)
	    	difference ="INCREASE";
	    else
	    	difference ="DECREASE";	
	    System.out.printf("|%-30s|%-20s|%20s|%20s|%30s|\n"," ","OCBC BANK",ocbcCount,ocbcCount1,difference);		
	    if(islamicCount>=islamicCount1)
	    	difference ="INCREASE";
	    else
	    	difference ="DECREASE";	
	    System.out.printf("|%-30s|%-20s|%20s|%20s|%30s|\n"," ","ISLAMIC BANK",islamicCount,islamicCount1,difference);		
	    if(cimbCount>=cimbCount1)
	    	difference ="INCREASE";
	    else
	    	difference ="DECREASE";	
	    System.out.printf("|%-30s|%-20s|%20s|%20s|%30s|\n"," ","CIMB BANK",cimbCount,cimbCount1,difference);			    
	    if(cardOthers>=cardOthers1)
	    	difference ="INCREASE";
	    else
	    	difference ="DECREASE";	
	    System.out.printf("|%-30s|%-20s|%20s|%20s|%30s|\n"," ","OTHERS",cardOthers,cardOthers1,difference); 	
	    System.out.println("|______________________________|____________________|____________________|____________________|______________________________|");
   
	}

    public static void loginPage(){

        //ImageIcon icon = new ImageIcon("smallaysla.png"); // Replace with your image file path

        loginFrame = new JFrame("Login");
        JPanel loginPanel = new JPanel();

        loginFrame.setSize(500, 500);
        loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loginFrame.add(loginPanel);
        loginPanel.setLayout(null);

        loginLabel = new JLabel("Login");
        //loginLabel = new JLabel(icon);
        loginLabel.setBounds(180, 20, 200, 60);
        loginLabel.setFont(labelFont);
        loginPanel.add(loginLabel);

        userLabel = new JLabel("Username");
        userLabel.setBounds(70, 90, 80, 25);
        loginPanel.add(userLabel);

        userText = new JTextField();
        userText.setBounds(160,90,165,25);
        loginPanel.add(userText);

        pwdLabel = new JLabel("Password");
        pwdLabel.setBounds(70,120,80,25);
        loginPanel.add(pwdLabel);

        pwdText = new JPasswordField();
        pwdText.setBounds(160,120,165,25);
        loginPanel.add(pwdText);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(100, 170, 100, 25);
        //loginBtn.addActionListener(new GUI());//newmain
        loginPanel.add(loginBtn);

        registerBtn = new JButton("Register");
        registerBtn.setBounds(250, 170, 100, 25);
        //registerBtn.addActionListener(new GUI());
        loginPanel.add(registerBtn);

        successLogin = new JLabel("");
        successLogin.setBounds(200, 230, 300, 25);
        loginPanel.add(successLogin);
        

        loginFrame.setVisible(true);

    loginBtn.addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
            Member member = new Member();
            Member[] existingMembers = member.readMembersFromFile();
            String user = userText.getText().toUpperCase();
            String password = pwdText.getText();


            boolean found = false;
            for(int i = 0; i < existingMembers.length; i ++){
                if(user.equals(existingMembers[i].getMemName()) && password.equals(existingMembers[i].getMemPassword())){
                    loginMember = existingMembers[i];
                    found = true;
                    break;
                }
                else {
                    found = false;
                }
            }
            if(found == true){
                successLogin.setForeground(Color.GREEN);
                successLogin.setText("Login Successful!");
                buttonPressed = true;
                synchronized (lock) {
                    lock.notify(); // Notify the main thread that the button has been pressed
                    loginFrame.dispose();
                }
            }
            else {
                successLogin.setForeground(Color.RED);
                successLogin.setText("Login Failed!");
            }
        }
    });

    registerBtn.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Handle the register button click event (e.g., navigate to the registration page)
            //JOptionPane.showMessageDialog(null, "Navigate to Registration Page!");
            loginFrame.dispose();
            registrationPage();

        }
    });

    
    }

    public static void registrationPage(){

        Member regMember = new Member();
        Member[] existingMembers = regMember.readMembersFromFile();

        registerFrame = new JFrame("Register");
        registerFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Close only the registration window
        registerFrame.setSize(500, 500);

        JPanel registerPanel = new JPanel();
        registerFrame.add(registerPanel);
        registerPanel.setLayout(null);

        // Add registration components (text fields, labels, buttons) here
        // HEADER   
        registerLabel = new JLabel("Register");
        registerLabel.setBounds(150, 20, 200, 60);
        registerLabel.setFont(labelFont);
        registerPanel.add(registerLabel);
        
        
        // USERNAME
        
        userLabel = new JLabel("Username");
        userLabel.setBounds(70, 90, 80, 25);
        userText = new JTextField("MiloKang");
        userText.setForeground(Color.GRAY);
        userText.setBounds(160,90,165,25);
        registerPanel.add(userLabel);
        registerPanel.add(userText);

        userText.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (userText.getText().equals("MiloKang")) {
                    userText.setText(""); // Clear the default text when focused
                    userText.setForeground(Color.BLACK); // Reset text color to black
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (userText.getText().isEmpty()) {
                    userText.setText("MiloKang"); // Set default text when not focused
                    userText.setForeground(Color.GRAY); // Set text color to gray for default text
                }
            }
        });

        // PASSWORD
        pwdLabel = new JLabel("Password");
        pwdLabel.setBounds(70,120,80,25);
        pwdText = new JPasswordField("StrongPassword");
        pwdText.setForeground(Color.GRAY);
        pwdText.setBounds(160,120,165,25);
        registerPanel.add(pwdLabel);
        registerPanel.add(pwdText);

        pwdText.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (pwdText.getText().equals("StrongPassword")) {
                    pwdText.setText(""); // Clear the default text when focused
                    pwdText.setForeground(Color.BLACK); // Reset text color to black
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (pwdText.getText().isEmpty()) {
                    pwdText.setText("StrongPassword"); // Set default text when not focused
                    pwdText.setForeground(Color.GRAY); // Set text color to gray for default text
                }
            }
        });
        
        // PHONE
        phoneLabel = new JLabel("H/P No.");
        phoneLabel.setBounds(70, 150, 80, 25);
        phoneText = new JTextField("011-1111111");
        phoneText.setForeground(Color.GRAY);
        phoneText.setBounds(160, 150, 165, 25);
        registerPanel.add(phoneLabel);
        registerPanel.add(phoneText);

        phoneText.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (phoneText.getText().equals("011-1111111")) {
                    phoneText.setText(""); // Clear the default text when focused
                    phoneText.setForeground(Color.BLACK); // Reset text color to black
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (phoneText.getText().isEmpty()) {
                    phoneText.setText("011-1111111"); // Set default text when not focused
                    phoneText.setForeground(Color.GRAY); // Set text color to gray for default text
                }
            }
        });

        // GMAIL
        gmailLabel = new JLabel("Gmail");
        gmailLabel.setBounds(70, 180, 80, 25);
        gmailText = new JTextField("someone@gmail.com");
        gmailText.setForeground(Color.GRAY);
        gmailText.setBounds(160, 180, 165, 25);
        registerPanel.add(gmailLabel);
        registerPanel.add(gmailText);

        gmailText.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (gmailText.getText().equals("someone@gmail.com")) {
                    gmailText.setText(""); // Clear the default text when focused
                    gmailText.setForeground(Color.BLACK); // Reset text color to black
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (gmailText.getText().isEmpty()) {
                    gmailText.setText("someone@gmail.com"); // Set default text when not focused
                    gmailText.setForeground(Color.GRAY); // Set text color to gray for default text
                }
            }
        });

        returnLoginBtn = new JButton("Return");
        returnLoginBtn.setBounds(100, 230, 100, 25);
        registerPanel.add(returnLoginBtn);

        returnLoginBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event){
                registerFrame.dispose();
                loginPage();
            }
        });

        registerBtn = new JButton("Register");
        registerBtn.setBounds(230, 230, 100, 25);
        registerPanel.add(registerBtn);

        registerBtn.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent event) {
                
                Member[] updatedMemberList = null;
                boolean valid = true;
                
                String username = userText.getText().toUpperCase().trim();
                String pwd = pwdText.getText().trim();
                String hpno = phoneText.getText().trim();
                String email = gmailText.getText().trim();
                String id;
                int memIdDuplicate, point = 0;
                    
                String phoneRegex = "^(01[0-9]-[0-9]{7,8})$";
                String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
                
                Pattern phonePattern = Pattern.compile(phoneRegex);
                Pattern emailPattern = Pattern.compile(emailRegex);
                Matcher phoneMatcher = phonePattern.matcher(hpno);
                Matcher emailMatcher = emailPattern.matcher(email);


                //validate email
                if (email.isEmpty() || email.equals("someone@gmail.com")) {
                    validation.setText("Email cannot be empty!");
                    validation.setForeground(Color.RED);
                    valid = false;
                } else if(!emailMatcher.matches()){
                    validation.setText("Invalid Email Format! (e.g. jae@gmail.com)"); // Clear validation message
                    validation.setForeground(Color.RED);
                    valid = false;
                } else if(regMember.isEmailExists(existingMembers, email)){
                    validation.setText("Email already registered!"); // Clear validation message
                    validation.setForeground(Color.RED);
                    valid = false;
                }

                //validate phone
                if (hpno.isEmpty() || hpno.equals("011-1111111")) {
                    validation.setText("Phone number cannot be empty!");
                    validation.setForeground(Color.RED);
                    valid = false;
                } else if(!phoneMatcher.matches()) {
                    validation.setText("Invalid Phone Format! (10 to 11 numbers with '-')"); // Clear validation message
                    validation.setForeground(Color.RED);
                    valid = false;
                } else if(regMember.isPhoneNumberExists(existingMembers, hpno)) {
                    validation.setText("Phone Number already registered!"); // Clear validation message
                    validation.setForeground(Color.RED);
                    valid = false;
                }

                //validate password
                if(pwd.isEmpty() || pwd.equals("StrongPassword")){
                    validation.setText("Password cannot be empty!");
                    validation.setForeground(Color.RED);
                    valid = false;
                }

                //validate username
                if(username.isEmpty() || username.equals("MiloKang")){
                    validation.setText("Username cannot be empty!");
                    validation.setForeground(Color.RED);
                    valid = false;
                } else if(regMember.isNameExists(existingMembers, username)){
                    validation.setText("Username already registered!");
                    validation.setForeground(Color.RED);
                    valid = false;
                }

                if(valid == true){
                    //AUTOMATE PRODUCT ID
                    
                    try { //IF TEXT FILE HAS MORE THAN 0 PRODUCT
                        id = "M" + String.format("%04d", existingMembers.length+1);
                

                        for (Member member:existingMembers) {
                            if (id.equals(member.getMemID())){ //IF DUPLICATE PROMO ID GENERATED 
                                memIdDuplicate = 1;
                                do {
                                    id = "M" + String.format("%04d", existingMembers.length+1+memIdDuplicate);
                                    memIdDuplicate++;
                                }while(id.equals(member.getMemID()));
                            }
                        }
                        updatedMemberList = new Member[existingMembers.length+1];
            
                    } catch (NullPointerException e) { //IF TEXT FILE DOES NOT HAVE ANY PRODUCT YET
                    id = "M0001";
                    updatedMemberList = new Member[1];
                    }

                    try { //IF TEXT FILE HAS MORE THAN 0 PRODUCT
                        for (int i = 0; i < existingMembers.length; i++){ //COPY ALL OLD PRODUCT DATA INTO NEW PRODUCT ARRAY   
                            updatedMemberList[i] = existingMembers[i];
                        }
                        updatedMemberList[existingMembers.length] = new Member(id, username, pwd, hpno, email, point); //APPEND NEW PRODUCT DETAIL ON LAST INDEX OF NEW PRODUCT ARRAY
                    } catch (NullPointerException e) { //IF TEXT FILE DOES NOT HAVE ANY PRODUCT YET
                    updatedMemberList[0] = new Member(id, username, pwd, hpno, email, point);
                    }

                    //WRITE INTO FILE
                    try (BufferedWriter bw = new BufferedWriter(new FileWriter("member.txt"))) {
                        for(Member member: updatedMemberList)
                            bw.write(member.getMemID() + "," + member.getMemName() + "," + member.getMemPassword() + "," + member.getTelNo() + "," + member.getGmail() + "," + member.getMemPoint() + ";");
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    validation.setForeground(DARK_GREEN);
                    validation.setText("Registered Successfully! You can close this page.");
                }
            }
        });


        validation = new JLabel("");
        validation.setBounds(120, 270, 300, 25);
        registerPanel.add(validation);

        registerFrame.setVisible(true);
    }


    //display product
    public static void addItem(Member member) {
	    Scanner input = new Scanner(System.in);

        Cart cartObj = new Cart(member);

	    String prodID = "";
	    ArrayList<ProductLine> items = new ArrayList<>();
	    ArrayList<Cart> carts = cartObj.readFromCart();
		int qty = 0;
        boolean checkProd = true;
	    do {
            do{
                checkProd = true;
                System.out.print("Enter the product ID (STOP to stop): ");
                prodID = input.nextLine().toUpperCase();
    
                if (prodID.equals("STOP")) {
                    break; // Exit the loop if "STOP" is entered
                } else if (prodID.isEmpty()) {
                    System.out.println("Product ID cannot be blank.\n");
                    checkProd = false;
                } else if(prodID.length()!=5){
                    // Process the valid prodID here
                    System.out.println("You entered: " + prodID);
                    checkProd = false;
                }
            }while(!checkProd);

	        if (!prodID.equals("STOP")) {
                Promo promo = new Promo();
                Product[] products = promo.checkCategory(prodID.charAt(0));
	            boolean found = false;
	            boolean merged = false;
                boolean isInvalid = false;
	
	            for (int i = 0; i < products.length; i++) {
	                if (products[i].getProductID().equals(prodID)) {
	                	found = true;
	                    do {
                            try{
                                isInvalid = false;
                                System.out.print("Enter the quantity: ");
                                qty = input.nextInt();
                                input.nextLine();
                                if (qty <= 0)
                                {
                                    System.out.println( "Enter Integer more than 0!\n");
                                    isInvalid = true;
                                }
						    }catch(InputMismatchException e){
                                System.out.println( "You can only enter Integer!\n");
                                qty = 0;
                                input.nextLine();
                                isInvalid = true;
						    }
                        } while (isInvalid == true);
                        
	
						//check repeated item, merge them
	                    for(ProductLine orderLine: items){ //check from currently adding item process
	                    	if(orderLine.getProduct().getProductID().equals(prodID)){
	                    		orderLine.setQty(orderLine.getQty()+qty);
	                    		merged = true;
	                    	}
	                    }
	                    for(Cart cart: carts){//cart.txt
                            boolean check = cartObj.equals(cart); //check whether same member id
                            if(check){
                                for(ProductLine orderLine: cart.getProductLines()){ //check from user cart, if same, update the qty
                                    if(orderLine.getProduct().getProductID().equals(prodID)){
                                        ProductLine orderL = new ProductLine(products[i], orderLine.getQty()+qty);
                                        //add again in items, and remove the old record
                                        items.add(orderL);
                                        //remove the old record
                                        cartObj.removeItem(prodID); //remove from the cart, now the item treats as an new add in item
                                        merged = true;
                                    }
                                }
                            }
                        }
	                    if(!merged && qty!= 0){//if it is not merge, add no need update qty
	                    	ProductLine orderLine = new ProductLine(products[i], qty); 

		                    items.add(orderLine);
	                    }
	                    
	                    break; // No need to continue searching if the product is found
	                }
	            }
	
	            if (!found) {
	                System.out.println("Invalid product ID.\n");
	            }
	        }
	    } while (!prodID.equals("STOP"));
	
	    cartObj.writeToCart(items);//append the item
}

    //prompt the user whether to remove item
	public static void askRemove(Member memberObj) {
	    Scanner input = new Scanner(System.in);

        Cart cartObj = new Cart(memberObj);

	    ArrayList<String> prodID = new ArrayList<>(); //store the product ID that tend to be deleted from user
	    ArrayList<Cart> carts = cartObj.readFromCart();
	    String p_ID = ""; //user input
	
	    // Read product IDs of each item from the cart.txt
        for (Cart cart : carts) {
            for (ProductLine productLine : cart.getProductLines()) {
                prodID.add(productLine.getProduct().getProductID());
            }
        }
        
	
	    // Display cart items
	    while (!p_ID.equals("STOP")) {
	        cartObj.printCart();
	        System.out.print("Enter the product id to be removed (STOP to stop): ");
	        p_ID = input.nextLine();
	        p_ID = p_ID.toUpperCase();
	
	        if (p_ID.equals("STOP")) {
	            break; // Exit the loop if "STOP" is entered
	        }
	
	        boolean found = false;
	
	        for (String productID : prodID) {
	            if (productID.equals(p_ID)) {
	                found = true;
	                cartObj.removeItem(p_ID);
	                System.out.println("This item has been removed.\n");
	                break; // No need to continue searching if the product ID is found
	            }
	        }
	
	        if (!found) {
	            System.out.println("Invalid product ID or this product is not in your cart\n");
	        }
	    }
}

	//prompt user whether to clear cart
	public static void askClear(Member member){
		Cart cartObj = new Cart(member);
		Scanner input = new Scanner(System.in);
		char ans;
		do{
			//ask whether want to clear cart
			System.out.print("Are you sure you want to clear your cart? (Y-Yes, N-No): ");
			ans = input.next().charAt(0);
			ans = Character.toUpperCase(ans);
			
			if(ans == 'Y'){
				cartObj.clearCart(); //remove items of the corresponding member id out from the aarray
				System.out.println("Your cart has been cleared.\n");
			}
			else if(ans == 'N'){
				System.out.println("Your cart remain the same.\n");
			}
			else{
				System.out.println( "Invalid Input!\n");
			}

		}while(ans!='Y' && ans!='N');
	}
	
    public static void selectFromCart (Member member) { //initialize the paymentStatus and discount to NULL and 0.00
    	Scanner input = new Scanner(System.in);
    	Cart cart = new Cart(member);
    	ArrayList <String> prodID = new ArrayList <>(); //store the selected product id
    	String tempProdID = "";
    	boolean found = false;
    	boolean selected = false; //check whether the user has selected item
    	boolean noAdd = false;
    	//get cart items
    	ArrayList <Cart> carts = cart.readFromCart();
    	
    	//print the items
    	cart.printCart();
    	
    	//select items by using product ID
        while (!tempProdID.equals("STOP")) {
            noAdd = false;
            found = false;
            System.out.print("Enter the product id of the item to order(STOP to stop): ");
            tempProdID = input.nextLine();
            tempProdID = tempProdID.toUpperCase();
        
            // Check the existence of product id FROM CURRENT CART ITEMS
            for (int i = 0; i < carts.size(); i++) {
                Cart cartObj = carts.get(i);
                boolean check = cart.equals(cartObj);
                if (check) {
                    for (ProductLine productLine : cartObj.getProductLines()) {
                        if (productLine.getProduct().getProductID().equals(tempProdID)) {
                            found = true;
                            selected = true;
                            for (String pID : prodID) {//prodID is selected product id array
                                if (pID.equals(tempProdID)) {
                                    System.out.println("You have selected this item before.\n");
                                    noAdd = true;
                                    break; // No need to continue checking
                                }
                            }
                            if (!noAdd) {
                                prodID.add(tempProdID);
                                System.out.println("You have successfully selected this item.\n");
                            }
                        }
                    }
                }
            }
        
                if (!found && !tempProdID.equals("STOP")) {
                    System.out.println("Invalid product ID or the item isn't in your cart.\n");
                } else if (!selected && tempProdID.equals("STOP")) {
                    System.out.println("You did not select any item.\n"); //back to menu
                }
        }
        

    	if(selected){
    	//print the selected item
    	    System.out.println("Selected item to be purchased: \n");
	    	for (String productID : prodID) {
                Promo promo = new Promo();
                Product[] fromProduct = promo.checkCategory(productID.charAt(0));
                fromProduct = promo.checkPromo(fromProduct);
                
                for (Product orderLine : fromProduct) {
                    for (Cart cartObj : carts) {
                        for (ProductLine productLine : cartObj.getProductLines()) {
                            if (orderLine.getProductID().equals(productID) && productLine.getProduct().getProductID().equals(productID)) {
                                System.out.println("Product id: " + orderLine.getProductID() + "\nProduct Name: " + orderLine.getProductName() + "\nUnit Price: " + orderLine.getUnitPrice() + "\nQuantity: " + productLine.getQty());
                                System.out.println();
                                break; // Exit the innermost loop for this product
                            }
                        }
                    }
                }
            }
            
	    	
	    	//ask for payment
	    	System.out.print("Proceed to payment? (Y-Yes, N-No)>>"); //yes, create order; no, back to main
	    	char ans = input.next().charAt(0);
	    	ans = Character.toUpperCase(ans);
	    	
	    	if(ans=='Y'){//create order
	    		//generate order id        
                Order orderObj = new Order(member);
                //write to order file
                orderObj.writeToOrder();
				//need put this after user confirmed paying, now cancel also remove
		    	for (String productID : prodID) {
                    Promo promo = new Promo();
                    Product[] fromProduct = promo.checkCategory(productID.charAt(0));
                    fromProduct = promo.checkPromo(fromProduct);
                
                    for (Product orderLine : fromProduct) {
                        for (int i = 0; i < carts.size(); i++) {
                            Cart cartObj = carts.get(i);
                            for (int j = 0; j < cartObj.getProductLines().size(); j++) {
                                ProductLine productLine = cartObj.getProductLines().get(j);
                                if (orderLine.getProductID().equals(productID) && productLine.getProduct().getProductID().equals(productID)) {
                                    // Update the product in the cart's product line
                                    productLine.setProduct(orderLine);
                
                                    // Write the updated product line to the order file
                                    orderObj.writeToOrderLine(productLine);
                
                                    // Remove the product from the cart
                                    cartObj.removeItem(productID);
                
                                    // Exit the innermost loop for this product
                                    break;
                                }
                            }
                        }
                    }
                }                
		    	Payment payment = new Payment();
                payment.makePayment(member, orderObj);
	    	}//if no, back to cart/menu
	    	else{
	        	System.out.println("You did not proceed to any order.");
	        }	
    	}
    	

    }

    public static void addPromoToFile(){
        Scanner scan = new Scanner(System.in);
        boolean isInvalid = false;

        //RETRIEVE ALL PROMO DATA FROM TEXT FILE
        Promo promoObj = new Promo();
        Promo[] currentPromoList = promoObj.readPromoFromFile();
        
        //check expired
        promoObj.updatePromoToProduct("null");
        
        //PROMPT USER TO ADD PRODUCT DETAILS
        String description;
        double discountPercentage;
        LocalDate startDate = null;
        LocalDate endDate = null;
        String userInputDate;

        System.out.print("Promo Description: ");
        description = scan.nextLine();
        System.out.print("Discount Percentage (0-100): ");
        discountPercentage = scan.nextDouble();
        scan.nextLine();
        do {
            try {
                isInvalid = false;
                System.out.print("Promotion start date (YYYY-MM-DD): ");
                userInputDate = scan.nextLine();
                startDate = LocalDate.parse(userInputDate);
            } catch (Exception e) {
                isInvalid = true;
                System.out.println("Invalid Date Format");
            }
        } while (isInvalid == true);
        do {
            try {
                isInvalid = false;
                System.out.print("Promotion end date (YYYY-MM-DD): ");
                userInputDate = scan.nextLine();
                endDate = LocalDate.parse(userInputDate);
            } catch (Exception e) {
                isInvalid = true;
                System.out.println( "Invalid Date Format");
            }
        } while (isInvalid == true);



        //AUTOMATE PROMO ID
        String id;
        Promo[] updatedPromoList = null;
        try { //IF TEXT FILE HAS MORE THAN 0 PROMO
            id = "PR" + String.format("%03d", currentPromoList.length+1);
            
            //CHECK IF PROMO ID WILL DUPLICATE (EX: PR001 AND PR002, I REMOVE PR001 AND ADD PROMO, WILL GET TWO PR002 PRODUCT)
            for (Promo promo:currentPromoList)
            {
                if (id.equals(promo.getPromoID())) //IF DUPLICATE PROMO ID GENERATED
                {
                    int promoIdDuplicate = 1;
                    do {
                        id = "PR" + String.format("%03d", currentPromoList.length+1+promoIdDuplicate);
                        promoIdDuplicate++;
                    }while(id.equals(promo.getPromoID()));
                }
            }

            updatedPromoList = new Promo[currentPromoList.length+1];
        } catch (NullPointerException e) { //IF TEXT FILE DOES NOT HAVE ANY PROMO YET
            id = "PR001";
            updatedPromoList = new Promo[1];
        }

        try { //IF TEXT FILE HAS MORE THAN 0 PROMO
            for (int i = 0; i < currentPromoList.length; i++) //COPY ALL OLD PROMO DATA INTO NEW PRODUCT ARRAY
            {
                updatedPromoList[i] = currentPromoList[i];
            }
            updatedPromoList[currentPromoList.length] = new Promo(id, description, discountPercentage,startDate,endDate); //APPEND NEW PROMO DETAIL ON LAST INDEX OF NEW PRODUCT ARRAY
        
        } catch (NullPointerException e) { //IF TEXT FILE DOES NOT HAVE ANY PROMO YET
            updatedPromoList[0] = new Promo(id, description, discountPercentage,startDate,endDate);
        }
        
        
        //WRITE INTO FILE
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("promo.txt"))) {
            for (Promo promo : updatedPromoList) {
                bw.write(promo.getPromoID() + "," + promo.getDescription() + "," + promo.getDiscountPercentage() + "," + promo.getStartDate() + "," + promo.getEndDate() + ";");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        promoObj.updatePromoToProduct(id);
        
    }


    public static void removePromoFromFile(){
        Scanner scan = new Scanner(System.in);

        //RETRIEVE ALL PRODUCT DATA FROM TEXT FILE
        Promo promoObj = new Promo();
        Promo[] currentPromoList = promoObj.readPromoFromFile();

        //PROMPT USER TO ADD PRODUCT DETAILS
        String promoID;
        System.out.print("Promo ID: ");
        promoID = scan.nextLine();

        //CHECK EQUAL PRODUCT ID
        boolean found = false;
        int foundIndex = 0;
        if(currentPromoList != null){

            for (int i = 0; i < currentPromoList.length; i++)
            {
                if (promoID.equals(currentPromoList[i].getPromoID())) //IF FOUND SAME PRODUCT ID
                {
                    found = true;
                    foundIndex = i;
                    break;
                }
            }
        }

        if (found == true)
        {
            Promo[] updatedPromoList = new Promo[currentPromoList.length - 1];
            //STORE EVERY PRODUCT BEFORE THE REMOVED PRODUCT IN UPDATED ARRAY
            System.arraycopy(currentPromoList, 0, updatedPromoList, 0, foundIndex);
            System.arraycopy(currentPromoList, foundIndex+1, updatedPromoList, foundIndex, updatedPromoList.length-foundIndex);

            //WRITE INTO FILE
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("promo.txt"))) {
                for (Promo promo : updatedPromoList) {
                    bw.write(promo.getPromoID() + "," + promo.getDescription() + "," + promo.getDiscountPercentage() + "," + promo.getStartDate() + "," + promo.getEndDate() + ";");
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static void writeProductsToFile() {
        
        Scanner scan = new Scanner(System.in);

        //RETRIEVE ALL PRODUCT DATA FROM TEXT FILE
        Product accessoriesObj = new Accessories();
        Product[] productList = accessoriesObj.readProductsFromFile();

        Product[] currentProductList = accessoriesObj.readProductsFromFile();
        
        //PROMPT USER TO ADD PRODUCT DETAILS
        String name;double price = 0;boolean isInvalid;
        System.out.print("Product Name: ");
        name = scan.nextLine();
        
        do {
            try {
                isInvalid = false;
                System.out.print("Unit Price: ");
                price = scan.nextDouble();
            } catch (Exception e) {
                isInvalid = true;
                System.out.println( "Invalid Input!\n");
                scan.nextLine();
            }
            if(price<=0){
            	System.out.println("Price cannot below or equals to 0.\n");
            	isInvalid = true;
            }
        } while (isInvalid == true);
        //AUTOMATE PRODUCT ID
        String id;
        Product[] updatedProductList = null;
        try { //IF TEXT FILE HAS MORE THAN 0 PRODUCT
            id = "P" + String.format("%04d", currentProductList.length+1);
            
            //CHECK IF PRODUCT ID WILL DUPLICATE (EX: P0001 AND P0002, I REMOVE P0001 AND ADD PRODUCT, WILL GET TWO P0002 PRODUCT)
            for (Product product:currentProductList)
            {
                if (id.equals(product.getProductID())) //IF DUPLICATE PRODUCT ID GENERATED
                {
                    int productIdDuplicate = 1;
                    do {
                        id = "P" + String.format("%04d", currentProductList.length+1+productIdDuplicate);
                        productIdDuplicate++;
                    }while(id.equals(product.getProductID()));
                }
            }

            updatedProductList = new Product[currentProductList.length+1];
        } catch (NullPointerException e) { //IF TEXT FILE DOES NOT HAVE ANY PRODUCT YET
            id = "P0001";
            updatedProductList = new Product[1];
        }

        try { //IF TEXT FILE HAS 0 PRODUCT
            for (int i = 0; i < currentProductList.length; i++) //COPY ALL OLD PRODUCT DATA INTO NEW PRODUCT ARRAY
            {
                updatedProductList[i] = currentProductList[i];
            }
            updatedProductList[currentProductList.length] = new Accessories(id, name, price); //APPEND NEW PRODUCT DETAIL ON LAST INDEX OF NEW PRODUCT ARRAY
        
        } catch (NullPointerException e) { //IF TEXT FILE DOES NOT HAVE ANY PRODUCT YET
            updatedProductList[0] = new Accessories(id, name, price);
        }
        
        
        //WRITE INTO FILE
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("accessories.txt"))) {
            for (Product product : updatedProductList) {
                bw.write(product.getProductID() + "," + product.getProductName() + "," + product.getUnitPrice() + ";");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }



    }

    public static void writeFootwearsToFile() {
        
        Scanner scan = new Scanner(System.in);

        //RETRIEVE ALL PRODUCT DATA FROM TEXT FILE
        Footwear footwearObj = new Footwear();
        Footwear[] currentProductList = footwearObj.readProductsFromFile();
        
        //PROMPT USER TO ADD PRODUCT DETAILS
        String name;double price = 0;int size = 0;String material;boolean isInvalid;
        System.out.print("Footwear Name: ");
        name = scan.nextLine();
        do {
            try {
                isInvalid = false;
                System.out.print("Unit Price: ");
                price = scan.nextDouble();
            } catch (Exception e) {
                isInvalid = true;
                System.out.println( "Invalid Input!\n");
                scan.nextLine();
            }
            if(price<=0){
            	System.out.println("Price cannot below or equals to 0.\n");
            	isInvalid = true;
            }
        } while (isInvalid == true);
        
        do{
         try{
            System.out.print("Size: ");
            size = scan.nextInt();
            scan.nextLine();
         }   catch (Exception e){
            isInvalid = true;
            System.out.println( "Invalid Input\n");
            scan.nextLine();
         }
        }while(isInvalid == true);
        
        System.out.print("Material: ");
        material = scan.nextLine();

        //AUTOMATE PRODUCT ID
        String id;
        Footwear[] updatedProductList = null;
        try { //IF TEXT FILE HAS MORE THAN 0 PRODUCT
            id = "F" + String.format("%04d", currentProductList.length+1);
            updatedProductList = new Footwear[currentProductList.length+1];
        } catch (NullPointerException e) { //IF TEXT FILE DOES NOT HAVE ANY PRODUCT YET
            id = "F0001";
            updatedProductList = new Footwear[1];
        }

        try { //IF TEXT FILE HAS MORE THAN 0 PRODUCT
            for (int i = 0; i < currentProductList.length; i++) //COPY ALL OLD PRODUCT DATA INTO NEW PRODUCT ARRAY
            {
                updatedProductList[i] = currentProductList[i];
            }
            updatedProductList[currentProductList.length] = new Footwear(id, name, price, size, material); //APPEND NEW PRODUCT DETAIL ON LAST INDEX OF NEW PRODUCT ARRAY
        
        } catch (NullPointerException e) { //IF TEXT FILE DOES NOT HAVE ANY PRODUCT YET
            updatedProductList[0] = new Footwear(id, name, price, size, material);
        }
        
        
        //WRITE INTO FILE
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("footwear.txt"))) {
            for (Footwear product : updatedProductList) {
                bw.write(product.getProductID() + "," + product.getProductName() + "," + product.getUnitPrice() + "," + product.getSize() + "," + product.getMaterial() + ";");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void writeClothesToFile() {
        
        Scanner scan = new Scanner(System.in);

        //RETRIEVE ALL PRODUCT DATA FROM TEXT FILE
        Clothes clothesObj = new Clothes();
        Clothes[] currentProductList = clothesObj.readProductsFromFile();
        
        //PROMPT USER TO ADD PRODUCT DETAILS
        String name;double price = 0;String size;String fabricType;boolean isInvalid;
        System.out.print("Clothes Name: ");
        name = scan.nextLine();
        do {
            try {
                isInvalid = false;
                System.out.print("Unit Price: ");
                price = scan.nextDouble();
                scan.nextLine();
            } catch (Exception e) {
                isInvalid = true;
                System.out.println( "Invalid Input!\n");
                scan.nextLine();
            }
            if(price<=0){
            	System.out.println("Price cannot below or equals to 0.\n");
            	isInvalid = true;
            }
        } while (isInvalid == true);
        
        System.out.print("Size: ");
        size = scan.nextLine();
        System.out.print("Fabric Type: ");
        fabricType = scan.nextLine();

        //AUTOMATE PRODUCT ID
        String id;
        Clothes[] updatedProductList = null;
        try { //IF TEXT FILE HAS MORE THAN 0 PRODUCT
            id = "C" + String.format("%04d", currentProductList.length+1);
            updatedProductList = new Clothes[currentProductList.length+1];
        } catch (NullPointerException e) { //IF TEXT FILE DOES NOT HAVE ANY PRODUCT YET
            id = "C0001";
            updatedProductList = new Clothes[1];
        }

        try { //IF TEXT FILE HAS MORE THAN 0 PRODUCT
            for (int i = 0; i < currentProductList.length; i++) //COPY ALL OLD PRODUCT DATA INTO NEW PRODUCT ARRAY
            {
                updatedProductList[i] = currentProductList[i];
            }
            updatedProductList[currentProductList.length] = new Clothes(id, name, price, size, fabricType); //APPEND NEW PRODUCT DETAIL ON LAST INDEX OF NEW PRODUCT ARRAY
        
        } catch (NullPointerException e) { //IF TEXT FILE DOES NOT HAVE ANY PRODUCT YET
            updatedProductList[0] = new Clothes(id, name, price, size, fabricType);
        }
        
        
        //WRITE INTO FILE
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("clothes.txt"))) {
            for (Clothes product : updatedProductList) {
                bw.write(product.getProductID() + "," + product.getProductName() + "," + product.getUnitPrice() + "," + product.getSize() + "," + product.getfabricType() + ";");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void removeProductsFromFile(){
        Scanner scan = new Scanner(System.in);

        //RETRIEVE ALL PRODUCT DATA FROM TEXT FILE
        Product accessoriesObj = new Accessories();
        Product[] currentProductList = accessoriesObj.readProductsFromFile();

        //PROMPT USER TO ADD PRODUCT DETAILS
        String productID;
        System.out.print("Product ID: ");
        productID = scan.nextLine();

        //CHECK EQUAL PRODUCT ID
        boolean found = false;
        int foundIndex = 0;
        for (int i = 0; i < currentProductList.length; i++)
        {
            if (productID.equals(currentProductList[i].getProductID())) //IF FOUND SAME PRODUCT ID
            {
                found = true;
                foundIndex = i;
                break;
            }
        }

        if (found == true)
        {
            Product[] updatedProductList = new Product[currentProductList.length - 1];
            //STORE EVERY PRODUCT BEFORE THE REMOVED PRODUCT IN UPDATED ARRAY
            System.arraycopy(currentProductList, 0, updatedProductList, 0, foundIndex);
            System.arraycopy(currentProductList, foundIndex+1, updatedProductList, foundIndex, updatedProductList.length-foundIndex);

            //WRITE INTO FILE
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("accessories.txt"))) {
                for (Product product : updatedProductList) {
                    bw.write(product.getProductID() + "," + product.getProductName() + "," + product.getUnitPrice() + ";");
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        else {
            System.out.println("Product ID not found\n");
        }
        
    }

    public static void removeFootwearsFromFile(){
        Scanner scan = new Scanner(System.in);

       //RETRIEVE ALL PRODUCT DATA FROM TEXT FILE
       Footwear footwearObj = new Footwear();
       Footwear[] currentProductList = footwearObj.readProductsFromFile();

       //PROMPT USER TO ADD PRODUCT DETAILS
       String productID;
       System.out.print("Product ID: ");
       productID = scan.nextLine();

       //CHECK EQUAL PRODUCT ID
       boolean found = false;
       int foundIndex = 0;
       for (int i = 0; i < currentProductList.length; i++)
       {
           if (productID.equals(currentProductList[i].getProductID())) //IF FOUND SAME PRODUCT ID
           {
               found = true;
               foundIndex = i;
               break;
           }
       }

       if (found = true)
       {
           Footwear[] updatedProductList = new Footwear[currentProductList.length - 1];
           //STORE EVERY PRODUCT BEFORE THE REMOVED PRODUCT IN UPDATED ARRAY
           System.arraycopy(currentProductList, 0, updatedProductList, 0, foundIndex);
           System.arraycopy(currentProductList, foundIndex+1, updatedProductList, foundIndex, updatedProductList.length-foundIndex);

            //WRITE INTO FILE
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("footwear.txt"))) {
                for (Footwear product : updatedProductList) {
                    bw.write(product.getProductID() + "," + product.getProductName() + "," + product.getUnitPrice() + "," + product.getSize() + "," + product.getMaterial() + ";");
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
       }

    }

    public static void removeClothesFromFile(){
        Scanner scan = new Scanner(System.in);

       //RETRIEVE ALL PRODUCT DATA FROM TEXT FILE
       Clothes clothesObj = new Clothes();
       Clothes[] currentProductList = clothesObj.readProductsFromFile();

       //PROMPT USER TO ADD PRODUCT DETAILS
       String productID;
       System.out.print("Product ID: ");
       productID = scan.nextLine();

       //CHECK EQUAL PRODUCT ID
       boolean found = false;
       int foundIndex = 0;
       for (int i = 0; i < currentProductList.length; i++)
       {
           if (productID.equals(currentProductList[i].getProductID())) //IF FOUND SAME PRODUCT ID
           {
               found = true;
               foundIndex = i;
               break;
           }
       }

       if (found == true)
       {
           Clothes[] updatedProductList = new Clothes[currentProductList.length - 1];
           //STORE EVERY PRODUCT BEFORE THE REMOVED PRODUCT IN UPDATED ARRAY
           System.arraycopy(currentProductList, 0, updatedProductList, 0, foundIndex);
           System.arraycopy(currentProductList, foundIndex+1, updatedProductList, foundIndex, updatedProductList.length-foundIndex);

            //WRITE INTO FILE
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("clothes.txt"))) {
                for (Clothes product : updatedProductList) {
                    bw.write(product.getProductID() + "," + product.getProductName() + "," + product.getUnitPrice() + "," + product.getSize() + "," + product.getfabricType() + ";");
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
       }

    }

    public static void topActiveCustomer(){
        Scanner input = new Scanner(System.in);
        Order orderObj = new Order();
        Member memberObj = new Member();
        Member[] existingMembers = memberObj.readMembersFromFile();
        Object[][] ordersMade = new Object[existingMembers.length][2];
        Object[][] topActive = new Object[3][2];
        int currentOrderID, count = 0, x = 0, mon = 0;
        String currentMemberID;

        // Get month from user		
		do{
			 try{
				System.out.print("Enter the month of report: ");
				mon = input.nextInt();
				input.nextLine();
			 }catch(InputMismatchException e){
				System.out.println( "You can only enter integer!\n");
				input.nextLine();
			 }
			 if(mon == 0 || mon > 12){
			 	System.out.println("Enter within month 1-12.\n");
			 }	
		}while(mon == 0 || mon > 12);
        //convert mon to string			
		String mm = String.format("%02d", mon);
        ArrayList<Order> orderLine = orderObj.readFromOrder(); //store orderID from order.txt with corresponding month

        for(Member newMember: existingMembers){
            currentMemberID = newMember.getMemID();
            ordersMade[x][0] = currentMemberID;
            ordersMade[x][1] = 0;
            count = 0;
            for(Order orders: orderLine){
                Date date = orders.getOrderDate();
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd"); 
                String dateStr = dateFormat.format(date); //convert Date to String
                
                if(dateStr.substring(5,7).equals(mm)){
                    if(orders.getMember().getMemID().equals(currentMemberID)){
                        count++;
                    }
                    // if(count != 0 && orders.getMember().getMemID().equals(currentMemberID)){
                    //     int originalValue = (Integer)ordersMade[x][1];
                    //     ordersMade[x][1] = originalValue + 1;
                    // }
                }
                
            }
            ordersMade[x][1] = count;
            x++;
        }
 
        //analyze the 3 highest qty
		int m1 = Integer.MIN_VALUE;
		int m2 = Integer.MIN_VALUE;
		int m3 = Integer.MIN_VALUE;
        
        for(int row = 0; row < existingMembers.length; row++){
            int orderCount = (Integer)ordersMade[row][1];
            String topMember = (String)ordersMade[row][0];
            if(orderCount > m1){
                m3 = m2;
                m2 = m1;
                m1 = orderCount;
                topActive[2][0] = topActive[1][0];
                topActive[1][0] = topActive[0][0];
                topActive[0][0] = topMember;
            }
            else if(orderCount > m2){
				m3 = m2;
				m2 = orderCount;
                topActive[2][0] = topActive[1][0];
                topActive[1][0] = topMember;
			}
			else if(orderCount > m3){
				m3 = orderCount;
                topActive[2][0] = topMember;
			}
        }

        topActive[0][1] = m1;
        topActive[1][1] = m2;
        topActive[2][1] = m3;

        //print the top active customers
		System.out.println("Top active customers: \n");
		for(int i=0; i<3; i++){
			int index = i+1;
			System.out.println(index + ". Customer ID: " + topActive[i][0] + "\nNo. of Orders Made: " + topActive[i][1]);
			System.out.println();
		}
    }

    public static void topSellingItem(){
		Scanner input = new Scanner(System.in);
        Order orderObj = new Order();
		ArrayList<ProductLine> product = new ArrayList<>(); //store each productID, to accumulate the qty
		ProductLine[] topSelling = new ProductLine[3];
		boolean found = false;
		int mon = 0;

		for(int i =0; i<3; i++){
			Product productList = new Accessories("-", "-", 0);
			topSelling[i] = new ProductLine(productList, 0); //initialize to empty first
		}

        // Get month from user		
		do{
			 try{
				System.out.print("Enter the month of report: ");
				mon = input.nextInt();
				input.nextLine();
			 }catch(InputMismatchException e){
				System.out.println( "You can only enter integer!\n");
				input.nextLine();
			 }
			 if(mon == 0 || mon > 12){
			 	System.out.println("Enter within month 1-12.\n");
			 }	
		}while(mon == 0 || mon > 12);
		//convert mon to string			
		String mm = String.format("%02d", mon);
        ArrayList<Order> oID = orderObj.readFromOrder(); //store orderID from order.txt with corresponding month
	    ArrayList<ProductLine> products = new ArrayList<>();
	    //title
        System.out.println("\n\t\t -------------------------------------------------------------------\n\t\t\t\t\tTop Selling Items for " + printMonth(mm)+"\n\t\t -------------------------------------------------------------------");

		for(Order orderID: oID){//from productLine.txt
            Date date = orderID.getOrderDate();
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd"); 
            String dateStr = dateFormat.format(date); //convert Date to String

            if(dateStr.substring(5,7).equals(mm)){
                products = orderObj.readFromOrderLine(orderID.getOrderID());
                for(ProductLine item: products){
                    for(ProductLine newItem: product){//if item has been existed, update the qty
                        if(item.getProduct().getProductName().equals(newItem.getProduct().getProductName())){
                            newItem.setQty(newItem.getQty() + item.getQty());
                            found = true;
                        }
                    }
                    if(!found){//if the item hasnt exist in the product array list before, add it in
                        product.add(item);
                    }
                }
            }
		}
		//analyze the 3 highest qty
		int h1 = Integer.MIN_VALUE;
		int h2 = Integer.MIN_VALUE;
		int h3 = Integer.MIN_VALUE;
		
		for(ProductLine productQty: product){
			if(productQty.getQty() > h1){
				h3 = h2;
				h2 = h1;
				h1 = productQty.getQty();
				topSelling[2] = topSelling[1];
				topSelling[1] = topSelling[0];
				topSelling[0] = productQty;
			}
			else if(productQty.getQty()>h2){
				h3 = h2;
				h2 = productQty.getQty();
				topSelling[2] = topSelling[1];
				topSelling[1] = productQty;
			}
			else if(productQty.getQty()>h3){
				h3 = productQty.getQty();
				topSelling[2] = productQty;
			}
			
		}
		System.out.println("\t\t _____________________________________________________________________");
        System.out.printf("\t\t|%-4s|%12s|%30s|%20s|\n","No.","Product ID ","Product Name          ","Number Sold");
        System.out.println("\t\t|____|____________|______________________________|____________________|");
		//print the highest selling items
		for(int i=0; i<3; i++){
			int index = i+1;
            System.out.printf("\t\t|%4d|%12s|%30s|%20d|\n",index,topSelling[i].getProduct().getProductID(),topSelling[i].getProduct().getProductName(),topSelling[i].getQty());
		}
        System.out.println("\t\t|____|____________|______________________________|____________________|");
    }
	
	//reporting feature
    public static void salesRevenue() {
		Scanner input = new Scanner(System.in);

		Order obj = new Order();
        ArrayList<Order> orders = obj.readFromOrder();
        String currentM, previousM;
        double totalP = 0.0, totalC = 0.0, percent = 0.0;
        int mon = 0;

        // Get month from user		
		do{
			 try{
				System.out.print("Enter the month of report: ");
				mon = input.nextInt();
				input.nextLine();
			 }catch(Exception e){
				System.out.println( "You can only enter integer!\n");
				input.nextLine();
			 }
			 if(mon == 0 || mon > 12){
			 	System.out.println("Enter within month 1-12.\n");
			 }	
		}while(mon == 0 || mon > 12);	
		 	
        //Calculate previous month
        if(mon == 1){
        	previousM = "12";
        }
        else{
        	int previousMonth = mon - 1;
        	previousM = String.format("%02d", previousMonth);

        }
        currentM = String.format("%02d", mon);

        //title
        System.out.println("\n\t\t\t\t-------------------------------------------------------------------\n\t\t\t\t\t\tMonthly Sales Revenue Report for " + printMonth(currentM)+"\n\t\t\t\t-------------------------------------------------------------------");

        //LOOP FOR ALL ORDERS
        for (Order order : orders)
        {
            
            ArrayList<ProductLine> productLines = order.readFromOrderLine(order.getOrderID());

            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd"); 
            String orderMonth = dateFormat.format(order.getOrderDate()).substring(5, 7); //convert Date to String

            if (orderMonth.equals(currentM))
            {
                for (ProductLine productLine : productLines)
                {
                    totalC += productLine.getProduct().getUnitPrice() * productLine.getQty();
                }
            }
            else if (orderMonth.equals(previousM))
            {
                for (ProductLine productLine : productLines)
                {
                    totalP += productLine.getProduct().getUnitPrice() * productLine.getQty();
                }

            }

        }

        //Avoid division by zero error
        if (totalP != 0.0) {
            percent = (totalC / totalP) * 100;
        }
        else if(totalP == 0.0 && totalC == 0.0){
            percent=-1;
        }
        else if(totalP == 0.0){
            percent = 100;
        }

        System.out.println("\t\t\t\t\t-----------------------------------------------------");    
        //print
        System.out.printf("\t\t\t\t\t|%-6s%10s%-10s| RM %20.2f|\n","Total",printMonth(previousM)," Sales",totalP); 
        System.out.printf("\t\t\t\t\t|%-6s%10s%-10s| RM %20.2f|\n","Total",printMonth(currentM)," Sales",totalC);   
        
		if (totalP == 0.0){
        	System.out.printf("\t\t\t\t\t|%s%-12s| RM %20.2f|\n","Sales Revenue " ,printMonth(previousM),0.00);
        }else if (totalC == 0.0){
            System.out.printf("\t\t\t\t\t|%s%-12s| RM %20.2f|\n","Sales Revenue " ,printMonth(currentM),0.00);
        }
        System.out.println("\t\t\t\t\t-----------------------------------------------------");       
        if (percent < 100 && percent != -1) {
            System.out.println("\t\t\tThe sales revenue of " + printMonth(currentM) + " decreased by " + String.format("%.2f", 100 - percent) + "% compared to the sales revenue of " + printMonth(previousM) + ".\n");
        } else if (percent > 100) {
            System.out.println("\t\t\tThe sales revenue of " + printMonth(currentM) + " increased by " + String.format("%.2f", percent) + "% compared to the sales revenue of " + printMonth(previousM) + ".\n");
        } else if (percent == 100) {
            System.out.println("\t\t\tThe sales revenue of " + printMonth(currentM) + " increased by " + String.format("%.2f", percent) + "% compared to the sales revenue of " + printMonth(previousM) + ".\n");
        } else if (percent == 0){
            System.out.println("\t\t\tThe sales revenue of " + printMonth(currentM) + " is the same as compared to the sales revenue of " + printMonth(previousM) + ".\n");
        } else if (percent == -1){
            System.out.println("\t\t\t\t\t\tThe sales of " + printMonth(currentM) + " and " + printMonth(previousM) + " are RM 0.\n");
        } 
    }

	public static String printMonth(String mm){
		//print the month (string)
		if(mm.equals("01")){
			return "January";
		}
		else if(mm.equals("02")){
			return "February";
		}
		else if(mm.equals("03")){
			return "March";
		}
		else if(mm.equals("04")){
			return "April";
		}
		else if(mm.equals("05")){
			return "May";
		}
		else if(mm.equals("06")){
			return "June";
		}
		else if(mm.equals("07")){
			return "July";
		}
		else if(mm.equals("08")){
			return "August";
		}
		else if(mm.equals("09")){
			return "September";
		}
		else if(mm.equals("10")){
			return "October";
		}
		else if(mm.equals("11")){
			return "November";
		}
		else if(mm.equals("12")){
			return "December";
		}
		return "";

	}
}