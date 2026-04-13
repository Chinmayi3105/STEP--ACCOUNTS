 // Create TravelComputation Class to compute the Distance and Travel Time

public class TravelComputation {

    public static void main(String[] args) {

        // Create a variable name to indicate the person traveling
        String name = "Eric";

        // Create variables for cities
        String fromCity = "Chennai";
        String viaCity = "Vellore";
        String toCity = "Bangalore";

        // Distance from Chennai to Vellore
        double distanceFromToVia = 156.6;

        // Time from Chennai to Vellore in minutes (4 hours 4 mins)
        int timeFromToVia = 4 * 60 + 4;

        // Distance from Vellore to Bangalore
        double distanceViaToFinalCity = 211.8;

        // Time from Vellore to Bangalore in minutes (4 hours 25 mins)
        int timeViaToFinalCity = 4 * 60 + 25;

        // Total distance
        double totalDistance = distanceFromToVia + distanceViaToFinalCity;

        // Total time in minutes
        int totalTime = timeFromToVia + timeViaToFinalCity;

        // Print the travel details
        System.out.println("The Total Distance travelled by " + name +
                " from " + fromCity +
                " to " + toCity +
                " via " + viaCity +
                " is " + totalDistance + " km and the Total Time taken is "
                + totalTime + " minutes.");
    }
}