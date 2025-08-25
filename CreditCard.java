import java.text.SimpleDateFormat;
import java.util.Date;
import java.text.ParseException;

public class CreditCard extends Payment {
	//data members
	private String bankName;
	private String ccNumber;
	private String expDate;	
	private String ccvc;
	
	//default constructor
    public CreditCard() {
   		super();
    }
    
    public CreditCard(String bankName, String ccNumber, String expDate, String ccvc) {
   		this.bankName = bankName;
   		this.ccNumber = ccNumber;
   		this.expDate = expDate;
   		this.ccvc = ccvc;
   				
    }
    
    //getter
    public String getBankName(){
    	return bankName; 
    }
    
    public String getCCNumber(){
    	return ccNumber; 
    }
    
    public String getCCVC(){
    	return ccvc; 
    }
    
    public String getExpDate(){
    	return expDate; 
    }
    
    //setter
    public void setBankName(String bankName){
    	this.bankName = bankName;
    }
    
    public void setCcNumber(String ccNumber){
    	this.ccNumber = ccNumber;
    }
    
    public void setExpDate(String expDate){
		this.expDate=expDate; 
  	}
    
    public void setCCVC(String ccvc){
    	this.ccvc=ccvc;
    }
    
    //validate credit card number
     public boolean validateCreditCardNumber(String creditCardNumber) {
     	boolean valid=true;
    	if(creditCardNumber.length()!=16){
    		valid= false;
    	}
    	
    	for(int i=0; i<creditCardNumber.length();i++){
    		if(!Character.isDigit(creditCardNumber.charAt(i))){
    			valid= false;
    		}
    	}
    	return valid;
    }
    
    //validate expired Date
    public boolean validateExpDate(String dateInput) {
    	boolean valid=true;
    	SimpleDateFormat formatter = new SimpleDateFormat("MM/yy");
    	String current = formatter.format(new Date()); 
    	  		
    	if(dateInput.length()!=5)
    	{
    		valid= false;
    	}
    	
    	formatter.setLenient(false);
	    try
	    {
	        Date javaDate = formatter.parse(dateInput); 
	        Date currentDate = formatter.parse(current); 
	        	
	        if(javaDate.compareTo(currentDate)<0) {
    			valid=false;
    		}		

	    }
	    catch (ParseException e)
	    {
	       valid=false;
	    }
	    
    	return valid;
    }
    
    
    //validate ccvc
     public boolean validateCCVC(String ccvc) {
     	boolean valid=true;
    	if(ccvc.length()!=3){
    		valid= false;
    	}
    	
    	for(int i=0; i<ccvc.length();i++){
    		if(!Character.isDigit(ccvc.charAt(i))){
    			valid= false;
    		}
    	}
    	return valid;
    }
    
    @Override
    public String toString() {
        return "Bank Name          - " + bankName + 
                "\nCredit Card Number - " + ccNumber +
                "\nExpired Date       - " + expDate +
                "\nCCVC               - " + ccvc + "\n";
    }
    
}	