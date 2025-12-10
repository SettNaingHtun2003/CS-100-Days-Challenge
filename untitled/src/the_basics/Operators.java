package the_basics;

public class Operators {
    static void main(String[] args) {
        // Arithmetic Operator
        int a = 10;
        int b = 5;
        int sum = a + b;
        int sub = a - b;
        int mul = a * b;
        int div = a / b;
        int mol = a % b;
        System.out.println(sum);
        System.out.println(sub);
        System.out.println(mul);
        System.out.println(div);
        System.out.println(mol);

        boolean result1 = a > b;
        boolean result2 = a < b;
        boolean result3 = a >= b;
        boolean result4 = a <= b;
        boolean result5 = a == b;
        boolean result6 = a != b;

        System.out.println(result1);
        System.out.println(result2);
        System.out.println(result3);
        System.out.println(result4);
        System.out.println(result5);
        System.out.println(result6);

        int age = 20;
        if(age==20 && age>18){
            System.out.println("You can enter this site.");
        }else{
            System.out.println("You can't enter this site.");
        }
    }
}
