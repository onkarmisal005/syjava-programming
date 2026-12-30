import java.util.Scanner;

class marks{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your marks: ");
        int marks = sc.nextInt();

        if (marks >= 75 && marks <= 100) {
            System.out.println("Category: Distinction");
        }
        else if (marks >= 40 && marks < 75) {
            System.out.println("Category: Pass");
        }
        else if (marks >= 0 && marks < 40) {
            System.out.println("Category: Fail");
        }
        else {
            System.out.println("Invalid Marks!");
        }

        sc.close();
    }
}

