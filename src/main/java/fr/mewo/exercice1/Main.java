package fr.mewo.exercice1;

public class Main {
    public static void main(String[] args) {
        CarreService service = new CarreService();
        System.out.println("Le carré de 7 est " + service.calculerCarre(7));
        System.out.println("Le carré de -4 est " + service.calculerCarre(-4));
        System.out.println("Le carré de 0 est " + service.calculerCarre(0));
    }
}
