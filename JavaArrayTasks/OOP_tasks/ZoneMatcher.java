import java.util.Scanner;
public class ZoneMatcher {
    Scanner input = new Scanner(System.in);
    public enum Zone {
        NORTH_CENTRAL(new String[]{"benue","fct","kogi","kwara","nassarawa","niger","plateau"}),
        NORTH_WEST(new String[]{"kaduna","katsina","kano","kebbi","sokoto","jigawa","zamfara"}),
        NORTH_EAST(new String[]{"adamawa","bauchi","borno","gombe","taraba","yobe"}),
        SOUTH_EAST(new String[]{"abia","anambra","ebonyi","enugu","imo"}),
        SOUTH_SOUTH(new String[]{"akwa-ibom","bayelsa","cross-river","delta","edo","rivers"}),
        SOUTH_WEST(new String[]{"ekiti","lagos","osun","ondo","ogun","oyo"})

        private String[] zoneStates;

        Zone(String[] states){
            this.zoneStates = states;
        }

        //crete the loop to move through zones and states

        


    }
}