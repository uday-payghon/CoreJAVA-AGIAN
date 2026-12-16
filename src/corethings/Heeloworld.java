package corethings;

public class Heeloworld
{
    static void main() {

        int i=0;
        try {
            while(i<10)
            {
                System.out.println("SYSTEM STARTED ");
                i++;
                Thread.sleep(400);
            }
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
    }
}
