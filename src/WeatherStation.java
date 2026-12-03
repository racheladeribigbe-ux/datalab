/*
 * One station from the Weather Service's index: its id, its name, the state
 * or province it is in, and where it sits on the map.
 */
public class WeatherStation {
   private String id;
   private String name;
   private String state;
   private double latitude;
   private double longitude;

   public WeatherStation(String id, String name, String state, double latitude, double longitude) {
      this.id = id;
      this.name = name;
      this.state = state;
      this.latitude = latitude;
      this.longitude = longitude;
   }

   public String getId() {
      return id;
   }

   public String getName() {
      return name;
   }

   public String getState() {
      return state;
   }

   public double getLatitude() {
      return latitude;
   }

   public double getLongitude() {
      return longitude;
   }

   /* True when the station is in this state: "oh" and "OH" both find Ohio's. */
   public boolean isIn(String st) {
      return state.equalsIgnoreCase(st);
   }

   public String toString() {
      return id + " (" + name + ")";
   }
}
