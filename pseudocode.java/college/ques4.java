//DECLARE X:INTEGER
//READ X
//IF X>=0 THEN
//PRINT"X IS POSITIVE"

//ELSE
//PRINT"X IS NEGATIVE"
//END IF

package college;

import java.util.Scanner;

public class ques4 {
    
public static void main(String []args){
Scanner sc=new Scanner(System.in);

int x=sc.nextInt();
if(x>=0){
System.out.println("positive");
}
else{
System.out.println("negative");
}
}

}
