//DECLARE n:INTEGER
//DECLARE sum:INTEGER
//SET sum:=0
//READ n
//for i=1 to n step 1
// sum=sum+1/(i*i)
//END FOR
//PRINT sum


package college;

//import java.util.Scanner;

public class ques8 {
    public static void main(String []args){
//Scanner sc=new Scanner(System.in);
int x=10;
double sum=0;
for(int i=1;i<=x;i++){
sum=sum+ 1.0/(i*i);
}
System.out.println(sum);
}

}
