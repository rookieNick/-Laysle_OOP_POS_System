/**
 * @(#)Order.java
 *
 * This class represents an order in the online shopping system.
 * An order contains a list of ordered items (products) and information about the order.
 *
 * @author [Your Name]
 * @version 1.00 2023/8/29
 */

import java.io.*;
import java.util.ArrayList; //import array list class
import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat; //date formatting

public class Order {
	//data member
	private Date orderDate;
    private int orderID; //int, e.g. R001, R is char
	private ArrayList<ProductLine> productLine; 
	private Member member; //member id
    
    // Constructors
    public Order() {
		orderDate = new Date();
		orderID = generateOrderID(); //return id
    }

	public Order(Member member){
		this.member = member;
		orderDate = new Date();
		orderID = generateOrderID(); //return id
	}
	public Order(int orderID, Member member, Date orderDate){
		this.orderID = orderID;
		this.orderDate = orderDate;
		this.member = member;
	}
	public Order(ArrayList<ProductLine> productLine, Member member){//create order
		this.productLine = productLine;
		this.member = member;
		orderDate = new Date();
		orderID = generateOrderID(); //return id
	}

    //getter and setter
    public int getOrderID() {
        return orderID;
    }
	public Date getOrderDate(){
		return orderDate;
	}
	public ArrayList<ProductLine> getProductLine(){
		return productLine;
	}
	public Member getMember(){
		return member;
	}
	public void setProductLine(ArrayList<ProductLine> productLine){
		this.productLine = productLine;
	}
	public void setMember(Member member){
		this.member = member;
	}

    //method
    //convert order id to string
    public String convertOrderID(int oID) {//convert id from the order.txt to string
        return "R" + String.format("%03d", oID);
    }

    //auto-genarated Order ID
    public int generateOrderID() {
    	//get the latest ID
    	ArrayList<Order> orders = readFromOrder();
		int i = orders.size()-1;
		if(i>=0){
			orderID = orders.get(i).getOrderID();
		}
		else{
			orderID = 0;
		}
		return ++orderID;
    }

	public String convertDateFormat(){
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	    String formattedDate = dateFormat.format(orderDate);
		return formattedDate;
	}
    //create order
	public void writeToOrder() {
	    try (BufferedWriter bw = new BufferedWriter(new FileWriter("order.txt", true))) {
	
	        // Format the date to a specific format
	        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String formattedDate = dateFormat.format(orderDate);
	
	        // Write the order data to the file
	        bw.write(orderID + "," + member.getMemID() + "," + formattedDate);
	        bw.newLine();
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}  

	public void writeToOrderLine(ProductLine prodLine) {
	    try (BufferedWriter bw = new BufferedWriter(new FileWriter("orderLine.txt", true))) {
			// Write the order data to the file
	        bw.write(orderID + "," + prodLine.getProduct().getProductID() + "," + prodLine.getProduct().getProductName() + "," + prodLine.getProduct().getUnitPrice() + "," + prodLine.getQty());
	        bw.newLine();
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	} 	

    public boolean equals(Object obj){
		if(obj instanceof Order){
			Order otherObj = (Order) obj;
			return this.getMember().getMemID().equals(otherObj.getMember().getMemID());
		}
		return false;
	}

	public void orderHistory() {
		ArrayList<Order> orders = readFromOrder();

		System.out.println("================================================================\n\t\t\tORDER HISTORY\n================================================================");

		for(Order order: orders){
			boolean check = this.equals(order);
			if(check){
				System.out.println("----------------------------------------------------------------");
				System.out.printf("%-10s%-20s\n","Order ID","Order Date");
				
				System.out.print(order.toString());
				System.out.println("\n----------------------------------------------------------------");

				ArrayList<ProductLine> prodLines = readFromOrderLine(order.getOrderID());

				for(ProductLine prodLine: prodLines){
					ProductLine pLine = new ProductLine(prodLine.getProduct(), prodLine.getQty());
					System.out.printf("%-30s\n",pLine.toString());
					System.out.println("----------------------------------------------------------------");
				}
						
			}
		}
	}

	public String toString(){
		return convertOrderID(getOrderID()) + "	" + convertDateFormat();
	}

    public ArrayList<ProductLine> readFromOrderLine(int oID) {//return productLinessss
		ArrayList<ProductLine> orderLine = new ArrayList<>();
        String fileName = "orderLine.txt";
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
            	String[] parts = line.split(","); //split the string
				if(oID == Integer.parseInt(parts[0])){ //store the product that match the order id
					Product product = new Footwear(parts[1].trim(), parts[2].trim(), Double.parseDouble(parts[3].trim()));//prodID, prodName, unitPrice
					ProductLine pLine = new ProductLine(product, Integer.parseInt(parts[4].trim()));
					orderLine.add(pLine);
				}
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
		productLine = orderLine;
        return productLine;
    }
	
	public ArrayList<Order> readFromOrder() {//return order idssss
		ArrayList<Order> orders = new ArrayList<>();
        String fileName = "order.txt";
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {//order id, orderDate 
            	String[] parts = line.split(","); //split the string
				//store member id
				String memberID = parts[1];
				Member mem = null;
					
				Member memberObj = new Member();
				Member[] memberList = memberObj.readMembersFromFile();
				// read from member file if same member id, store the whole member object
				for (Member member:memberList)
				{
					if (memberID.equals(member.getMemID()))
						{
							mem = member;
							break;
						}
				}
				SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                Date orderDate;
                try {
                    orderDate = dateFormat.parse(parts[2]);
                    Order order = new Order(Integer.parseInt(parts[0]), mem, orderDate);
                	orders.add(order);
                } catch (ParseException e) {
                    e.printStackTrace(); // Handle parsing exception if needed
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return orders; //return list of order id, order date, member id
    }	
}


