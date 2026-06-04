package lambda.generic;
public class GenericPrinterDemo {
    public static void main(String[] args) {
        PrintString printstring = new PrintString();
        printstring.StringCap("Test String");
        IntegerPrinter integerprinter = new IntegerPrinter();
        integerprinter.IntegerCap(123);
        PrintSmth<Double> printsmth = new PrintSmth<>(40.5);
        PrintSmth<Integer> printsmthinteger = new PrintSmth<>(405);
        PrintSmth<String> printsmthstrin = new PrintSmth<>("Generic String");
        PrintSmth<Long> printsmthlong = new PrintSmth<>(4050L);
        printsmthlong.print();
        printsmth.print();
        printsmthinteger.print();
        printsmthstrin.print();

        printsmthinteger.setItem(555);
        System.out.println(printsmthinteger.getItem());
    }


}
