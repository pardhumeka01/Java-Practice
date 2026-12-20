package Day05;

public class GetAge {
    int getAge(){
        int age=20;
        return age;
    }
    public static void main(String[] args){
        GetAge obj=new GetAge();
        int Age=obj.getAge();
        System.out.println("Age is: "+Age);

    }
    
}
