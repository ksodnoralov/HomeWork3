//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Задача 1//
        System.out.println("Задание 1");
        byte b = 100;
        short s = 1000;
        int i = 1000000;
        long l = 1000000000L;
        float f = 1.1111f;
        double d = 1.1111111111;
        System.out.println("Значение переменной b с типом byte равно " + b);
        System.out.println("Значение переменной s с типом short равно " + s);
        System.out.println("Значение переменной i с типом int равно " + i);
        System.out.println("Значение переменной l с типом long равно " + l);
        System.out.println("Значение переменной f с типом float равно " + f);
        System.out.println("Значение переменной d с типом double равно " + d);

        //Задача 2//
        System.out.println(" ");
        System.out.println("Задание 2");
        float f1 = 27.12f;
        long l1 = 987678965549L;
        float f2 = 2.786f;
        short s1 = 569;
        short s2 = -159;
        float f3 = 27.897f;
        byte  b1 = 67;

        //Задача 3//
        System.out.println(" ");
        System.out.println("Задание 3");
        byte lp = 23;
        byte as = 27;
        byte ea = 30;
        short totalSheets = 480;
        System.out.println("На каждого ученика рассчитано " + (totalSheets / (lp + as + ea)) + " листов бумаги.");

        //Задача 4//
        System.out.println(" ");
        System.out.println("Задание 4");
        short productiveIn20Min = 20 / 2 * 16;
        short productiveIn1day = (short) ((productiveIn20Min) * 3 * 24);
        int productiveIn3day = (productiveIn1day * 3);
        int productiveIn1month = productiveIn3day * 10;
        System.out.println("За 20 минут машина произвела " + productiveIn20Min + " штук бутылок.");
        System.out.println("За 1 день машина произвела " + productiveIn1day + " штук бутылок.");
        System.out.println("За 3 дня машина произвела " + productiveIn3day + " штук бутылок.");
        System.out.println("За 1 месяц машина произвела " + productiveIn1month + " штук бутылок.");

        //Задача 5//
        System.out.println(" ");
        System.out.println("Задание 5");
        byte totalJar = 120;
        byte whiteJarIn1Office = 2;
        byte brownJarIn1Office = 4;
        byte totalOffice = (byte) (totalJar / (whiteJarIn1Office + brownJarIn1Office));
        byte totalWhiteJar = (byte) (totalJar / (whiteJarIn1Office + brownJarIn1Office) * whiteJarIn1Office);
        byte totalBrownJar = (byte) (totalJar / (whiteJarIn1Office + brownJarIn1Office) * brownJarIn1Office);
        System.out.println("В школе, где " + totalOffice + " классов, нужно " + totalWhiteJar + " банок белой краски и " + totalBrownJar + " банок коричневой краски.");

        //Задача 6//
        System.out.println(" ");
        System.out.println("Задание 6");
        int bananaWeight = 5 * 80;
        int milkWeight = 2 * 105;
        int iceCreamWeight = 2 * 100;
        int eggWeight = 4 * 70;
        int totalWeighhtInG = bananaWeight + milkWeight + iceCreamWeight + eggWeight;
        float totalWeightInKg = totalWeighhtInG / 1000f;
        System.out.println("Общая масса завтрака спортсмена в граммах - " + totalWeighhtInG);
        System.out.println("Общая масса завтрака спортсмена в килограммах - " + totalWeightInKg);

        //Задача 7//
        System.out.println(" ");
        System.out.println("Задание 7");
        short neededWeight = 7 * 1000;
        short firstRation = (short) ((short) neededWeight / 250);
        short secondRation = (short) ((short)  neededWeight / 500);
        short averageDays = (short) ((short) (firstRation + secondRation) / 2);
        System.out.println("При похудении на 250 г. в день, спортсмену потребуется " + firstRation + " дней.");
        System.out.println("При похудении на 500 г. в день, спортсмену потребуется " + secondRation + " дней.");
        System.out.println("В среднем потребуется " + averageDays + " день.");

        //Задача 8//
        System.out.println(" ");
        System.out.println("Задание 8");
        int zpMasha = 67760;
        int zpDenis = 83690;
        int zpKristina = 76230;
        float koeficient = 1.1f;
        int newZpMasha = (int) (zpMasha * koeficient);
        int newZpDenis = (int)  (zpDenis * koeficient);
        int newZpKristina = (int) (zpKristina * koeficient);
        int diffZpMasha = (newZpMasha - zpMasha) * 12;
        int diffZpDenis = (newZpDenis - zpDenis) * 12;
        int diffZpKristina = (newZpKristina - zpKristina) * 12;
        System.out.println("Маша теперь получает " + newZpMasha + " рублей. Годовой доход вырос на " + diffZpMasha + " рублей.");
        System.out.println("Денис теперь получает " + newZpDenis + " рублей. Годовой доход вырос на " + diffZpDenis + " рублей.");
        System.out.println("Маша теперь получает " + newZpKristina + " рублей. Годовой доход вырос на " + diffZpKristina + " рублей.");




    }
}