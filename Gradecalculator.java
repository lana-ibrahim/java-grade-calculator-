import java.util.Scanner;
public class Gradecalculator{
public static void main(String[] args ){
  Scanner read = new Scanner (System.in);

  int Counter=0,sum=0;
   double avg;

  for (int i=1;i<=10;i++){
      System.out.print("Enter your Score :");
  int s =read.nextInt();
    
  if (s>100||s<0){
      System.out.print("invaled grade ");
    i--;
    continue;
  }
   if (s>=95)
      System.out.print("A+");
    else if (s>=90)
      System.out.print("A");
    else if (s>=85)
      System.out.print("B+");
    else if (s>=80)
      System.out.print("B");
    else if (s>=75)
      System.out.print("C+");
    else if (s>=70)
      System.out.print("C");
    else if (s>=65)
      System.out.print("D+");
    else if (s>=60)
      System.out.print("D");
    else 
      System.out.print("F");

    Counter++;
    sum+=s;
  }

  avg=(double)sum/Counter;
      System.out.print("the avreage of ur scores is = "+avg);
  
}
  }
