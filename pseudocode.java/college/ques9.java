//DECLARE A:ARRAY[1:5] OF INTEGER
//FOR i:=0 To 4
//READ A[i]
//END FOR
//FOR i:=0 To 4
//PRINT A[i]
//END FOR


package college;
import java.util.*;
public class ques9 {
    public static void main(String []args){
Scanner sc=new Scanner(System.in);
int arr[]=new int[5];
for(int i=0;i<5;i++){
arr[i]=sc.nextInt();
}
for(int i=0;i<5;i++){
System.out.print(arr[i]+" ");
}
}


}
