public class variables {
    int age=5444;
    String name="kashireddy";
    void method1(){
        System.out.println("this is the method1");
    }
    public static void main(String[] args) {
        variables v1=new variables();
        System.out.println(v1.age);
        System.out.println(v1.name);
        v1.method1();
    }
}
