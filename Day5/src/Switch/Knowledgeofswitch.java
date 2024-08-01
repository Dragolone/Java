package Switch;

public class Knowledgeofswitch {
    //Practise of what noodles that I can eat
    public static void main(String[] args) {
        String noodles = "wuhanreganmian";
        switch(noodles){
            case "Lanzhouramen":
                System.out.println("Lanzhouramen");
                break;
            case "wuhanreganmian":
                System.out.println("wuhanreganmian");
                break;
            case "beijingzhajiangmian":
                System.out.println("beijingzhajiangmian");
                break;
            case "sahnxireganmian":
                System.out.println("sahnxireganmian");
                break;
            default:
                System.out.println("Instant noodles");
                break;


        }
    }
}
