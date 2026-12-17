package Array_String;
class CyberUday2{
    int ServiceId=1;
    String ServiceName="MultiLang";

    @Override
    public String toString() {
        return "CyberUday2{" + "ServiceId=" + ServiceId +
                ", ServiceName='" + ServiceName + '\'' +
                '}';
    }
}

public class StringCallUsingObje
{
    static void main() {
        String a = "Java";
        String b = ""+a;
        String c = new String("Java");
        System.out.println(a == b);
        System.out.println(a == c);
    }
}
