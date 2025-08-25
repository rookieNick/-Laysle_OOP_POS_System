import java.time.LocalDate;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.ArrayList;

public class Promo {
    private String promoID;
    private String description;
    private double discountPercentage;
    private LocalDate startDate;
    private LocalDate endDate;

    public Promo()
    {
        this.promoID = "";
        this.description = "";
        this.discountPercentage = 0.0;
        this.startDate = null;
        this.endDate = null;
    }

    public Promo(String promoID){
        this.promoID = promoID;
    }
    public Promo(String promoID, double discountPercentage, LocalDate startDate, LocalDate endDate) {
            this.promoID = promoID;
            this.description = "";
            this.discountPercentage = discountPercentage;
            this.startDate = startDate;
            this.endDate = endDate;
        }

    public Promo(String promoID, String description, double discountPercentage, LocalDate startDate, LocalDate endDate) {
        this.promoID = promoID;
        this.description = description;
        this.discountPercentage = discountPercentage;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public void setpromoID(String promoID) {
        this.promoID = promoID;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDiscountPercentage(double discountPercentage) {
        this.discountPercentage = discountPercentage;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }


    public String getPromoID() {
        return promoID;
    }

    public String getDescription() {
        return description;
    }

    public double getDiscountPercentage() {
        return discountPercentage;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    @Override
    public String toString() {
        return "Promo{" +
                "promoID='" + promoID + '\'' +
                ", description='" + description + '\'' +
                ", discountPercentage=" + discountPercentage +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                '}';
    }



    public Promo[] readPromoFromFile() {
        Promo[] promos = null;
        try (BufferedReader br = new BufferedReader(new FileReader("promo.txt"))) {
            String line;
            int index = 0;

            //READ UNTIL EOF
            while ((line = br.readLine()) != null) {

                //SPLIT EACH PROMO
                String[] promoData = line.split(";");
                for (String data : promoData) {

                    //SPLIT EACH PROMO ATTRIBUTES
                    String[] attributes = data.split(",");

                    String promoID = attributes[0];
                    String description = attributes[1];
                    double discountPercentage = Double.parseDouble(attributes[2]);
                    LocalDate startDate = LocalDate.parse(attributes[3]);
                    LocalDate endDate = LocalDate.parse(attributes[4]);

                    //ASSIGN PROMO ARRAY SIZE BASED ON HOW MANY PROMOS IN FILE
                    if (promos == null) {
                        promos = new Promo[promoData.length];
                    }

                    //ASSIGN ALL DATA IN TEXT FILE INTO PRODUCTS OBJECT ARRAY
                    promos[index] = new Promo(promoID, description, discountPercentage,startDate,endDate);
                    index++;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return promos;
    }


    

    public void displayPromoDetails(){

        Promo promoObj = new Promo();
        Promo[] promoList = promoObj.readPromoFromFile();

        if (promoList != null)
        {
            System.out.printf("%-5s%-15s%-50s%-15s%-15s%-15s\n","No.","Promo ID","Description","Discount (%)","Start Date","End Date");
            int i = 1;
            for (Promo promo : promoList)
            {
                System.out.printf("%-5d%-15s%-50s%-15s%-15s%-15s\n",i++,promo.getPromoID(),promo.getDescription(),promo.getDiscountPercentage(),promo.getStartDate().toString(),promo.getEndDate().toString());
                promo.toString();
            }
        }
        else
        {
            System.out.println("No promo in list\n");
        }

        
    }



    //CHECK IF PROMO IS ACTIVE (ACCESSORIES)
    public Accessories[] checkPromo(Accessories[] productsList) {
        LocalDate currentDate = LocalDate.now();

        //READ PROMO FILE AND STORE ALL PROMO IN A PROMO ARRAY
        Promo promoObj = new Promo();
        Promo[] promoList = promoObj.readPromoFromFile();

        Promo activePromo = null;
        if (promoList != null) //IF PROMO TEXT FILE HAS AT LEAST 1 PROMO
        {
            for (Promo promo : promoList)
            {
                //CHECK IF ORDER DATE IS WITHIN PROMO DATE, THE PROMO BECOME ACTIVE PROMO
                if (currentDate.isAfter(promo.getStartDate()) && currentDate.isBefore(promo.getEndDate())) 
                {
                    activePromo = promo;
                    break;
                }
            }

            //CHANGE ALL THE PRODUCT PRICE TO DISCOUNTED PRICE
            if (activePromo != null)
            {
                for (Accessories product : productsList) 
                {
                    product.setUnitPrice(product.getUnitPrice() - (product.getUnitPrice() * activePromo.getDiscountPercentage() / 100));
                }
            }
        }



        return productsList;

    }

    //CHECK IF PROMO IS ACTIVE (FOOTWEAR)
    public Footwear[] checkPromo(Footwear[] productsList) {
        LocalDate currentDate = LocalDate.now();

        //READ PROMO FILE AND STORE ALL PROMO IN A PROMO ARRAY
        Promo promoObj = new Promo();
        Promo[] promoList = promoObj.readPromoFromFile();
        


        Promo activePromo = null;
        if (promoList != null) //IF PROMO TEXT FILE HAS AT LEAST 1 PROMO
        {
            for (Promo promo : promoList)
            {
                //CHECK IF ORDER DATE IS WITHIN PROMO DATE, THE PROMO BECOME ACTIVE PROMO
                if (currentDate.isAfter(promo.getStartDate()) && currentDate.isBefore(promo.getEndDate())) 
                {
                    activePromo = promo;
                    break;
                }
            }

            //CHANGE ALL THE PRODUCT PRICE TO DISCOUNTED PRICE
            if (activePromo != null)
            {
                for (Footwear product : productsList) 
                {
                    product.setUnitPrice(product.getUnitPrice() - (product.getUnitPrice() * activePromo.getDiscountPercentage() / 100));
                }
            }
        }


        return productsList;

    }

    //CHECK IF PROMO IS ACTIVE (CLOTHES)
    public Clothes[] checkPromo(Clothes[] productsList) {
        LocalDate currentDate = LocalDate.now();

        //READ PROMO FILE AND STORE ALL PROMO IN A PROMO ARRAY
        Promo promoObj = new Promo();
        Promo[] promoList = promoObj.readPromoFromFile();
        
        Promo activePromo = null;
        if (promoList != null) //IF PROMO TEXT FILE HAS AT LEAST 1 PROMO
        {
            for (Promo promo : promoList)
            {
                //CHECK IF ORDER DATE IS WITHIN PROMO DATE, THE PROMO BECOME ACTIVE PROMO
                if (currentDate.isAfter(promo.getStartDate()) && currentDate.isBefore(promo.getEndDate())) 
                {
                    activePromo = promo;
                    break;
                }
            }

            //CHANGE ALL THE PRODUCT PRICE TO DISCOUNTED PRICE
            if (activePromo != null)
            {
                for (Clothes product : productsList) 
                {
                    product.setUnitPrice(product.getUnitPrice() - (product.getUnitPrice() * activePromo.getDiscountPercentage() / 100));
                }
            }

        }
        return productsList;

    }

    public Product[] checkCategory(char category){
    
        Product[] productList = null;
        if(category == 'F'){
            Product footwearObj = new Footwear();
            productList = footwearObj.readProductsFromFile();
        }
        else if(category == 'C'){
            Product clothesObj = new Clothes();
            productList = clothesObj.readProductsFromFile();
        }
        else if(category == 'P'){
            Product accessoriesObj = new Accessories();
            productList = accessoriesObj.readProductsFromFile();
            
        }         
        return productList;       
    }

    public Product[] checkPromo(Product[] productsList) {
        LocalDate currentDate = LocalDate.now();

        //READ PROMO FILE AND STORE ALL PROMO IN A PROMO ARRAY
        Promo promoObj = new Promo();
        Promo[] promoList = promoObj.readPromoFromFile();
        
        Promo activePromo = null;
        if (promoList != null) //IF PROMO TEXT FILE HAS AT LEAST 1 PROMO
        {
            for (Promo promo : promoList)
            {
                //CHECK IF ORDER DATE IS WITHIN PROMO DATE, THE PROMO BECOME ACTIVE PROMO
                if (currentDate.isAfter(promo.getStartDate()) && currentDate.isBefore(promo.getEndDate())) 
                {
                    activePromo = promo;
                    break;
                }
            }

            //CHANGE ALL THE PRODUCT PRICE TO DISCOUNTED PRICE
            if (activePromo != null)
            {
                for (Product product : productsList) 
                {
                    product.setUnitPrice(product.getUnitPrice() - (product.getUnitPrice() * activePromo.getDiscountPercentage() / 100));
                }
            }

        }
        return productsList;
    }

    public void updatePromoToProduct(String promoID) {//dlt promoid if expired; add promoid if new promo id is added
        LocalDate currentDate = LocalDate.now();
        Accessories a = new Accessories();
        Accessories[] accessories = a.readProductsFromFile();
        Footwear f = new Footwear();
        Footwear[] footwear = f.readProductsFromFile();
        Clothes c = new Clothes();
        Clothes[] clothes = c.readProductsFromFile();

        //READ PROMO FILE AND STORE ALL PROMO IN A PROMO ARRAY
        Promo promoObj = new Promo();
        Promo[] promoList = promoObj.readPromoFromFile();
        
        if(promoID.equals(promoID == "")){
            for(Accessories accessories2: accessories){
                accessories2.getPromo().setpromoID(promoID);
            }
            for(Footwear footwear2: footwear){
                footwear2.getPromo().setpromoID(promoID);
            }
            for(Clothes clothes2: clothes){
                clothes2.getPromo().setpromoID(promoID);
            }
        }
        else{
            Promo promo = new Promo(promoID);
            for(Accessories accessories2: accessories){
                accessories2.setPromo(promo);
            }
            for(Footwear footwear2: footwear){
                footwear2.setPromo(promo);
            }
            for(Clothes clothes2: clothes){
                clothes2.setPromo(promo);
            }
        }
        //write to text file
        //WRITE INTO FILE
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("accessories.txt"))) {
            for (Product product : accessories) {
                bw.write(product.getProductID() + "," + product.getProductName() + "," + product.getUnitPrice() + "," + promoID + ";");
            }
        } catch (IOException e) {
                e.printStackTrace();
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("footwear.txt"))) {
            for (Footwear product : footwear) {
                bw.write(product.getProductID() + "," + product.getProductName() + "," + product.getUnitPrice() + "," + product.getSize() + "," + product.getMaterial() + "," + promoID + ";");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("clothes.txt"))) {
            for (Clothes product : clothes) {
                bw.write(product.getProductID() + "," + product.getProductName() + "," + product.getUnitPrice() + "," + product.getSize() + "," + product.getfabricType() + "," + promoID + ";");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    //RENEW CART
    /*public void renewCart(String loginMemberID)
    {
        //READ FROM CART
        Cart cartObj = new Cart();
        ArrayList<ProductLine> cartItems = cartObj.readFromCart();

        //READ FROM PRODUCT
        //COMBINE THREE PRODUCT CATEGORY INTO ONE PRODUCT ARRAY
        Product accessoriesObj = new Accessories();
        Product clothesObj = new Clothes();
        Product footwearObj = new Footwear();

        Product[] productList = accessoriesObj.readProductsFromFile();
        Product[] clothesList = clothesObj.readProductsFromFile();
        Product[] footwearList = footwearObj.readProductsFromFile();
        int combinedLength = productList.length + clothesList.length + footwearList.length;

        Product[] products = new Product[combinedLength];
        System.arraycopy(productList, 0, products, 0, productList.length);
        System.arraycopy(clothesList, 0, products, productList.length, clothesList.length);
        System.arraycopy(footwearList, 0, products, productList.length + clothesList.length, footwearList.length);


        //CHECK IF THERE IS AN ACTIVE PROMO
        LocalDate currentDate = LocalDate.now();

        //READ PROMO FILE AND STORE ALL PROMO IN A PROMO ARRAY
        Promo promoObj = new Promo();
        Promo[] promoList = promoObj.readPromoFromFile();

        Promo activePromo = null;
        if (promoList != null) //IF PROMO TEXT FILE HAS AT LEAST 1 PROMO
        {
            for (Promo promo : promoList)
            {
                //CHECK IF ORDER DATE IS WITHIN PROMO DATE, THE PROMO BECOME ACTIVE PROMO
                if (currentDate.isAfter(promo.getStartDate()) && currentDate.isBefore(promo.getEndDate())) 
                {
                    activePromo = promo;
                    break;
                }
            }
        }

        //IF THERE IS AN ACTIVE PROMO
        if (activePromo != null)
        {
            //CHECK IF THE PRICE ALREADY DISCOUNTED (PREVENT THE PRICE KEEP DISCOUNTING)
            boolean notyetDiscounted = false;
            for (ProductLine orderline : cartItems)
            {
                for (Product product : products)
                {   //CHECK IF SAME PRODUCT ID SAME UNIT PRICE (MEANS THE PRICE IN CART NOT YET RENEW/ NOT YET DISCOUNTED)
                    if (orderline.getProduct().getProductID().equals(product.getProductID()) &&
                        orderline.getProduct().getUnitPrice() == product.getUnitPrice())
                    {
                        notyetDiscounted = true;
                        break;
                    }
                }

                if (notyetDiscounted == true)
                {
                    //CHANGE THE PRODUCT UNIT PRICE AND SUBTOTAL TO DISCOUNTED PRICE
                    orderline.getProduct().setUnitPrice((orderline.getProduct().getUnitPrice()) - (orderline.getProduct().getUnitPrice() * activePromo.getDiscountPercentage() / 100));;
                    orderline.setSubtotal( orderline.getQty() * (orderline.getProduct().getUnitPrice()));
                }
            }


 
                
                



        }
        else //NO ACTIVE PROMO
        {
            for (ProductLine orderline : cartItems) //LOOP FOR ALL ORDERLINE IN CART
            {
                for (Product product : products) //LOOP FOR ALL PRODUCT IN THE PRODUCT ARRAY
                {
                    if (orderline.getProduct().getProductID().equals(product.getProductID()))
                    {
                        orderline.getProduct().setUnitPrice(product.getUnitPrice()); //SET BACK TO ORIGINAL UNIT PRICE
                        orderline.setSubtotal( orderline.getQty() * (orderline.getProduct().getUnitPrice()));
                    }
                }
            }
        }

        //REWRITE TO CART WITH NO DISCOUNTED UNIT PRICE
        cartObj.writeToCart(cartItems, false); //overwrite the cart.txt



    }*/

}