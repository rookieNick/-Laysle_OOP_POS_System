import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Member {
	
	//data members
	private String memID;
	private String memName;
    private String memPassword;
	private String telNo;
	private String gmail;
	private int memPoint;

	//constructors
    public Member() {
		this("", "", "", "", "", 0);
    }

    public Member(String newMemID){
        memID = newMemID;
    }
    
    public Member(String newMemID, String newMemName, String newMemPassword, String newTelNo, String newGmail, int newMemPoint) {
    	memID = newMemID;
    	memName = newMemName;
        memPassword = newMemPassword;
    	telNo = newTelNo;
    	gmail = newGmail;
    	memPoint = newMemPoint;
    }
    
    //setter & getter
    public String getMemID(){
    	return memID;
    }
    public String getMemName(){
    	return memName;
    }
    public String getMemPassword(){
        return memPassword;
    }
    public String getTelNo(){
    	return telNo;
    }
    public String getGmail(){
    	return gmail;
    }
    public int getMemPoint(){
    	return memPoint;
    }
    
    public void setMemID(String newMemID){
    	this.memID = newMemID;
    }
    public void setMemName(String newMemName){
    	this.memName = newMemName;
    }
    public void setMemPassword(String newMemPassword){
        this.memPassword = newMemPassword;
    }
	public void setTelNo(String newTelNo){
		this.telNo = newTelNo;
	}
    public void setGmail(String newGmail){
    	this.gmail = newGmail;
    }
    public void setMemPoint(int newMemPoint){
    	this.memPoint = newMemPoint;
    }

    //START OF VALIDATION
    // Check if a phone number exists in the current members
    public boolean isPhoneNumberExists(Member[] members, String phoneNumber) {
        try {
            for (Member member : members) {
                if (member != null && member.getTelNo().equals(phoneNumber)) {
                    return true; // Phone number already exists
                }
            }
        } 
        catch (NullPointerException e){
            return false;
        }
        
        return false; // Phone number does not exist
    }

    public boolean equals(Object obj){
		if(obj instanceof Member){
			Member otherObj = (Member) obj;
			return this.getMemID().equals(otherObj.getMemID());
		}
		return false;
	}

    // Validate phone number using a regular expression
    public boolean isValidPhone(String tel) {
        String phoneRegex = "^(01[0-9]-[0-9]{7,8})$";
        Pattern pattern = Pattern.compile(phoneRegex);
        Matcher matcher = pattern.matcher(tel);
        return matcher.matches();
    }

    // Check if a Email exists in the current members
    public boolean isEmailExists(Member[] members, String mail) {
        try{
            for (Member member : members) {
                if (member != null && member.getGmail().equals(mail)) {
                    return true; // Email already exists
                }
            }
        }
        catch(NullPointerException e){ // if text file is empty
            return false;
        }
        return false; // Email does not exist
    }

    // Check if a username exists in the current members
    public boolean isNameExists(Member[] members, String name) {
        try{
            for (Member member : members) {
                String existingUsername = member.getMemName().replaceAll("\\s+", "");
                if (existingUsername.equals(name)) {
                    return true;
                }
            }
        }
        catch(NullPointerException e){ // if text file is empty
            return false;
        }
        return false; // Name does not exist
    }

    //END OF VALIDATION

    //methods
    public Member[] readMembersFromFile() 
    {
        Member[] members = null;
        try (BufferedReader br = new BufferedReader(new FileReader("member.txt"))) {
            String line;
            int index = 0;

            //READ UNTIL EOF
            while ((line = br.readLine()) != null) {

                //SPLIT EACH PRODUCT
                String[] memberData = line.split(";");
                for (String data : memberData) {

                    //SPLIT EACH PRODUCT ATTRIBUTES
                    String[] attributes = data.split(",");

                    String memID = attributes[0];
                    String memName = attributes[1];
                    String memPassword = attributes[2];
                    String tel = attributes[3];
					String gmail = attributes[4];
					int point = Integer.parseInt(attributes[5]);

                    //ASSIGN PRODUCT ARRAY SIZE BASED ON HOW MANY PRODUCTS IN FILE
                    if (members == null) {
                        members = new Member[memberData.length];
                    }

                    //ASSIGN ALL DATA IN TEXT FILE INTO PRODUCTS OBJECT ARRAY
                    members[index] = new Member(memID, memName, memPassword, tel, gmail, point);
                    index++;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return members;
    }
	
    public String toString(){
        return 
        "\nMember ID: " + memID + 
        "\nUsername: " + memName + 
        "\nPassword: " + memPassword + 
        "\nEmail: " + gmail + 
        "\nH/P No.: " + telNo + 
        "\nMember Point: " + memPoint;
    }

    public void updateMemberPoint(Member member){
        Member memberObj = new Member();
        Member[] existingMembers = memberObj.readMembersFromFile();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("member.txt"))) {
            for(Member currentMember: existingMembers){
                if(member.getMemID().equals(currentMember.getMemID())){
                    int point = member.getMemPoint();
                    currentMember.setMemPoint(point);
                }
                bw.write(currentMember.getMemID() + "," + currentMember.getMemName() + "," + currentMember.getMemPassword() + "," + currentMember.getTelNo() + "," + currentMember.getGmail() + "," + currentMember.getMemPoint() + ";");
            } 
        } catch (IOException e) {
                e.printStackTrace();  
        } 
    }

}