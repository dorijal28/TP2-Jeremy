package EX3;

public class Main {
    public static void main(String[] args) {
        int add=0;
        for (int j=0;j<args.length;j++){
            add+=Integer.parseInt(args[j]);
        }
        System.out.println(add);
    }
}
