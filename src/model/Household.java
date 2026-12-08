import java.time.LocalDate;
import java.util.ArrayList;

public class Household{

    private String houseId;
    private String houseName;
    private String address;
    private LocalDate joiningDate;
    private ArrayList<RecyclingEvent> recyclingEvents;
    private double ecoPoints;

    public Household(String houseId, String houseName, String address){

        this.houseId = houseId;
        this.houseName = houseName;
        this.address = address;
        this.joiningDate = LocalDate.now();
        this.recyclingEvents = new ArrayList<>();

    }

    public String getHouseId(){
        return houseId;
    }

    public String getHouseName(){
        return houseName;
    }

    public String getAddress(){
        return address;
    }

    public LocalDate getJoiningDate(){
        return joiningDate;
    }

    public ArrayList<RecyclingEvent> getRecyclingEvents(){
        return recyclingEvents;
    }

    public double getEcoPoints(){
        return ecoPoints;
    }

    public void addRecyclingEvent(RecyclingEvent event) {

        recyclingEvents.add(event);
    }

    public void addPoints(double points) {
        ecoPoints = ecoPoints + points;
    }

}

