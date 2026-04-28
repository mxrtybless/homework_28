package task1;

public class Main {

    public static void main(String[] args) {

        var cats = Cat.makeCats(10);
        Printer.print(cats);

        cats.sort((c1, c2) -> c1.getBreed().compareTo(c2.getBreed()));
        Printer.print(cats);

        cats.sort((c1, c2) -> {
            int nameCompare = c1.getName().compareTo(c2.getName());
            if (nameCompare != 0) return nameCompare;
            return Integer.compare(c1.getAge(), c2.getAge());
        });
        Printer.print(cats);

        cats.removeIf(cat -> cat.getColor() == Cat.Color.GRAY);
        Printer.print(cats);


    }

}
