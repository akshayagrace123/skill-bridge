package co6;

import java.util.Scanner;

public class Knapsack01Demo {

    public static void demo()
    {
        Scanner sc=new Scanner(System.in);

        System.out.print("Number of Courses: ");
        int n=sc.nextInt();

        int value[]=new int[n];
        int weight[]=new int[n];

        for(int i=0;i<n;i++)
        {
            System.out.print("Course Value: ");
            value[i]=sc.nextInt();

            System.out.print("Course Credits: ");
            weight[i]=sc.nextInt();
        }

        System.out.print("Credit Limit: ");
        int W=sc.nextInt();

        int dp[][]=new int[n+1][W+1];

        for(int i=0;i<=n;i++)
        {
            for(int w=0;w<=W;w++)
            {
                if(i==0 || w==0)
                    dp[i][w]=0;

                else if(weight[i-1]<=w)
                    dp[i][w]=Math.max(
                            value[i-1]+dp[i-1][w-weight[i-1]],
                            dp[i-1][w]);

                else
                    dp[i][w]=dp[i-1][w];
            }
        }

        System.out.println("Maximum Learning Benefit = "+dp[n][W]);
        System.out.println("Course Recommendation Generated!");
    }
}