//for user input
import java.util.Scanner;
//for date
import java.io.*;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.text.ParseException;

public class Payment {
	private String paymentID;
	private Date datePaid;
	private String method;
	private double totalPrice=0.00;	
	private double subtotal=0.00;	
	private double discount=0.00;

    public Payment(String paymentID, double totalPrice, String method) {
        this.paymentID = paymentID;
        this.totalPrice = totalPrice;
        this.method = method;
    }
    
	public Payment(){
		datePaid = new Date();			
	}
	
	public Payment(String paymentID){
		this.paymentID = paymentID;
		datePaid = new Date();			
	}
	
    public String getMethod() {
        return method;
    }
	
	public double getTotalPrice(){
		return totalPrice;
	}
	
	public double getSubtotal(){
		return subtotal;
	}
	
	public Date getDatePaid(){
		return datePaid;
	}	
		
	public double getDiscount(){
		return discount;
	}		
		
	//create payment for credit card 
	public void writeToPayment(CreditCard card,Payment payment,Member member,Order order) {
	    try (BufferedWriter write = new BufferedWriter(new FileWriter("payment.txt", true))) {	
	        // Format the date to a specific format
	        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String formattedDate = dateFormat.format(new Date());
	
	        // Write the payment data to the file
	       			 write.write(payment.getPaymentID()+ ","+ member.getMemID() + "," + order.getOrderID() + "," + formattedDate + "," +
	                 payment.getTotalPrice() + "," +  payment.getMethod() + "," + card.getBankName());
	       		        write.newLine();
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}    
	
	//create payment for ewallet	
	public void writeToPayment(Ewallet ewallet,Payment payment,Member member,Order order) {
	    try (BufferedWriter write = new BufferedWriter(new FileWriter("payment.txt", true))) {	
	        // Format the date to a specific format
	        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String formattedDate = dateFormat.format(new Date());
	
	        // Write the order data to the file
	       			 write.write(payment.getPaymentID() + ","+ member.getMemID()+ "," + order.getOrderID() + "," + formattedDate + "," +
	                 payment.getTotalPrice() + "," +  payment.getMethod() + "," + ewallet.getWalletType());
	       		        write.newLine();
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	} 
		
	  
	public void setSubtotal(double subtotal){
		this.subtotal=subtotal;
	}
	
	public void setMethod(String method) {
        this.method = method;
    }
    

	public void setTotalPrice(double totalPrice){
		this.totalPrice= totalPrice;
	}
	
	public void setDiscount(double discount){
		this.discount= discount;
	}
	
	//read orders to print receipt
	public List<String> readOrders(Member member, Order order) {
    String filePath = "orderLine.txt"; // Provide the correct file path
    List<String> matchingOrders = new ArrayList<>();
    Payment payment = new Payment();
    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        String line;
        while ((line = reader.readLine()) != null) {
            // Process each line as needed
            String[] parts = line.split(",");
            if (parts.length >= 5) {
                int orderID = Integer.parseInt(parts[0]);
                String productID = parts[1];
                String productName = parts[2];
                double price = Double.parseDouble(parts[3]);
                int quantity = Integer.parseInt(parts[4]);
                // Check member and order criteria
                if (order.getOrderID() == orderID) {
                    // Calculate subtotal
                    double subtotal = price * quantity;
					payment.setSubtotal(subtotal);
					
                    // Accumulate the matching orders
                    String orderInfo = String.format("%-15s", productID) + String.format("%-30s", productName) +
                            String.format("%15.2f", price) + String.format("%12d", quantity) +
                            String.format("%15.2f", subtotal);
                    matchingOrders.add(orderInfo);

                    // You may want to calculate total and discount here if needed
                    calculateTotal(payment);
                    calculateDiscount();
                }
            }
        }
    } catch (IOException e) {
        e.printStackTrace();
    }

    return matchingOrders;
}
  	
  	//read payment for report
  	public String getPaymentID() {
    	String filePath = "payment.txt"; // Provide the correct file path
		String lastPaymentID= "PYM000000001";
    	try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
	        String line;
	        while ((line = reader.readLine()) != null) {
	            // Process each line as needed
	            String[] parts = line.split(",");
	            if (parts.length >= 7) { // Ensure there are enough fields
	                String paymentID = parts[0];              
	                 
	                lastPaymentID = paymentID;
	                }
             }
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	    
		SimpleDateFormat formatter = new SimpleDateFormat("ddMMyy");
    	String current = formatter.format(new Date()); 
		String date =   lastPaymentID.substring(3, 9);
		String number = lastPaymentID.substring(9, 12);
		if (date.equals(current)){
			int numberConvert = Integer.parseInt(number)+1;
			paymentID= "PYM" + current+(String.format("%03d" , numberConvert));
		}else{
			paymentID= "PYM" + current+"001";
		}
		return paymentID;	 
	}
  
		public int getMonthFromDateTime(String dateTime) {
		    // Parse the date and extract the month (assuming the date format is "yyyy-MM-dd HH:mm:ss")
		    String[] parts = dateTime.split(" ");
		    String[] dateParts = parts[0].split("-");
		    return Integer.parseInt(dateParts[1]);
		}

		
	public String getReceiptHeader(Payment payment){
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
    	String current = formatter.format(new Date()); 
		return "Payment ID - " + payment.getPaymentID() + "\t\t\t\t\t\t\t\t\t\t\tDate - " +  current +"\n" +
			"===================================================================================================\n"+
				String.format("%-15s" , "Product ID") + String.format("%-30s" , "Product Name") 
			+String.format("%15s" ,"Unit Price")+String.format("%12s" , "Quanitity") +  String.format("%15s" , "Subtotal\n") 
				+ "===================================================================================================";

	}
	
	public String getReceiptFooter(){
		double lastTotal=getTotalPrice()-(getTotalPrice()*getDiscount());
		return "===================================================================================================\n"+
				String.format("%67s" , "Total") + String.format("%20.2f" , getTotalPrice()) + "\n" + String.format("%70s(%.2f%%)" , "Discount" , getDiscount()*100)+ 
				String.format("%10.2f" , getTotalPrice()*getDiscount()) + "\n"	+String.format("%67s" , "Total") + String.format("%20.2f" ,lastTotal ) ;
	}	
		
	public void calculateTotal(Payment payment){
		totalPrice += payment.getSubtotal();
	}
	
	public void calculateDiscount(){
		if(totalPrice >= 200){
    		discount = 0.1;
    	}
    	else if(totalPrice >= 100){
    		discount = 0.05;
    	}
    	else {
    		discount = 0.00;
    	}
    	setDiscount(discount);
	} 
	 
	//member point
	public int deductPriceUseMem(Member member){
			return Math.round(member.getMemPoint()/10);
	}
	
	public void addMemberPoint(Payment payment,Member member){
		int renewedPoint=member.getMemPoint();
		int addPoint= (int)(payment.getTotalPrice()/10);
		int totalPoint = renewedPoint + addPoint;
		System.out.println("Your member point now has updated to "+totalPoint);
		member.setMemPoint(totalPoint);
		member.updateMemberPoint(member);
	}
	

	public void makePayment(Member member,Order order){
		Scanner input=new Scanner(System.in);	
		Payment payment = new Payment();
		CreditCard card = new CreditCard();
		Ewallet ewallet = new Ewallet();
		
		System.out.println(payment.getReceiptHeader(payment));			
		List<String> matchingOrders = payment.readOrders(member, order);
		if (matchingOrders.isEmpty()) {
		    System.out.println("No orders found.");
		} else {
		    for (String orderInfo : matchingOrders) {
		        System.out.println(orderInfo);
		    }
		}
		System.out.println(payment.getReceiptFooter());
		char ans;
		if(member.getMemPoint()>=10){
			do{
			System.out.print("Do you want to use your member point "+member.getMemPoint()+ " (Y-Yes , N-No) ? ");
			ans = input.next().toUpperCase().charAt(0);
			double lastTotal=payment.getTotalPrice()-(payment.getTotalPrice()*payment.getDiscount());
			int deductUsingMem=0;
			int totalPoint=0;
			if(Character.toUpperCase(ans)=='Y'){
				deductUsingMem = payment.deductPriceUseMem(member);
				totalPoint=member.getMemPoint()-(deductUsingMem*10);
				System.out.println("Point Left     - "+ totalPoint);
				member.setMemPoint((totalPoint));
				System.out.println("Price deducted - RM "+ deductUsingMem + ".00");
				lastTotal=lastTotal-deductUsingMem ;
				System.out.println("Total          - RM " + String.format("%.2f" ,lastTotal)+"\n");
			}
			payment.setTotalPrice(lastTotal);
		}while(ans!='Y'&&ans!='N');
		}
		
		int choice;
		do{
			System.out.print("1. Credit/Debit Card\n2. E-wallet\nSelect payment type : ");
			choice=input.nextInt();
			if(choice==1){
				//enter bank name
				int bank;
				String bankName=null;
				do{
					input.nextLine();
					System.out.print("\n1. MAYBANK\n2. PUBLIC BANK\n3. CIMB BANK\n4. OCBC BANK\n5. ISLAMIC BANK\n6. OTHERS\nEnter Selected Bank : ");
					bank = input.nextInt();
					switch(bank){
						case 1: bankName="MAYBANK";
							break;
						case 2: bankName="PUBLIC BANK";
							break;
						case 3: bankName="CIMB BANK";
							break;
						case 4: bankName="OCBC BANK";
							break;
						case 5: bankName="ISLAMIC BANK";
							break;
						case 6: 
							System.out.print("Others : ");
							bankName=input.next();
							break;	
						default:
							System.out.println("Error input. Please enter again.");
							break;						
					}
				}while(bank >6 || bank<1);
				card.setBankName(bankName);
				
				//enter account number
				String cardNo;
				do{
					input.nextLine();
					System.out.print("Enter Account Number : ");
					cardNo = input.next();
				}
				while(!(card.validateCreditCardNumber(cardNo)));
				card.setCcNumber(cardNo);
				
				//enter expDate
				String expiredDate;
				do{
					input.nextLine();
					System.out.print("Enter expired date (xx/xx) : ");
					expiredDate = input.next();
				}
				while(!(card.validateExpDate(expiredDate)));
				card.setExpDate(expiredDate);
				
				//enter ccvc
				String ccvc;
				do{
					input.nextLine();
					System.out.print("Enter CCVC : ");
					ccvc = input.next();
				}
				while(!(card.validateCCVC(ccvc)));
				card.setCCVC(ccvc);
				System.out.println(card.toString());
				//set method to credit card
				payment.setMethod("CREDIT CARD");
				payment.writeToPayment(card, payment, member,order);
					
			}else if(choice==2){
				//choose ewallet
				int ewallets;
				String ewalletName=null;
				do{
					input.nextLine();
					System.out.print("\n1. GRAB PAY\n2. TOUCH N GO\n3. BOOST PAY\n4. OTHERS\nEnter Selected E-wallet : ");
					ewallets = input.nextInt();
					switch(ewallets){
						case 1: ewalletName="GRAB PAY";
							break;
						case 2: ewalletName="TOUCH N GO";
							break;
						case 3: ewalletName="BOOST PAY";
							break;
						case 4: 
							System.out.print("Others : ");
							ewalletName=input.next();
							break;	
						default:
							System.out.println("Error input. Please enter again.");
							break;						
					}
				}while(ewallets >4 || ewallets<1);
				ewallet.setWalletType(ewalletName);
				
				//enter phone number
				String phoneNo;
				do{
					input.nextLine();
					System.out.print("Enter phone number : ");
					phoneNo = input.next();
				}while(!(ewallet.validatePhoneNumber(phoneNo)));
				ewallet.setPhoneNumber(phoneNo);
				
				System.out.println(ewallet.toString());
				payment.setMethod("E-WALLET");
				payment.writeToPayment(ewallet, payment, member,order);
				
			}else{
				//error message
				System.out.println("Error input. Please enter again.");
			}
		}while(choice != 1 && choice != 2);
		
		System.out.println("You have succesfully paid. Thank you.");
		
		payment.addMemberPoint(payment,member);
		
}
}