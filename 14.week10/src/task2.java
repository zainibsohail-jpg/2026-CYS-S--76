class animal
{
    void ab()
    {
        System.out.println("cat is an animal");
    }
}
class dog extends animal
{
    void cd()
    {
        System.out.println("dog is an animal");
    }
}
class puppy extends dog
{
    void ef()
    {
        System.out.println("puppy is an animal");
    }
}
   
public class task2
{
    static void main(String[] args)
    {
    animal a = new animal();
    dog d = new dog();
    puppy p = new puppy();

    p.ab();
    }
}

