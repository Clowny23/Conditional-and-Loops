package com.janani;
import java.util.Scanner;
public class BasicJavaPrograms {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
//        double radius=sc.nextDouble();
//        double area= 3.14*radius*radius;
//        System.out.println("The area of circle: "+String.format("%.2f",area));
//         double length=sc.nextInt();
//         double breadth=sc.nextInt();
//        double peri=2*(length+breadth);
//        System.out.println("The perimeter of rectangle: "+String.format("%.2f",peri));
//         double area=length*breadth;
//        System.out.println("The area of rectangle: "+String.format("%.2f",area));
//        double breadth=sc.nextInt();
//        double height=sc.nextInt();
//        double area=0.5*breadth*height;
//        System.out.println("The area of triangle: "+String.format("%.2f",area));
//        double a=sc.nextDouble();
//        double b=sc.nextDouble();
//        double area=1.0/4.0*b*(Math.sqrt(4*a*a-b*b));
//        System.out.println("The area of isoceles triangle: "+String.format("%.2f",area));
//       double height=sc.nextDouble();
//        double breadth=sc.nextDouble();
//        double peri=2*(height+breadth);
//        System.out.println("The perimeter of Parallelogram: "+String.format("%.2f",peri));
//        double area=breadth*height;
//        System.out.println("The area of Parallelogram: "+String.format("%.2f",area));
//        double diagonal1=sc.nextDouble();
//        double diagonal2=sc.nextDouble();
//        double area=0.5*diagonal1*diagonal2;
//        System.out.println("The area of Rhombus: "+String.format("%.2f",area));
//        double side=sc.nextDouble();
//        double area=1.732/4.0*side*side;
//        System.out.println("The area of Equilateral Triangle: "+String.format("%.2f",area));
//        double radius=sc.nextDouble();
//        double peri=2*3.14*radius;
//        System.out.println("The perimeter of Circle: "+String.format("%.2f",peri));
//        double a=sc.nextDouble();
//        double peri=3*a;
//        System.out.println("The perimeter of Equilateral Triangle: "+String.format("%.2f",peri));
//        double side=sc.nextDouble();
//        double peri=4*side;
//        System.out.println("The perimeter of square: "+String.format("%.2f",peri));
        //System.out.println("The perimeter of rhombus: "+String.format("%.2f",peri));
//        double radius=sc.nextDouble();
//        double height=sc.nextDouble();
//        double vol=1.0/3.0*Math.PI*radius*radius*height;
//        System.out.println("The volume of cone: "+String.format("%.2f",vol));
//        double baseArea=sc.nextDouble();
//        double height=sc.nextDouble();
//        double vol=baseArea*height;
//        System.out.println("The volume of prism: "+String.format("%.2f",vol));
//        double radius=sc.nextDouble();
//        double height=sc.nextDouble();
//        double volume=Math.PI*radius*radius*height;
//        System.out.println("The volume of cylinder: "+String.format("%.2f",volume));
//        double radius=sc.nextDouble();
//        double vol=4.0/3.0*Math.PI*radius*radius*radius;
//        System.out.println("The volume of sphere: "+String.format("%.2f",vol));
//          double basearea=sc.nextDouble();
//          double height=sc.nextDouble();
//          double vol=1.0/3.0*basearea*height;
//        System.out.println("The volume of pyramid: "+String.format("%.2f",vol));
//        double radius=sc.nextDouble();
//        double height=sc.nextDouble();
//        double csa=2*Math.PI*radius*height;
//        System.out.println("The curved surface area of cylinder: "+String.format("%.2f",csa));
//        double side=sc.nextDouble();
//        double tsa=6*side*side;
//        System.out.println("The total surface area of cube: "+String.format("%.2f",tsa));

        //Fibonacci series

//        int a=0;
//        int b=1;
//        int n=sc.nextInt();
//        for(int i=2;i<=n;i++)
//        {
//            System.out.println(a);
//            int c=a+b;
//            a=b;
//            b=c;
//        }
        //System.out.println(a);


        //Subtract the Product and Sum of Digits of an Integer
//        int n=sc.nextInt();
//        int sum=0;
//        int product=1;
//        while(n>0)
//        {
//            int rem=n%10;
//            sum+=rem;
//            product*=rem;
//            n/=10;
//        }
//        System.out.println("The difference is: "+Math.abs(product-sum));


        //Input a number and print all the factors of that number (use loops).
//        int n=sc.nextInt();
//        for(int i=1;i<=n;i++)
//        {
//            if(n%i==0)
//            {
//                System.out.print(i+" ");
//            }
//        }



        //Take integer inputs till the user enters 0 and print the sum of all numbers (HINT: while loop)
//        int sum=0;
//        while(true)
//        {
//            int a=sc.nextInt();
//            sum+=a;
//            if(a==0) break;
//
//        }
//        System.out.println(sum);



        //Take integer inputs till the user enters 0 and print the largest number from all.
//        int max=0;
//        while(true)
//        {
//            int a=sc.nextInt();
//            if(a==0) break;
//            if(a>max)
//            {
//                max=a;
//            }
//
//        }
//        System.out.println(max);


        //Addition Of Two Numbers
        int num1=sc.nextInt();
        int num2=sc.nextInt();
        System.out.println("the sum is:"+(num1+num2));
    }
}
