package day6;

public class Box<T> {
    private T x;
    public Box(T x){
        this.x=x;
    }
    public T get(){
        return x;
    }

    public static void main(String[] args) {
        Box<String> b=new Box<>("Hello");
        Box<Integer> b2=new Box<>(1);
        System.out.println(b.get());
        System.out.println(b2.get());
    }
    
}
