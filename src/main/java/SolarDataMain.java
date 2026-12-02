import java.io.FileNotFoundException;
import java.util.ArrayList;

public class SolarDataMain {
    public static void main(String[] args) throws FileNotFoundException {

        SolarDataReader solarDataReader = new SolarDataReader();

        ArrayList<SolarData> data = new ArrayList<>();

        data.addAll(solarDataReader.readData("data/solcelle1.csv"));
       // data.addAll(solarDataReader.readData("data/solcelle2.tsv"));
       // data.addAll(solarDataReader.readData("data/solcelle3.tsv"));


        System.out.println("Antal registreringer" + data.size());

        for (SolarData solarData : data) {
            System.out.println("solcelle ID: " + solarData.getscID());
            System.out.println("dato: " + solarData.getSolCelleDate());
            System.out.println("tidspunkt: " + solarData.getSolCelleTime());
            System.out.println("produktion: " + solarData.getOnline() + "kWh");
        }
    }
}
