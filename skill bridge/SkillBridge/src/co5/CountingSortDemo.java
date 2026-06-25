package co5;

import java.util.Scanner;

public class CountingSortDemo {

    public static void demo()
    {
        Scanner sc=new Scanner(System.in);

        System.out.print("Number of Certificates: ");
        int n=sc.nextInt();

        int arr[]=new int[n];

        int max=0;

        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();

            if(arr[i]>max)
                max=arr[i];
        }

        int count[]=new int[max+1];

        for(int x:arr)
            count[x]++;

        System.out.println("Sorted Certificate IDs:");

        for(int i=0;i<count.length;i++)
        {
            while(count[i]-- >0)
                System.out.print(i+" ");
        }

        System.out.println("\nCertificates Sorted Successfully!");
    }
}