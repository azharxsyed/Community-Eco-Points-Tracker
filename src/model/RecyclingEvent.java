import java.time.LocalDate;

public class RecyclingEvent{

    private String material;
    private double weight;
    private LocalDate recyclingDate;
    private double points;

    public RecyclingEvent(String material, double weight){

        //if (material.toLowerCase() == (("plastic") || "paper" || "glass" || "metal"))
        this.material = material;
        //else
          //  System.out.println("Invalid input material");
        if(weight <= 0)
            System.out.println("Invalid input weight");
        else
            this.weight = weight;

        this.recyclingDate = LocalDate.now();
    }

    public double ecoPoints(double weight){
        return weight*10;
    }

    public String getMaterial(){
        return material;
    }

    public double getWeight(){
        return weight;
    }

}