package Switch;

public class newpropertiesofswitch {
    public static void main(String[] args) {
        int a = 1;
        switch (a) {
            case 1 -> {
                System.out.println("1");
            } //If there is only one line of code, the curly braces can be omitted
            case 2 ->
                System.out.println("2");
            default ->
                System.out.println("3");
        }
    }
}
