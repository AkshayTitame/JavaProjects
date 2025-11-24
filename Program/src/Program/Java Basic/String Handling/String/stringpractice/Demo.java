package stringpractice;

public class Demo
{
    public static void main(String[] args) {
        String str = "Java is Programming Language ";

        String[] s = str.split(" ");

        for(String string : s)
        {
            System.out.println(string);
        }

    }
}
