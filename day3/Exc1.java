public class Exc1 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        String s = null;

        try {
            System.out.println(arr[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Bad index: " + e.getMessage());
        }

        try {
            System.out.println(s.length());
        } catch (NullPointerException e) {
            System.out.println("s is null");
        } finally {
            System.out.println("done");
        }
        try{
            System.out.println(10 / 0);
        }catch(java.lang.ArithmeticException e){
            System.out.println(e);
        }

        System.out.println("never printed");
    }
}