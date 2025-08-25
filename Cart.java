/**
 * @(#)Cart.java
 *
 *
 * @author 
 * @version 1.00 2023/8/29
 */


import java.io.*;
import java.util.ArrayList;

public class Cart {

	private Member member;
	private ArrayList<ProductLine> productLine;
		
    // Constructors
    public Cart() {
    	
    }

	public Cart(Member member){
		this.member = member;
	}

	public Cart(Member member, ArrayList<ProductLine> productLine) {
		this.member = member;
		this.productLine = productLine;
	}

    //getter and setter
	// Getter for the 'member' field
    public Member getMember() {
        return member;
    }

    // Setter for the 'member' field
    public void setMember(Member member) {
        this.member = member;
    }

    // Getter for the 'productLines' field
    public ArrayList<ProductLine> getProductLines() {
        return productLine;
    }

    // Setter for the 'productLines' field
    public void setProductLines(ArrayList<ProductLine> productLine) {
        this.productLine = productLine;
    }

    //method
    public boolean equals(Object obj){
		if(obj instanceof Cart){
			Cart otherObj = (Cart) obj;
			return this.getMember().getMemID().equals(otherObj.getMember().getMemID());
		}
		return false;
	}
    
	public void removeItem(String productID) {
		ArrayList<Cart> carts = readFromCart(); // Get cart items
		ArrayList<Cart> storeBack = new ArrayList<>();
	
		for (Cart cart : carts) {
			boolean check = this.equals(cart);
			if (!check) {
				storeBack.add(cart); // Keep carts belonging to other members
			} else {
				// Check each product line in the current cart for removal
				ArrayList<ProductLine> productLines = cart.getProductLines();
				ArrayList<ProductLine> updatedProductLines = new ArrayList<>();
	
				for (ProductLine productLine : productLines) {
					if (!productID.equals(productLine.getProduct().getProductID())) {
						updatedProductLines.add(productLine); // Keep non-matching product lines
					}
				}
	
				// Update the cart with the filtered product lines
				cart.setProductLines(updatedProductLines);
				storeBack.add(cart);
			}
		}
	
		overwriteCart(storeBack); // Save the updated cart data
	}
	
	//clear cart item
	public void clearCart() {
		ArrayList<Cart> carts = readFromCart(); //carts array list
		ArrayList<Cart> storeBack = new ArrayList<>();
		for(Cart cart: carts){
			boolean check = this.equals(cart);
			if(!check){
				storeBack.add(cart);
			}
		}
        overwriteCart(storeBack);
    }
    
    //write to text file
	public void writeToCart(ArrayList<ProductLine> productLine) { //true = append, false = rewrite
		String fileName = "cartLine.txt";
	    try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName, true))) { // Open the file in append mode
	        for (ProductLine orderLine : productLine) {
	            bw.write(member.getMemID() + "," + orderLine.getProduct().getProductID() + "," + orderLine.getQty());
	            bw.newLine();
	        }
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}

	public void overwriteCart(ArrayList<Cart> carts) {
		String fileName = "cartLine.txt";
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName, false))) {
			for (Cart cart : carts) {
				for (ProductLine productLine : cart.getProductLines()) {
					bw.write(cart.getMember().getMemID() + "," + productLine.getProduct().getProductID() + "," + productLine.getQty());
					bw.newLine();
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	//print cart item
	public void printCart() {
		int count = 1;
		boolean found = false;
		ArrayList<Cart> carts = readFromCart();
		for (Cart cart : carts) {
			boolean check = this.equals(cart);
				if (check) { // Check if the cart belongs to the current member
					found = true;
				for (ProductLine productLine : cart.getProductLines()) {
					String productID = productLine.getProduct().getProductID();
					Promo promo = new Promo();
					Product[] fromProduct = promo.checkCategory(productID.charAt(0));
					fromProduct = promo.checkPromo(fromProduct);
		
					for (Product fromProd : fromProduct) {
						if (productID.equals(fromProd.getProductID())) {
							System.out.println("Item " + count + "\n------");
							count++;
							Product prod = new Footwear(fromProd.getProductID(), fromProd.getProductName(), fromProd.getUnitPrice());
							ProductLine prodLine = new ProductLine(prod, productLine.getQty());
							
							System.out.println(prodLine.toString());
							System.out.println();
							//break; // Exit the innermost loop for this product
						}
					}
					break;
				}
			}
		}
		if(!found){
			System.out.println("Your cart is empty.\n");
		}
	}
	
	
    //read from text file
	public ArrayList<Cart> readFromCart() {
		ArrayList<Cart> carts = new ArrayList<>();
	    String fileName = "cartLine.txt";
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {//member id, prod id, qty
            	String[] parts = line.split(","); //split the string
				Product product = new Footwear(parts[1].trim(), "", 0.0);//prodID, prodName, unitPrice
				ProductLine pLine = new ProductLine(product, Integer.parseInt(parts[2].trim()));
				ArrayList<ProductLine> productLine = new ArrayList<>();
				productLine.add(pLine);
				Member mem = new Member(parts[0]);
				Cart cart = new Cart(mem, productLine);
				carts.add(cart);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
	    return carts;
	}
	    
}
