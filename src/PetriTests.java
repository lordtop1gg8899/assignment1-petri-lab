public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        Microbe zoro = new Microbe("Zoro", "E.coli", 60, 2.0);
        zoro.eat(15);
        check("normal eat increases energy", zoro.getEnergy() == 75);

        zoro.live();
        check("normal live subtracts metabolism", zoro.getEnergy() == 69 && zoro.isAlive());

        Microbe luffy = new Microbe("Luffy", "E.coli", 90, 1.0);
        Microbe luffyG2 = luffy.divide();
        check("normal divide splits energy and increments gen",
                luffyG2 != null && luffy.getEnergy() == 45 && luffyG2.getEnergy() == 45
                        && luffyG2.getGeneration() == 2 && luffyG2.getName().equals("Luffy-g2"));

        PetriDish dish = new PetriDish("GrandLine", 5);
        dish.add(luffy);
        dish.add(luffyG2);
        check("normal strongest returns first on tie", dish.strongest() == luffy && dish.getCount() == 2);

        Microbe brook = new Microbe("Brook", "Yeast", 0, 0.5);
        check("boundary energy 0 starts alive", brook.getEnergy() == 0 && brook.isAlive());

        brook.live();
        check("boundary energy 0 dies on live", brook.getEnergy() == 0 && !brook.isAlive());

        Microbe franky = new Microbe("Franky", "Yeast", 90, 10.0);
        franky.eat(50);
        check("boundary energy caps at 100", franky.getEnergy() == 100);

        Microbe nami = new Microbe("Nami", "Yeast", 80, 1.0);
        check("boundary energy 80 can divide", nami.canDivide());

        Microbe bad = new Microbe("   ", null, 500, -3.0);
        check("invalid constructor args use defaults",
                bad.getName().equals("microbe") && bad.getSpecies().equals("unknown")
                        && bad.getEnergy() == 50 && bad.getSize() == 1.0);

        check("invalid setters return false and keep old values",
                !bad.setName("") && !bad.setSize(Double.NaN) && !bad.setSize(10.5)
                        && bad.getName().equals("microbe") && bad.getSize() == 1.0);

        PetriDish badDish = new PetriDish("", 0);
        check("invalid dish args use defaults and reject null",
                badDish.getLabel().equals("dish") && badDish.getCapacity() == 10 && !badDish.add(null));

        bad.eat(Integer.MAX_VALUE);
        check("invalid huge food avoids overflow and dead cannot eat",
                bad.getEnergy() == 100 && !brook.eat(10));

        PetriDish cleanDish = new PetriDish("Alabasta", 5);
        Microbe robin = new Microbe("Robin", "E.coli", 50, 1.0);
        Microbe crocodile = new Microbe("Crocodile", "E.coli", 1, 1.0);
        crocodile.live();
        Microbe shanks = new Microbe("Shanks", "E.coli", 50, 1.0);
        cleanDish.add(robin);
        cleanDish.add(crocodile);
        cleanDish.add(shanks);
        int removed = cleanDish.removeDead();
        check("removeDead shifts living microbes left",
                removed == 1 && cleanDish.getCount() == 2 && cleanDish.get(1) == shanks && cleanDish.get(2) == null);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}