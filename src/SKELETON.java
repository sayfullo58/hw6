class Skeleton extends Boss {
    private int arrows;

    public int getArrows() {
        return arrows;
    }

    public void setArrows(int arrows) {
        this.arrows = arrows;
    }

    // 9. Переопределение метода printInfo() в классе Skeleton
    @Override
    public void printInfo() {
        super.printInfo(); // Вызываем метод родительского класса
        System.out.println("Количество стрел: " + arrows);
    }
}