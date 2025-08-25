import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Footwear extends Product{
    private int size;
    private String material;

    //constructor--------------------------
    public Footwear(){

    }

    public Footwear(Promo promo){
        super(promo);
    }
    
    public Footwear(String productID, String productName, double unitPrice)
    {
        super(productID, productName, unitPrice);
        this.size = 9;
        this.material = "";
    }

    public Footwear(String productID, String productName, double unitPrice, int size)
    {
        super(productID, productName, unitPrice);
        this.size = size;
        this.material = "";
    }


    public Footwear(String productID, String productName, double unitPrice, int size, String material)
    {
        super(productID, productName, unitPrice);
        this.size = size;
        this.material = material;
    }
    //--------------------------

    //setter--------------------------------
    public void setSize(int newSize)
    {
        size = newSize;
    }

    public void setMaterial(String newMaterial)
    {
        material = newMaterial;
    }
    //--------------------------------

    //getter--------------------------------
    public int getSize()
    {
        return size;
    }

    public String getMaterial()
    {
        return material;
    }
    //--------------------------------

    //methods------------------------------
    @Override
    public String toString()
    {
        return super.toString() + String.format("%-8d%-20s", size, material);
    }

    public Footwear[] readProductsFromFile() 
    {
        Footwear[] products = null;
        try (BufferedReader br = new BufferedReader(new FileReader("footwear.txt"))) {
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
                    int size = Integer.parseInt(attributes[3]);
                    String material = attributes[4];

                    //ASSIGN PRODUCT ARRAY SIZE BASED ON HOW MANY PRODUCTS IN FILE
                    if (products == null) {
                        products = new Footwear[productData.length];
                    }

                    //ASSIGN ALL DATA IN TEXT FILE INTO PRODUCTS OBJECT ARRAY
                    products[index] = new Footwear(productID, productName, unitPrice, size, material);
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
        Footwear footwearObj = new Footwear();
        Footwear[] productList = footwearObj.readProductsFromFile();
        Promo promoObj = new Promo();

        //CHECK IF PRODUCT HAS PROMO
        productList = promoObj.checkPromo(productList);

        System.out.printf("%-5s%-15s%-50s%-15s%-8s%-20s\n","No.","Product ID","Product Name","Unit Price","Size","Material");
        int i = 1;
        for (Footwear product : productList)
        {
            System.out.printf("%-5d",i++);
            System.out.println(product.toString());        
        }
    }

    public boolean equals(Object o)
    {
        Footwear otherObj = (Footwear) o;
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
