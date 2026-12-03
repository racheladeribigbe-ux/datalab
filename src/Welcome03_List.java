import noaa.Feed;
import java.util.ArrayList;
import java.util.Scanner;

/*
 * Warm-up 3: every station, in one ArrayList.
 *
 * The Weather Service's index lists each station it reports on: the US, its
 * territories, and some of Canada. Each one becomes a WeatherStation, and
 * then the list is searched the two ways you will search the cereals: keep
 * the ones that match, and find the one with the smallest value.
 */
public class Welcome03_List {
   public static void main(String[] args) {
      Feed index = Feed.load("https://forecast.weather.gov/xml/current_obs/index.xml");
      ArrayList<WeatherStation> stations = new ArrayList<WeatherStation>();
      for (Feed s : index.getAll("station")) {
         stations.add(new WeatherStation(s.getString("station_id"), s.getString("station_name"),
               s.getString("state"), s.getDouble("latitude"), s.getDouble("longitude")));
      }
      System.out.println(stations.size() + " stations in the index.");

      // Keep the ones that match: a new list, and one pass over the old.
      Scanner in = new Scanner(System.in);
      System.out.print("Which state? Two letters, such as OH: ");
      String state = in.next();
      in.close();
      ArrayList<WeatherStation> inState = new ArrayList<WeatherStation>();
      for (WeatherStation ws : stations) {
         if (ws.isIn(state)) {
            inState.add(ws);
         }
      }
      for (WeatherStation ws : inState) {
         System.out.println("  " + ws);
      }
      System.out.println(inState.size() + " stations in " + state.toUpperCase() + ".");

      // The smallest: start with the first, and let each later one replace it
      // when it is farther south.
      WeatherStation south = stations.get(0);
      for (int i = 1; i < stations.size(); i++) {
         if (stations.get(i).getLatitude() < south.getLatitude()) {
            south = stations.get(i);
         }
      }
      System.out.println("Farthest south: " + south + ", latitude " + south.getLatitude());
   }
}
