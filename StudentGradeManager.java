// imports 
import java.util.ArrayList;// imports array list 
import java.util.Scanner;// imports scanner class

public class StudentGradeManager
{
    public static void main(String [] args)
    {
        ArrayList<String> studentnames = new ArrayList<String>();// creates arraylist as a string for student names 
        ArrayList<Double> grades = new ArrayList<Double>();// creates arraylist as a double for grades

        Scanner input = new Scanner(System.in);// creates scanner object 

        int numstudents;
        String names;
        double grade;

        // average variables 
        int sum=0;
        double average;


        System.out.print("Enter the number of students in your class:");
        numstudents=input.nextInt();

        for(int i=0; i < numstudents; i++)// student names 
        {
            System.out.print("Enter the name of student "+(i+1)+":");
            names=input.next();
            studentnames.add(names);// adds names variable to studentnames arraylist 
        }
        System.out.println();

        for(int i=0; i < numstudents; i++)// student grades
        {
            System.out.print("Enter the grade for student "+(i+1)+":");
            grade=input.nextDouble();
            grades.add(grade);// adds grade variables to grades arraylist
            sum+=grade;// adds grade to sum 
            
            
        }
        average = sum / numstudents;// calcualtes the average 
        
        System.out.println("The average Grade is "+average+"%");

        // sort students by grade 
        
        for(int i =0; i < grades.size() - 1; i++)// bubble sort 
        {
            for(int j=0; j < grades.size()-i-1; j++)
            {
                if(grades.get(j) > grades.get(j+1))
                {
                    double change = grades.get(j);
                    grades.set(j,grades.get(j+1));
                    grades.set(j+1,change);

                    String temp = studentnames.get(j);
                    studentnames.set(j,studentnames.get(j+1));
                    studentnames.set(j+1,temp);
                }
            }
        }
        // prints the highest and lowest  grade 
        System.out.println("The student with the highest grade is "+studentnames.get(grades.size()-1)+" with "+grades.get(grades.size()-1)+"%");
        System.out.println("The student with the lowest grade is "+studentnames.get(0)+" with "+grades.get(0)+"%");     
        
    }
    
}