public class HelloWorld {
    public static void main(String[] args) {
     
        int num1 = 5;
        int num2 = 10;

        if (args.length >= 2) {
            num1 = Integer.parseInt(args[0]);
            num2 = Integer.parseInt(args[1]);
        }

        int sum = num1 + num2;
        System.out.println("The sum of " + num1 + " and " + num2 + " is: " + sum);
    }
}
