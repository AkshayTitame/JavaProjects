
class Customer implements Cloneable
{
    private Integer id;
    private String name;

    public Customer(Integer id, String name)
    {
        this.id = id;
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Object clone()throws CloneNotSupportedException
    {
        return super.clone();

    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}

public class CloneDemo
{
    public static void main(String[] args) throws CloneNotSupportedException {

        Customer c1 = new Customer(11,"Akshay");
        System.out.println(c1);


            Customer c2 = (Customer) c1.clone();
            System.out.println(c2);

        System.out.println("After Modification Object c Data");
            c1.setId(21);
            c1.setName("Rushi");

        System.out.println(c1);
        System.out.println(c2);



    }
}
