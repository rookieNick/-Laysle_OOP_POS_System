/**
 * @(#)ProductLine.java
 *
 *
 * @author 
 * @version 1.00 2023/9/17
 */


public class ProductLine {
	private Product product;
	private int qty;
	
	//constructors
	public ProductLine(){
	}
	
	public ProductLine(Product product, int qty){//for cart item
		this.product = product;
		this.qty = qty;
	}
	
	//getter and setter
	public Product getProduct(){
		return product;
	}
	
	public int getQty(){
		return qty;
	}
	
	public void setProduct(Product product){
		this.product = product;
	}
    
    public void setQty(int qty){
    	this.qty = qty;
    }

	public String toString(){
		return  "Product ID: " + getProduct().getProductID() + "\nProduct Name: "  + getProduct().getProductName() + "\nProduct Price: " + getProduct().getUnitPrice() + "\nQuantity: "  + getQty() + "\n============================";  
	}
    
}