
/**
 * Write a description of class WaterLevelMonitor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WaterLevelMonitor
{
    public static void main(String[]arg){
        
    int waterlevel=10000;
    System.out.println("current WaterLevel:"+waterlevel +"l");
    String message= (waterlevel>=1000)
    ?"Warning: water level has reached 1000l or more!"
    :"Status: normal";
    System.out.println(message);
        
    }
    
}