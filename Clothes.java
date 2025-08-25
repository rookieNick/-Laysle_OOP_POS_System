import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Clothes extends Product{
    private String size;
    private String fabricType;

    //constructor--------------------------
    public Clothes(){

    }

    public Clothes(Promo promo){
        super(promo);
    }

    public Clothes(String productID, String productName, double unitPrice)
    {
        super(productID, productName, unitPrice);
        this.size = "M";
        this.fabricType = "";
    }

    public Clothes(String productID, String productName, double unitPrice, String size)
    {
        super(productID, productName, unitPrice);
        this.size = size;
        this.fabricType = "";
    }


    public Clothes(String productID, String productName, double unitPrice, String size, String fabricType)
    {
        super(productID, productName, unitPrice);
        this.size = size;
        this.fabricType = fabricType;
    }
    //--------------------------

    //setter--------------------------------
    public void setSize(String newSize)
    {
        size = newSize;
    }

    public void setfabricType(String newfabricType)
    {
        fabricType = newfabricType;
    }
    //--------------------------------

    //getter--------------------------------
    public String getSize()
    {
        return size;
    }

    public String getfabricType()
    {
        return fabricType;
    }
    //--------------------------------

    //methods------------------------------
    @Override
    public String toString()
    {
        return super.toString() + String.format("%-8s%-20s", size, fabricType);
    }

    public Clothes[] readProductsFromFile() 
    {
        Clothes[] products = null;
        try (BufferedReader br = new BufferedReader(new FileReader("clothes.txt"))) {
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
                    String size = attributes[3];
                    String fabricType = attributes[4];

                    //ASSIGN PRODUCT ARRAY SIZE BASED ON HOW MANY PRODUCTS IN FILE
                    if (products == null) {
                        products = new Clothes[productData.length];
                    }

                    //ASSIGN ALL DATA IN TEXT FILE INTO PRODUCTS OBJECT ARRAY
                    products[index] = new Clothes(productID, productName, unitPrice, size, fabricType);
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
        Clothes clothesObj = new Clothes();
        Clothes[] productList = clothesObj.readProductsFromFile();
        Promo promoObj = new Promo();
        //CHECK IF PRODUCT HAS PROMO
        productList = promoObj.checkPromo(productList);

        System.out.printf("%-5s%-15s%-50s%-15s%-8s%-20s\n","No.","Product ID","Product Name","Unit Price","Size","Material");
        int i = 1;
        for (Clothes product : productList)
        {
            System.out.printf("%-5d",i++);
            System.out.println(product.toString());
        }
    }

    public boolean equals(Object o)
    {
        Clothes otherObj = (Clothes) o;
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
