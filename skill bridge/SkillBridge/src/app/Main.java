package app;

import java.util.Scanner;

import model.Course;
import model.Student;

import co1.BSTCourse;
import co1.AVLStudent;

import co2.FenwickTree;

import co3.LearningGraph;

import co4.DijkstraDemo;

import co5.MergeSortDemo;
import co5.QuickSortDemo;
import co5.HeapSortDemo;
import co5.CountingSortDemo;

import co6.ActivitySelectionDemo;
import co6.Knapsack01Demo;
import co6.LISDemo;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BSTCourse bst = new BSTCourse();
        AVLStudent avl = new AVLStudent();

        while(true)
        {
            System.out.println("\n=================================");
            System.out.println("      SKILLBRIDGE PLATFORM");
            System.out.println("=================================");

            System.out.println("CO1 - TREES");
            System.out.println("1. Add Course (BST)");
            System.out.println("2. Add Student (AVL)");
            System.out.println("3. Display Courses");
            System.out.println("4. Display Students");

            System.out.println("\nCO2 - RANGE QUERY");
            System.out.println("5. Fenwick Tree Analytics");

            System.out.println("\nCO3 - GRAPH");
            System.out.println("6. Learning Path BFS");

            System.out.println("\nCO4 - SHORTEST PATH");
            System.out.println("7. Dijkstra Algorithm");

            System.out.println("\nCO5 - SORTING");
            System.out.println("8. Merge Sort Ranking");
            System.out.println("9. Quick Sort Ranking");
            System.out.println("10. Heap Sort Ranking");
            System.out.println("11. Counting Sort Certificates");

            System.out.println("\nCO6 - GREEDY & DP");
            System.out.println("12. Activity Selection");
            System.out.println("13. Course Recommendation (0/1 Knapsack)");
            System.out.println("14. Skill Growth Analysis (LIS)");

            System.out.println("\n0. Exit");

            System.out.print("\nEnter Choice : ");

            int choice = sc.nextInt();

            switch(choice)
            {

                case 1:

                    System.out.print("Enter Course ID : ");
                    int cid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Course Name : ");
                    String cname = sc.nextLine();

                    System.out.print("Enter Credits : ");
                    int credits = sc.nextInt();

                    bst.insert(new Course(cid,cname,credits));

                    System.out.println("\nCourse Added Successfully!");
                    break;

                case 2:

                    System.out.print("Enter Student ID : ");
                    int sid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name : ");
                    String sname = sc.nextLine();

                    System.out.print("Enter Score : ");
                    int score = sc.nextInt();

                    avl.insert(new Student(sid,sname,score));

                    System.out.println("\nStudent Added Successfully!");
                    break;

                case 3:

                    System.out.println("\n===== COURSE CATALOG =====");

                    bst.displayCourses();

                    System.out.println("\nCourses Displayed Successfully!");
                    break;

                case 4:

                    System.out.println("\n===== STUDENT DATABASE =====");

                    avl.display();

                    System.out.println("\nStudents Displayed Successfully!");
                    break;

                case 5:

                    System.out.println("\n===== FENWICK TREE ANALYTICS =====");

                    FenwickTree ft = new FenwickTree(5);

                    ft.update(1,10);
                    ft.update(2,20);
                    ft.update(3,30);
                    ft.update(4,40);
                    ft.update(5,50);

                    System.out.println("Total Assessment Score = "
                            + ft.rangeSum(1,5));

                    System.out.println("Analytics Generated Successfully!");
                    break;

                case 6:

                    System.out.println("\n===== BFS LEARNING PATH =====");

                    LearningGraph g =
                            new LearningGraph(5);

                    g.addEdge(0,1);
                    g.addEdge(0,2);
                    g.addEdge(1,3);
                    g.addEdge(2,4);

                    System.out.print("Learning Path : ");

                    g.bfs(0);

                    System.out.println("\nLearning Path Generated!");
                    break;

                case 7:

                    System.out.println("\n===== DIJKSTRA =====");

                    int graph[][] =
                    {
                            {0,4,2,0},
                            {4,0,1,5},
                            {2,1,0,8},
                            {0,5,8,0}
                    };

                    DijkstraDemo.shortestPath(graph,0);

                    System.out.println("Shortest Path Computed!");
                    break;

                case 8:

                    System.out.println("\n===== MERGE SORT =====");

                    MergeSortDemo.demo();

                    break;

                case 9:

                    System.out.println("\n===== QUICK SORT =====");

                    QuickSortDemo.demo();

                    break;

                case 10:

                    System.out.println("\n===== HEAP SORT =====");

                    HeapSortDemo.demo();

                    break;

                case 11:

                    System.out.println("\n===== COUNTING SORT =====");

                    CountingSortDemo.demo();

                    break;

                case 12:

                    System.out.println("\n===== ACTIVITY SELECTION =====");

                    ActivitySelectionDemo.demo();

                    break;

                case 13:

                    System.out.println("\n===== COURSE RECOMMENDATION =====");

                    Knapsack01Demo.demo();

                    break;

                case 14:

                    System.out.println("\n===== SKILL GROWTH ANALYSIS =====");

                    LISDemo.demo();

                    break;

                case 0:

                    System.out.println("\nThank You For Using SkillBridge!");
                    System.exit(0);

                default:

                    System.out.println("\nInvalid Choice!");
            }
        }
    }
}