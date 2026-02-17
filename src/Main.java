import java.util.Scanner;
void main() {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Please enter your birth month in the form of an integer (1-12)");
    double month = scanner.nextInt();
    if (month > 0 && month < 13){
        System.out.println("Your birth month is: " + month);
    }
    else{
        System.out.println("You entered an incorrect month value: " + month);
    }
}
