package Array_String;

class CyberUday
{
    int id;
    String Service;
}
public class ClassObjArray
{
    //in java we can make the object array
    //you can make any array but the size is diffrent only be tehre..!
    int id=0;
    static int var=20;
    static void main() {
        //in this main we are starting out our program
        System.out.println("APP IS RUNNING");
        CyberUday[] cu=new CyberUday[3];
       for (int i=0;i<cu.length;i++)
       {
           cu[i]=new CyberUday();
       }
        cu[0].id=1;
        cu[0].Service="LANG";
        cu[1].id=2;
        cu[1].Service="Networking";
        cu[2].id=3;
        cu[2].Service="MuliFunctional";
        for (int i=0;i<cu.length;i++)
        {
            System.out.println(cu[i].id + " "+ cu[i].Service);
        }
    }
}

