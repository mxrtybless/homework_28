package task1;

public class Main {

    public static void main(String[] args) {

        var cats = Cat.makeCats(10);
        Printer.print(cats);

        cats.sort((c1, c2) -> c1.getBreed().compareTo(c2.getBreed()));
        Printer.print(cats);
    }

}
