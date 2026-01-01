package com.janani;
import java.util.Scanner;
public class IntermediateJavaPrograms {
    static long fact(int n)
    {
        long f=1;
        for(int i=1;i<=n;i++)
        {
            f*=i;
        }
        return f;

    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        //factorial program
//        int n=sc.nextInt();
//        int fact=1;
//        for(int i=1;i<=n;i++)
//        {
//            fact*=i;
//        }
//        System.out.println(fact);

        //Electricity bill
//        int units=sc.nextInt();
//        double bill=0;
//        if(units<=100) bill=units*1.5;//if 100 units are free,then bill=0
//        else if(units<=200) bill=100*1.5+(units-100)*2.5;//this becomes (units-100)*2.5
//        else if(units<=300) bill=100*1.5+100*2.5+(units-200)*4.0;//this becomes 100*2.5+(units-200)*4.0
//        else {
//            bill=100*1.5+100*2.5+100*4.0+(units-300)*6.0;//this becomes 100*2.5+100*4.0+(units-300)*6.0
//        }
//        System.out.println("The electricity bill is: "+bill);

        //Calculate Average Of N Numbers
//        int N=sc.nextInt();
//        int sum=0;
//        for(int i=1;i<=N;i++)
//        {
//            sum+=i;
//        }
//        double average=sum/N;
//        System.out.println(average);

        //Calculate Discount Of Product
//        double mp=sc.nextDouble();
//        double discountpercent=sc.nextDouble();
//        double disPrice=(discountpercent*mp)/100;
//        double finalprice=mp-disPrice;
//        System.out.println(finalprice);

        //5.Calculate Distance Between Two Points
//        double x1=sc.nextDouble();
//        double x2=sc.nextDouble();
//        double y1=sc.nextDouble();
//        double y2=sc.nextDouble();
//        double dist=Math.sqrt(Math.pow(x2-x1,2)+Math.pow(y2-y1,2));
//        System.out.println(dist);



        //Calculate Commission Percentage
//        double commisionamt=sc.nextDouble();
//        double totalsales=sc.nextDouble();
//        double percentage=(commisionamt/totalsales)*100;
//        System.out.println(percentage+"%");


        //Sqrt In Java
//        double dist=0;
//        int n=sc.nextInt();
//        for(double i=0.0;i*i<=n;i+=0.000001)
//        {
//            dist=i;
//        }
//        System.out.println(dist);

        //Power in Java//in one word=Math.pow(base,exponent)
//        double exponent=sc.nextDouble();
//        double base=sc.nextDouble();
//        double ans=1;
//
//        for(double i=1.0;i<=exponent;i++)
//        {
//            ans=base*ans;
//        }
//        System.out.println(ans);

        //Calculate Depreciation of Value
//        double cost=sc.nextDouble();
//        double salvage=sc.nextDouble();
//        double life=sc.nextDouble();
//        double depreciation=(cost-salvage)/life;
//        System.out.println(depreciation);
//        double value=cost;
//        for(int i=1;i<=life;i++)
//        {
//            value=value-depreciation;
//            System.out.println("Year "+i+" "+" Value "+value);
//        }

        //Calculate Batting Average
        //int totalruns=sc.nextInt();
        //int timesout=sc.nextInt();
        //double battingAverage=totalruns/timesout;
        //System.out.println(battingAverage);

        //Calculate CGPA
//        double sum=0.0;
//        int n=sc.nextInt();
//        for(int i=1;i<=n;i++)
//        {
//            double grade=sc.nextDouble();
//            sum+=grade;
//        }
//        double CGPA=sum/n;
//        System.out.println(CGPA);


        //Compound Interest Java Program
//        double p=sc.nextDouble();
//        double r=sc.nextDouble();
//        double t=sc.nextDouble();
//        double CI=p*Math.pow((1+(r/100)),t)-p;
//        System.out.println(String.format("%.2f",CI));


        //12.Calculate Average Marks
//        int N=sc.nextInt();
//        double sum=0.0;
//        for(int i=1;i<=N;i++)
//        {
//            double marks=sc.nextDouble();
//            sum+=marks;
//
//        }
//        double avg=sum/N;
//        System.out.println(avg);

        //13.Sum Of N Numbers
//        int sum=0;
//        int N=sc.nextInt();
//        for(int i=1;i<=N;i++)
//        {
//            sum+=i;
//        }
//        System.out.println(sum);

        //14.Armstrong Number In Java
//        int n=sc.nextInt();
//        int org=n;
//        int temp=n;
//        int count=0;
//        while(n>0)
//        {
//            n/=10;
//            count++;
//        }
//        int sum=0;
//
//        while(temp>0)
//        {
//            int rem=temp%10;
//            sum+=(int)Math.pow(rem,count);
//            temp/=10;
//        }
//        if(sum==org) System.out.println("Armstrong number");
//        else {
//            System.out.println("Not a Armstrong number");
//        }


        //15.Find nCr & nPr
//        int n=sc.nextInt();
//        int r=sc.nextInt();
//        if(r>n) System.out.println("Invalid");
//        else {
//            long ncr=fact(n)/(fact(r)*fact(n-r));
//            long npr=fact(n)/fact(n-r);
//            System.out.println(ncr);
//            System.out.println(npr);
//
//        }

        //16.Reverse A String In Java
//        String s=sc.nextLine();
//        StringBuffer sb=new StringBuffer(s);
//        sb.reverse();
//        System.out.println(sb.toString());

//        String s=sc.nextLine();
//        for(int i=s.length()-1;i>=0;i--)
//        {
//            System.out.print(s.charAt(i));
//        }


        //17.Find if a number is palindrome or not
//        int n=sc.nextInt();
//        int org=n;
//        int num=0;
//        while(n>0)
//        {
//            int rem=n%10;
//            num=num*10+rem;
//            n/=10;
//
//        }
//        System.out.println(num);
//        if(org==num)
//        {
//            System.out.println("Palindrome");
//        }
//        else System.out.println("Not a palindrome");

        //18.Future Investment Value
//        double p=sc.nextDouble();
//        double r=sc.nextDouble();
//        double t=sc.nextInt();
//        double FIV=p*(Math.pow(1+(r/100),t));
//        System.out.println(FIV);

        //19&20.HCF Of Two Numbers Program
//        int num1=sc.nextInt();
//        int temp=num1;
//        int num2=sc.nextInt();
//        int temp1=num2;
//        while(num2!=0)
//        {
//            int rem=num1%num2;
//            num1=num2;
//            num2=rem;
//
//        }
//        int HCF=num1;
//        System.out.println("HCF: "+HCF);
//        int LCM=(temp*temp1)/HCF;
//        System.out.println("LCM: "+LCM);


        //21.Java Program Vowel Or Consonant
//        char ch=sc.next().charAt(0);
//        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
//        {
//            System.out.println("It is vowel");
//        }
//        else System.out.println("It is consonant");


        //22.Perfect Number In Java
        /*int n=sc.nextInt();
        int sum=0;
        for(int i=1;i<n;i++)
        {
            if(n%i==0)
            {
                sum+=i;
            }
        }
        if(sum==n) System.out.println("Perfect number");
        else {
            System.out.println("Not a perfect number");
        }*/

        //23.Check Leap Year Or Not
        /*int year=sc.nextInt();
        if(year%400==0 || (year%4==0 &&year%100!=0))
        {
            System.out.println("Leap Year");
        }
        else
        {
            System.out.println("Not a Leap Year");
        }*/



        //24.Sum Of A Digits Of Number
        /*int n=sc.nextInt();
        int sum=0;
        while(n>0)
        {
            int rem=n%10;
            sum+=rem;
            n/=10;
        }
        System.out.println("Sum of the digits is: "+sum);*/


        //25.Kunal is allowed to go out with his friends only on the even days of a given month. Write a program to count the number of days he can go out in the month of August.
        /*int month=sc.nextInt();
        int days=0;
        switch(month)
        {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                days=31;
                break;

            case 4: case 6: case 9: case 11:
                days=30;
                break;

            case 2:
                days=28;
                break;

        }
        int evendays=days/2;
        System.out.println(evendays);*/


        //26.Write a program to print the sum of negative numbers, sum of positive even numbers and the sum of positive odd numbers from a list of numbers (N) entered by the user. The list terminates when the user enters a zero.
        int nsum=0;
        int esum=0;
        int osum=0;
        while(true)
        {
            int n=sc.nextInt();
            if(n==0) break;
            else if(n<0) nsum+=n;
            else if(n%2==0)
            {
                 esum+=n;
            }
            else if(n%2!=0)
            {
                 osum+=n;
            }
            else {
                System.out.println("Invalid");
            }
        }
        System.out.println("Negative sum: "+nsum);
        System.out.println("Positive even sum: "+esum);
        System.out.println("positive odd sum: "+osum);










    }
}
