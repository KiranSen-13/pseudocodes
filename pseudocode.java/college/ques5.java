//DECLARE CH:INTEGER
//DECLARE PY:INTEGER
//DECLARE MA:INTEGER
//DECLARE SC:INTEGER
//DECLARE SST:INTEGER
//READ CH,PY,MA,SC,SST
//DECLARE PER:REAL
//PER:=(CH+PY+MA+SC+SST)*100/5
//IF PER>=90 THEN
//PRINT "A+"
//IF PER>=80 THEN
//PRINT "A"
//IF PER>=70 THEN
//PRINT "B+"
//IF PER>=60 THEN
//PRINT "B"
//IF PER>=50 THEN
//PRINT "C+"
//IF PER>=40 THEN
//PRINT "C"
//ELSE
//PRINT "F"
//END IF



package college;

import java.util.Scanner;

public class ques5 {
    public static void main(String []args){
Scanner sc=new Scanner(System.in);
int ch=sc.nextInt();
int py=sc.nextInt();
int ma=sc.nextInt();
int s=sc.nextInt();
int sst=sc.nextInt();
int per=(ch+py+ma+s+sst)/5;
if  (per>=90){
System.out.println("a+");
}
else if  (per>=80){
System.out.println("a");
}
else if  (per>=70){
System.out.println("b+");
}
else if  (per>=60){
System.out.println("b");
}
else if  (per>=50){
System.out.println("c+");
}
else if  (per>=40){
System.out.println("c");
}
else{
System.out.println("f");
}
}

    }


