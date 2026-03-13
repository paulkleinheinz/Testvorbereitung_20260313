package at.hakimst.apr;

public class Main {

    public static void main(String[] args) {
        Speise s1 = new Speise("Apfel", 10);
        Speise s2 = new Speise("Birne", 15);
        Speise s3 = new Speise("Zitrone", 5);

        System.out.println(s3.compareTo(s1));
    }
}

