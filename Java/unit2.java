// import java.util.Scanner;

class unit2 {
}

class largerst {
    public static void main(String[] args) {

        int a = 180, b = 50, c = 40;

        if (a >= b && a >= c) {
            System.out.println("A is grater");
        } else if (b >= a && b >= c) {
            System.out.println("b is greater");

        } else {
            System.out.println("c is greater");
        }

    }
}

class primenumber {
    public static void main(String[] args) {
        int n = 8;
        boolean isprime = true;

        if (n <= 1) {
            isprime = false;
        } else {

            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    isprime = false;
                    break;
                }
            }
        }
        if (isprime) {
            System.out.println("this is prime number = " + n);
        } else {
            System.out.println("this is not prime number = " + n);
        }
    }
}

class fibonacci {
    public static void main(String[] args) {
        int a = 0, b = 1;

        for (int i = 1; i <= 10; i++) {
            System.out.print(a + " ");

            int c = a + b;
            a = b;
            b = c;
        }
    }
}

class palindrome {
    public static void main(String[] args) {
        int n = 5;
        int fact = 1;

        for (int i = 1; i <= n; i++) {

            fact = fact * i;
        }
        System.out.println("Factorial = " + fact);
    }
}

class sumof10no {
    public static void main(String[] args) {
        int n = 10;
        int sum = 0;

        for (int i = 0; i <= n; i++) {
            sum = sum + i;
        }
        System.out.println("Sum of first 10 number = " + sum);
    }
}