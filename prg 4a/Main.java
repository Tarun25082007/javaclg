abstract class EnergySource {
    int sourceId;
    String sourceName;
    double energyGenerated;

    EnergySource(int id, String name, double energy) {
        sourceId = id;
        sourceName = name;
        energyGenerated = energy;
    }

    abstract double calculateEfficiency();

    void display() {
        System.out.println("Source ID: " + sourceId);
        System.out.println("Source Name: " + sourceName);
        System.out.println("Energy Generated: " + energyGenerated);
        System.out.println("Efficiency: " + calculateEfficiency() + "%");
    }
}

class Solar extends EnergySource {
    Solar(int id, String name, double energy) {
        super(id, name, energy);
    }

    double calculateEfficiency() {
        return (energyGenerated / 5000) * 100;
    }
}

class Wind extends EnergySource {
    Wind(int id, String name, double energy) {
        super(id, name, energy);
    }

    double calculateEfficiency() {
        return (energyGenerated / 8000) * 100;
    }
}

public class Main {
    public static void main(String[] args) {
        EnergySource e;

        e = new Solar(101, "Solar Energy", 4000);
        e.display();

        System.out.println();

        e = new Wind(102, "Wind Energy", 6000);
        e.display();
    }
}