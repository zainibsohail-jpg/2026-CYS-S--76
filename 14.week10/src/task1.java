class A
{
    String name = "zainab";
    void ab()
    {
        System.out.println("name:"+name);
    }
}
class B extends A
{
    String name = "sohail";
    void cd() {
        System.out.println("name:"+name);
    }
}
class C extends B
{
    void ef(){
        System.out.println("pakistan");
    }
}
public class task1
{
    static void main(String[] args)
    {
//        A a = new A();
        B b = new B();
        C c = new C();
//        a.ab();
//        b.ab();
//        System.out.println(((A)b).name);
//        b.cd();
//        b.ab();
        c.ab();

    }

}
