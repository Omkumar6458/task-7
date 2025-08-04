
import java.util.*;
public class T7 {
  public static void main(String[] args) {
    Scanner scn = new Scanner(System.in);
  System.out.println("enter p,q,r");
    int n = scn.nextInt();
    int p = scn.nextInt();
    int q = scn.nextInt();


    ArrayList<Integer> X = new ArrayList<>();
    ArrayList<Integer> Y = new ArrayList<>();

    int sum = 0;

    System.out.println("enter for Ai");
    for(int i=0;i<n;i++)
    {

      int x = scn.nextInt();
      X.add(x);
    }


   
    System.out.println("enter for Bi");

    for(int i=0;i<n;i++)
    {
      int y = scn.nextInt();
      Y.add(y);
    }







   int [] max = new int[n];

   for(int i=0;i<n;i++)
   {
    if(X.get(i) >= Y.get(i)) 
    {
      sum = sum+X.get(i);
    }
    else{
      sum = sum+ Y.get(i);
    }
   }

 System.out.println();
   System.out.println("Result " + sum);

  }
}
