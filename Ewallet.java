public class Ewallet extends Payment {
	private String phoneNumber;	
	private String eWalletType;	
	
    public Ewallet() {
   		super();
    }
    
    public String getPhoneNumber(){
    	return phoneNumber; 
    }
    
    public void setPhoneNumber(String phoneNumber) {
    	this.phoneNumber = phoneNumber;
    }
    
    public String getWalletType(){
    	return eWalletType; 
    }
    
    public void setWalletType(String eWalletType) {
    	this.eWalletType = eWalletType;
    }
    
    //validate phone number
    public boolean validatePhoneNumber(String phoneNumber) {
     	boolean valid=true;
    	if(phoneNumber.length()!=11 && phoneNumber.length()!=12){
    		valid= false;
    	}
    	
    	for(int i=0; i<phoneNumber.length();i++){
    		if(i==3){
    			if(phoneNumber.charAt(i)!='-'){
    				valid= false;
    			}
    		}else{
    			if(!Character.isDigit(phoneNumber.charAt(i))){
    				valid= false;
    			}
    		}
    		
    	}
    	return valid;
    }
    
    @Override
    public String toString() {
        return "Phone Number - " + phoneNumber + '\n' + "E-wallet type - "+ eWalletType +'\n';
    }
}	