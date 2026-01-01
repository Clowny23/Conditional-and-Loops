package com.janani;
import java.util.Scanner;

public class CaseCheck {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
//        char ch=sc.next().trim().charAt(0);
//        if(ch>='a' &&ch<='z')
//        {
//            System.out.println("Lowercase");
//        }
//        else {
//            System.out.println("Uppercase");
//        }
        //System.out.println(ch);
//        String word="hello";
//        System.out.println(word.charAt(2));
        //find the nth fibanocci number

        int a=0;
        int n=sc.nextInt();
        int b=1;

        for(int i=0;i<n;i++)
        {
            System.out.println(a);
            int c=a+b;
            a=b;
            b=c;
        }
        //System.out.println(c);



    }
}
