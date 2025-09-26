class Boss extends GameEntity {
    private Weapon weapon;

    public Weapon getWeapon() {
        return weapon;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    // 6. Метод printInfo() для Boss
    public void printInfo() {
        System.out.println("Имя: " + getName());
        System.out.println("Здоровье: " + getHealth());
        System.out.println("Сила атаки: " + getAttackPower());
        if (weapon != null) {
            System.out.println("Оружие: " + weapon.getName() + " (" + weapon.getType() + ")");
        }
    }
}