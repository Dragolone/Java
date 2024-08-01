//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println(true & true);//true
        System.out.println(true & false);//false
        System.out.println(false & true);//false
        System.out.println(false & false);//false
        System.out.println();

        System.out.println(true | true);//true
        System.out.println(true | false);//true
        System.out.println(false | true);//true
        System.out.println(false | false);//false
        System.out.println();

        //same is false, different is true
        System.out.println(true ^ true);//false
        System.out.println(false ^ false);//false
        System.out.println(false ^ true);//true
        System.out.println(true ^ false);//true

        System.out.println();

        //   !
        System.out.println(!false);//true
        System.out.println(!true);//false

        //短路运算符 && and || 先检查左边后检查右边，左边一旦能确定结果就直接结束进程并输出相应结果
        int a = 10;
        int b = 20;
        boolean c = ++a < 5 && ++b < 5;
        System.out.println(c);//false
        System.out.println(a);//11
        System.out.println(b);//20


    }
}