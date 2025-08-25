import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

public abstract class Product{
    private String productID;
    private String productName;
    private double unitPrice;
    private Promo promo;

    //constructors--------------------------
    protected Product()
    {
        this("","",0.0);
    }

    protected Product (String productID)
    {
        this(productID,"",0.0);
    }

    protected Product(Promo promo){
        this.promo = promo;
    }

    protected Product(String productID, String productName, double unitPrice)
    {
        this.productID = productID;
        this.productName = productName;
        this.unitPrice = unitPrice;
    }

    //----------------------------------------

    //setters----------------------------------------
    public void setProductID(String newProductID)
    {
        productID = newProductID;
    }
    public void setProductName(String newProductName)
    {
        productName = newProductName;
    }
    public void setUnitPrice(double newUnitPrice)
    {
        unitPrice = newUnitPrice;
    }
    public void setPromo(Promo promo){
        this.promo = promo;
    }

    //----------------------------------------

    //getters---------------------------------------
    public String getProductID()
    {
        return productID;
    }
    public String getProductName()
    {
        return productName;
    }
    public double getUnitPrice()
    {
        return unitPrice;
    }
    public Promo getPromo(){
        return promo;
    }

    //---------------------------------------

    //methods------------------------------
    public String toString()
    {
        return String.format("%-15s%-50s%-15.2f",productID, productName, unitPrice);
    }

    public abstract Product[] readProductsFromFile();

    public abstract void displayProductDetails();

    public abstract boolean equals(Object o);

    //------------------------------
}
