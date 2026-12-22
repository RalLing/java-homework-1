package lesson3task1;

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