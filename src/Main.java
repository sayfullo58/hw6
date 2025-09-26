public class Main {
    public static void main(String[] args) {
        // Создание оружия для босса
        Weapon swordOfBoss = new Weapon();
        swordOfBoss.setType(WeaponType.SWORD);
        swordOfBoss.setName("Меч Короля");

        // 5. Создание экземпляра босса и установка свойств
        Boss dragonBoss = new Boss();
        dragonBoss.setName("Дракон-Король");
        dragonBoss.setHealth(1000);
        dragonBoss.setAttackPower(200);
        dragonBoss.setWeapon(swordOfBoss);

        System.out.println("--- Информация о боссе ---");
        dragonBoss.printInfo();
        System.out.println("\n");
    }

    // 10. Создание и заполнение данными 2 экземпляров Skeleton
    Skeleton archerSkeleton = new Skeleton();

    {
        archerSkeleton.setName("Скелет-Лучник");
        archerSkeleton.setHealth(150);
        archerSkeleton.setAttackPower(30);
        Weapon bow = new Weapon();
        bow.setType(WeaponType.BOW);
        bow.setName("Короткий лук");
        archerSkeleton.setWeapon(bow);
        archerSkeleton.setArrows(50);
    }
    Skeleton meleeSkeleton = new Skeleton();
    {
        meleeSkeleton.setName("Скелет-Воин");
        meleeSkeleton.setHealth(180);
        meleeSkeleton.setAttackPower(45);
        Weapon axe = new Weapon();
        axe.setType(WeaponType.AXE);
        axe.setName("Боевой топор");
    }
}