package lesson3task1;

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
