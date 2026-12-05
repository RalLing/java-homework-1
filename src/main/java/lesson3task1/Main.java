package lesson3task1;

public class Main {
    public static void main(String[] args) {
        Dog dogBobik = new Dog("Бобик");
        Dog dogRex = new Dog("Рекс");
        Cat catBarsik = new Cat("Барсик", 15);
        Cat catMurzik = new Cat("Мурзик", 10);
        Cat catPushok = new Cat("Пушок", 20);

        dogBobik.run(150);
        dogBobik.swim(5);
        dogRex.run(600);
        dogRex.swim(15);

        catBarsik.run(120);
        catBarsik.swim(3);
        catMurzik.run(250);

        System.out.println("\nСоздано животных: " + Animal.getCount());
        System.out.println("Создано собак: " + Dog.getCount());
        System.out.println("Создано котов: " + Cat.getCount());

        Bowl bowl = new Bowl(30);
        Cat[] cats = {catBarsik, catMurzik, catPushok};

        System.out.println("\n--- Кормление котов ---");
        for (Cat cat : cats) {
            cat.eat(bowl);
        }

        System.out.println("\n--- Сытость котов ---");
        for (Cat cat : cats) {
            System.out.println(cat.getName() + ": " + (cat.isSatiety() ? "сыт" : "голоден"));
        }

        bowl.addFood(20);
        System.out.println("\n--- Повторная кормёжка после добавления еды ---");
        for (Cat cat : cats) {
            if (!cat.isSatiety()) {
                cat.eat(bowl);
            }
        }

        System.out.println("\n--- Итоговая сытость котов ---");
        for (Cat cat : cats) {
            System.out.println(cat.getName() + ": " + (cat.isSatiety() ? "сыт" : "голоден"));
        }
    }
}






