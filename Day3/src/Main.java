//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println(3 + 2);//5

        System.out.println(5 - 1);//4
        System.out.println(5 * 2);//10

        //在代码中，如果有小数参与计算，结果可能不精确的
        //when comes to JavaSE, ill know why
        System.out.println(1.1 + 1.01);

        System.out.println(10.0 / 3); // 3.33333335
        System.out.println(10 / 2);
        System.out.println(5 / 2);//2 round down
        System.out.println(5 % 2);//1 remainder

    }
}

/*
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        BigDecimal a = new BigDecimal("10.0");
        BigDecimal b = new BigDecimal("3.0");
        BigDecimal result = a.divide(b, 20, BigDecimal.ROUND_HALF_UP); // 保留20位小数
        System.out.println(result); // Output a more precise outcome
    }
}
we can import BigDecimal class to have a precise outcome!
 */