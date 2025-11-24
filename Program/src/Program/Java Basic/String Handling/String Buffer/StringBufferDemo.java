import java.util.StringTokenizer;

public class StringBufferDemo
{
    public static void main(String[] args)
    {
        String s = "Akshay";     //  InMutable Original Object is not Change
        s.concat(" Titame");
        System.out.println(s);              // Akshay

        String s5 = "Akshay";

        System.out.println(s==s5);

        boolean s4 =  s.equals("akshay");
        System.out.println(s4);

       String s2 =  s.concat(" Titame");
        System.out.println(s2);              // Akshay Titame

        String s3 = new String("Akshay");
        s3.concat("Titame");
        System.out.println(s3);

        StringBuffer sb = new StringBuffer("Akshay");  // Mutable Original object is Change
        sb.append(" Titame");
        System.out.println(sb);                     // Akshay Titame

        sb.insert(2,"Rushi");
        System.out.println(sb);
        sb.reverse();


        // String Tokenizer in java

        String s7 = "Mumbai is Financial Hub of India ";

        StringTokenizer st = new StringTokenizer(s7,"R");
        System.out.println();

        System.out.println(st.countTokens());

        StringTokenizer st2 = new StringTokenizer("I, Love, India");
//        System.out.println(st2);

        while(st2.hasMoreTokens())
        {
            System.out.println(st2.nextToken());
        }











    }
}
