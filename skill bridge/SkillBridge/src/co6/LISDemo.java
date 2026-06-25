package co6;

import java.util.Scanner;

public class LISDemo {

    public static void demo()
    {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter Skill Records Count: ");
        int n=sc.nextInt();

        int arr[]=new int[n];

        for(int i=0;i<n;i++)
            arr[i]=sc.nextInt();

        int lis[]=new int[n];

        for(int i=0;i<n;i++)
            lis[i]=1;

        for(int i=1;i<n;i++)
        {
            for(int j=0;j<i;j++)
            {
                if(arr[i]>arr[j] &&
                        lis[i]<lis[j]+1)
                {
                    lis[i]=lis[j]+1;
                }
            }
        }

        int max=0;

        for(int x:lis)
            if(x>max)
                max=x;

        System.out.println("Skill Growth Trend Length = "+max);
        System.out.println("Trend Analysis Completed!");
    }
}