public class Main {
    public static void main(String[] args) {
     /*
     when the type of byte, short, and char is being conducted, it will convert to int type data first and conducted later

//      */
//        double a = 12.3;
//        int b = (int) a; //force conversion
//        System.out.println(b);
        byte a = 10;
        byte b = 20;
        byte c = (byte) (a + b);
        System.out.println(c);
        System.out.println("123" + 123);
        System.out.println(100 + 99 + "asdfa"); //199asdfa
//        int t = 10;
//        t++;
//        System.out.println(t); // t = 11
//        ++t;
//        System.out.println(t); // t = 12
//        t--;
//        System.out.println(t); // t = 11
//        --t;
//        System.out.println(t); // t = 10

        int i = 10;
        int j = i++;
        System.out.println(i);
        System.out.println(j);

        int o = 10;
        int p = ++o;
        System.out.println(o);
        System.out.println(p);

        System.out.println();
        System.out.println();

        short s = 1;
        s += 1;
        // which is the same : s = (short) (s + 1)


        int x = 200;
        int z = 300;
        byte y = (byte)x;
        System.out.println(y);//Use byte forced conversion
        System.out.println(x & z);// 0 is false , 1 is true
        System.out.println(x | z);
        System.out.println(x << z);//left move, compensate for 0. If move 1 digit just multiple the original number by 2
        System.out.println(x >> z);//right move,Supplement according to symbols.If you only move one digit, just divide the original number by 2

    }
}