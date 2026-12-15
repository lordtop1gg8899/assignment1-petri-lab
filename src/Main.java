public class Main {
    public static void main(String[] args) {
        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input microbe: " + invalid);
        System.out.println();

        PetriDish dish = new PetriDish("Dish A", 12);
        dish.add(new Microbe("Yerassyl", "E.coli", 75, 1.0));
        dish.add(new Microbe("Luffy", "E.coli", 65, 1.0));
        dish.add(new Microbe("Chopper", "E.coli", 60, 0.5));
        dish.add(new Microbe("Kaido", "Yeast", 40, 5.0));
        dish.add(new Microbe("Sanji", "Yeast", 70, 1.5));
        dish.add(new Microbe("Zoro", "E.coli", 50, 2.0));

        dish.printReport();
        System.out.println();

        for (int t = 1; t <= 8; t++) {
            if (t == 1) {
                dish.feedAll(20);
            }
            int born = dish.tick();
            dish.printReport();
            if (born > 0) {
                System.out.println("Daughters born: " + born);
            }
            int removed = dish.removeDead();
            if (removed > 0) {
                System.out.println("Dead removed: " + removed);
            }
            System.out.println();
        }

        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}