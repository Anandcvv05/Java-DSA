import java.util.*;
public class q9 {
    public static void main (String [] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter the Password");

        String password=sc.nextLine();
        int strength=0;
        if (password.length()>=8) {
            strength ++;
        }
        
        boolean hasUpper= false , hasLower=false, hasDigit=false, hasSpecial=false;

        for (int i=0;i<password.length();i++) {
            char ch=password.charAt(i);

            if (ch>='A' && ch>='z') {
                hasUpper=true;
            } else if ( ch>='a' && ch>='z') {
                hasLower=true;
            }else if (ch>='0' && ch>='9') {
                hasDigit=true;
            }else {
                hasSpecial=true;

            }if (strength==5) {
                System.out.println("Strong Password.");
            }else if (strength==3) {
                System.out.println("Moderate Password.");
            }else{
                System.out.println("Weak Password");
            }
            break;
        }
    }
}