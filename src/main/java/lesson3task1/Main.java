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

abstract class Animal {
    private static int count = 0;
    protected final String name;
    private final int maxRunDistance;
    private final int maxSwimDistance;

    protected Animal(String name, int maxRunDistance, int maxSwimDistance) {
        this.name = name;
        this.maxRunDistance = maxRunDistance;
        this.maxSwimDistance = maxSwimDistance;
        count++;
    }

    public String getName() {
        return name;
    }

    public static int getCount() {
        return count;
    }

    public void run(int distance) {
        if (distance < 0) {
            System.out.println(name + " не может пробежать отрицательную дистанцию.");
            return;
        }
        if (maxRunDistance <= 0) {
            System.out.println(name + " не умеет бегать.");
        } else if (distance <= maxRunDistance) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не смог пробежать " + distance + " м. (лимит: " + maxRunDistance + " м.)");
        }
    }

    public void swim(int distance) {
        if (distance < 0) {
            System.out.println(name + " не может проплыть отрицательную дистанцию.");
            return;
        }
        if (maxSwimDistance <= 0) {
            System.out.println(name + " не умеет плавать.");
        } else if (distance <= maxSwimDistance) {
            System.out.println(name + " проплыл " + distance + " м.");
        } else {
            System.out.println(name + " не смог проплыть " + distance + " м. (лимит: " + maxSwimDistance + " м.)");
        }
    }
}

class Dog extends Animal {
    private static int count = 0;

    public Dog(String name) {
        super(name, 500, 10);
        count++;
    }

    public static int getCount() {
        return count;
    }
}

class Cat extends Animal {
    private static int count = 0;
    private final int appetite;
    private boolean satiety;

    public Cat(String name, int appetite) {
        super(name, 200, 0);
        this.appetite = Math.max(0, appetite);
        this.satiety = false;
        count++;
    }

    public static int getCount() {
        return count;
    }

    public boolean isSatiety() {
        return satiety;
    }

    public void eat(Bowl bowl) {
        if (satiety) {
            System.out.println(name + " уже сыт.");
            return;
        }
        if (bowl.decreaseFood(appetite)) {
            satiety = true;
            System.out.println(name + " покушал (" + appetite + " ед. еды) и теперь сыт.");
        } else {
            System.out.println(name + " не стал кушать: в миске недостаточно еды (нужно " + appetite + ", осталось " + bowl.getFood() + ").");
        }
    }
}

class Bowl {
    private int food;

    public Bowl(int food) {
        this.food = Math.max(0, food);
    }

    public int getFood() {
        return food;
    }

    public boolean decreaseFood(int amount) {
        if (amount <= 0 || amount > food) {
            return false;
        }
        food -= amount;
        if (food < 0) {
            food = 0;
        }
        return true;
    }

    public void addFood(int amount) {
        if (amount > 0) {
            food += amount;
            System.out.println("В миску добавили " + amount + " ед. еды. Теперь в миске: " + food);
        }
    }
}
