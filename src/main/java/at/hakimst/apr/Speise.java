package at.hakimst.apr;

public class Speise implements Comparable<Speise>{

    private String name;
    private double preis;


    public Speise(String name, double preis) {
        this.name = name;
        this.preis = preis;
    }


    @Override
    public int compareTo(Speise o) {
        return this.name.compareTo(o.getName());
    }

    public String getName() {
        return name;
    }

    public double getPreis() {
        return preis;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPreis(double preis) {
        this.preis = preis;
    }


}
