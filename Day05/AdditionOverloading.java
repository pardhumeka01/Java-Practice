package Day05;

public class AdditionOverloading {
    static int add(int a,int b){
        return a+b;
    }
    static int add(int a,int b,int c){
        return a+b+c;
    }
    static double add(double a,double b){
        return a+b;
    }
    public static void main(String[] args){
        System.out.println(add(5, 10));
        System.out.println(add(5, 10, 15));
        System.out.println(add(5.5, 10.5));
    }
}
