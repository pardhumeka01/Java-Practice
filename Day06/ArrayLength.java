package Day06;

public class ArrayLength {
    public static void main(String[] args){
        int[] numbers={12,25,36,48, 59, 67, 78};
        System.out.println("Array Length :"+numbers.length);
        System.out.println("First Element :"+numbers[0]);
        System.out.println("Last Index :"+(numbers.length-1));
        int lastElement=numbers[numbers.length-1];
        System.out.println("Last Element :"+lastElement);
        int secondLastElement=numbers[numbers.length-2];
        System.out.println("Second Last Element :"+secondLastElement);
        numbers[numbers.length-1]=100;
        System.out.println("Updated Last Element :"+numbers[numbers.length-1]);
    }
    
}
