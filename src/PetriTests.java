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
        Microbe m1 = new Microbe("Alpha", "E.coli", 60, 2.0);
        m1.eat(15);
        check("normal eat increases energy", m1.getEnergy() == 75);

        m1.live();
        check("normal live subtracts metabolism", m1.getEnergy() == 69 && m1.isAlive());

        Microbe parent = new Microbe("Bob", "E.coli", 90, 1.0);
        Microbe child = parent.divide();
        check("normal divide splits energy and increments gen",
                child != null && parent.getEnergy() == 45 && child.getEnergy() == 45
                        && child.getGeneration() == 2 && child.getName().equals("Bob-g2"));

        PetriDish dish = new PetriDish("Lab", 5);
        dish.add(parent);
        dish.add(child);
        check("normal strongest returns first on tie", dish.strongest() == parent && dish.getCount() == 2);

        Microbe zeroEnergy = new Microbe("Zero", "Yeast", 0, 0.5);
        check("boundary energy 0 starts alive", zeroEnergy.getEnergy() == 0 && zeroEnergy.isAlive());

        zeroEnergy.live();
        check("boundary energy 0 dies on live", zeroEnergy.getEnergy() == 0 && !zeroEnergy.isAlive());

        Microbe cap = new Microbe("Cap", "Yeast", 90, 10.0);
        cap.eat(50);
        check("boundary energy caps at 100", cap.getEnergy() == 100);

        Microbe edgeDiv = new Microbe("Edge", "Yeast", 80, 1.0);
        check("boundary energy 80 can divide", edgeDiv.canDivide());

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
                bad.getEnergy() == 100 && !zeroEnergy.eat(10));

        PetriDish cleanDish = new PetriDish("Clean", 5);
        Microbe alive1 = new Microbe("A1", "E.coli", 50, 1.0);
        Microbe deadOne = new Microbe("D1", "E.coli", 1, 1.0);
        deadOne.live();
        Microbe alive2 = new Microbe("A2", "E.coli", 50, 1.0);
        cleanDish.add(alive1);
        cleanDish.add(deadOne);
        cleanDish.add(alive2);
        int removed = cleanDish.removeDead();
        check("removeDead shifts living microbes left",
                removed == 1 && cleanDish.getCount() == 2 && cleanDish.get(1) == alive2 && cleanDish.get(2) == null);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}