package lambda.generic;

public class PrintSmth <T> {
    T item;
    public void PrintCap(T item){
        System.out.println(item);
    }
    public PrintSmth(T item) {
        this.item = item;
    }
    public void print(){
        System.out.println(item);
    }
    public void setItem(T item) {
        this.item = item;
    }
    public T getItem() {
        return item;
    }
}
