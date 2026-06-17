

public class Main {
    public static void main(String[] args) {

        System.out.println("Домашняя работа 8");

        System.out.println("Задача 1");

        int[] first = new int[]{1, 2, 3};

        float[] second = {1.57f, 7.654f, 9.986f};

        int[] third = new int[5];
        third[0] = 7;
        third[1] = 15;
        third[2] = 30;

        System.out.println("Задача 2");

        for (int i = 0; i < first.length; i++) {

            if (i == first.length - 1) {
                System.out.println(first[i]);
                break;
            }
            System.out.print(first[i] + ", ");
        }




        for (int i = 0; i < second.length; i++) {
            if (i == second.length - 1) {
                System.out.println(second[i]);
                break;
            }
            System.out.print(second[i] + ", ");
        }

        for (int i = 0; i < third.length; i++) {
            if (i == third.length - 1) {
                System.out.println(third[i]);
                break;
            }
            System.out.print(third[i] + ", ");
        }

        System.out.println("Задача 3");

        for (int i = first.length - 1; i >= 0; i--) {
            if (i == 0) {
                System.out.println(first[i]);
                break;
            }
            System.out.print(first[i] + ", ");
        }

        for (int i = second.length - 1; i >= 0; i--) {
            if (i == 0) {
                System.out.println(second[i]);
                break;
            }
            System.out.print(second[i] + ", ");
        }

        for (int i = third.length - 1; i >= 0; i--) {
            if (i == 0) {
                System.out.println(third[i]);
                break;
            }
            System.out.print(third[i] + ", ");
        }

        System.out.println("Задача 4");


        for (int i = 0; i < first.length; i++) {

            if (first[i] % 2 != 0) {
                first[i] ++;
            }

            if (i == first.length - 1) {
                System.out.println(first[i]);
                break;
            }

            System.out.print(first[i] + ", ");
        }







    }
}