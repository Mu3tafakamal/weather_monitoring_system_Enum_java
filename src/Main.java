 interface Describable{
    String getDescription();
 }
enum weatherCondition implements Describable{
    SUNNY( "20 to 35"),
    CLOUDY( "20 to 35"),
    RAINY( "20 to 35"),
    SNOWY( "20 to 35"),
    WINDY( "20 to 35");
    private String description;

    weatherCondition(String description){
        this.description = description;
    }

    public String getDescription(){
        return description;
    };
}
public class Main {
    public static void main(String[] args){
        for (weatherCondition condition : weatherCondition.values()) {
            System.out.println("Weather temperature :" + condition.getDescription());
        }
    }
}

