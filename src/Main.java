import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1, 2");
        int [] first = new int [3];
        first [0] = 1;
        first [1] = 2;
        first [2] = 3;
        for (int index = 0; index < first.length; index++){
            if (index == first.length - 1) {
                System.out.println(first[index]);
                break;
            }
            System.out.print(first[index] + ", ");
        }

        float [] second = {1.57f, 7.654f, 9.986f};
        for (int index2 = 0; index2 < second.length; index2++){
            if (index2 == second.length - 1) {
                System.out.println(second[index2]);
                break;
            }
            System.out.print(second[index2] + ", ");
        }

        int [] third = {4, 7, 2, 9, 10};
        for (int index3 = 0; index3 < third.length; index3++){
            if (index3 == third.length - 1) {
                System.out.println(third[index3]);
                break;
            }
            System.out.print(third[index3] + ", ");
        }

        System.out.println("Задача 3");
        for (int index4 = first.length - 1; index4 >= 0; index4--){
            if (index4 == 0) {
                System.out.println(first[index4]);
                break;
            }
            System.out.print(first[index4] + ", ");
        }

        for (int index5 = second.length - 1; index5 >= 0; index5--){
            if (index5 == 0) {
                System.out.println(second[index5]);
                break;
            }
            System.out.print(second[index5] + ", ");
        }

        for (int index6 = third.length - 1; index6 >= 0; index6--){
            if (index6 == 0) {
                System.out.println(third[index6]);
                break;
            }
            System.out.print(third[index6] + ", ");
        }

        System.out.println("Задача 4");
        for (int index7 = 0; index7 < first.length; index7++) {
            if (first [index7] % 2 != 0) {
                first [index7] += 1;
            }
        }
        System.out.println(Arrays.toString(first));
    }
}