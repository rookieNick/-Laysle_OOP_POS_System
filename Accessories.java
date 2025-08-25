import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Accessories extends Product{

    //constructors--------------------------
    public Accessories()
    {
        super();
    }

    public Accessories(Promo promo){
        super(promo);
    }

    public Accessories (String productID)
    {
        super(productID,"",0.0);
    }

    public Accessories(String productID, String productName, double unitPrice)
    {
        super(productID, productName, unitPrice);
    }
    //----------------------------------------

    
    //methods------------------------------
    public String toString()
    {
        return super.toString();
    }

    public Accessories[] readProductsFromFile() 
    {
        Accessories[] products = null;
        try (BufferedReader br = new BufferedReader(new FileReader("accessories.txt"))) {
            String line;
            int index = 0;

            //READ UNTIL EOF
            while ((line = br.readLine()) != null) {

                //SPLIT EACH PRODUCT
                String[] productData = line.split(";");
                for (String data : productData) {

                    //SPLIT EACH PRODUCT ATTRIBUTES
                    String[] attributes = data.split(",");

                    String productID = attributes[0];
                    String productName = attributes[1];
                    double unitPrice = Double.parseDouble(attributes[2]);

                    //ASSIGN PRODUCT ARRAY SIZE BASED ON HOW MANY PRODUCTS IN FILE
                    if (products == null) {
                        products = new Accessories[productData.length];
                    }

                    //ASSIGN ALL DATA IN TEXT FILE INTO PRODUCTS OBJECT ARRAY
                    products[index] = new Accessories(productID, productName, unitPrice);
                    index++;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return products;
    }


    public void displayProductDetails()
    {
        Accessories accessoriesObj = new Accessories();
        Accessories[] productList = accessoriesObj.readProductsFromFile();

        //CHECK IF PRODUCT HAS PROMO
        Promo promoObj = new Promo();
        productList = promoObj.checkPromo(productList); 

        System.out.printf("%-5s%-15s%-50s%-15s\n","No.","Product ID","Product Name","Unit Price");
        int i = 1;
        for (Accessories product : productList)
        {
            System.out.printf("%-5d",i++);
            System.out.println(product.toString());
        }
    }

    public boolean equals(Object o)
    {
        Accessories otherObj = (Accessories) o;
        if (this.getProductID().equals(otherObj.getProductID()))
        {
            return true;
        }
        else
        {
            return false;
        }
    }


    //------------------------------
}
