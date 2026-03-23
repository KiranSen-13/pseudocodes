//Integer p,q,r
//Set p=9,q=7,r=9
//p=(1+5)&p
//p=p+p
//p=(3+9)^q
//r=3+p
//print p+q+r

package college;

public class ques1 {
     public static void main(String[] args) {
        int p=9;
        int q=7;
        int r=9;
        p=(1+5)&p;
        p=p+p;
        p=(3+9)^q;
        r=3+p;
        System.out.println(p+q+r);
     }
}
