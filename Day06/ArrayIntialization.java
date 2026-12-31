package Day06;

public class ArrayIntialization {
    public static void main(String[] args){
        int[] numbers;
        numbers=new int[5];
        System.out.println("Before Intialization :");
        System.out.println("First Element :"+numbers[0]);
        System.out.println("last Element :"+numbers[4]);
        numbers[0]=10;
        numbers[1]=20;
        numbers[2]=30;
        numbers[3]=40;
        numbers[4]=50;
        System.out.println("After Intialization");
        System.out.println(numbers[0]);
        System.out.println(numbers[1]);
        System.out.println(numbers[2]);
        System.out.println(numbers[3]);
        System.out.println(numbers[4]);


    }
}
