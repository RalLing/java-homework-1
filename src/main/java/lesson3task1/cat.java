package lesson3task1;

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