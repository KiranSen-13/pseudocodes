//DECLARE UID=STRING
//DECLARE PASS=STRING
//READ UID,PASS
//IF UID=="TIT" THEN
//  IF PASS="TIT" THEN
//PRINT"WELCOME"
//ELSE
//PRINT"INVALID"
//END IF
//ELSE
//PRINT"INVALID"
//END IF


package college;
import java.util.Scanner;

public class ques6 {
    public static void main(String []args){
Scanner sc =new Scanner(System.in);
String uid=sc.next();
String pass=sc.next();
if(uid.equals("tit")){
if(pass.equals("tit")){
System.out.println("welcome");
}else{
System.out.println("invalid");
}
}
else{
System.out.println("invalid");
}
}

}
