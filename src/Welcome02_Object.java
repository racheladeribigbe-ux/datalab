import noaa.Feed;

/*
 * Warm-up 2: three stations, each one an object.
 *
 * main does the fetching. Each report's three values go into a Reading, and
 * from then on the program asks the Readings, not the internet. Your Cereal
 * class will work the same way, built from values read out of a file.
 * Swap one id for the station nearest you.
 */
public class Welcome02_Object {
   public static void main(String[] args) {
      String[] ids = {"KATL", "KSAV", "KSEA"};
      Reading[] readings = new Reading[ids.length];

      for (int i = 0; i < ids.length; i++) {
         Feed feed = Feed.load("https://forecast.weather.gov/xml/current_obs/" + ids[i] + ".xml");
         readings[i] = new Reading(ids[i], feed.getDouble("temp_f"), feed.getString("weather"));
         System.out.println(readings[i]);
      }

      Reading coldest = readings[0];
      for (int i = 1; i < readings.length; i++) {
         if (readings[i].isColderThan(coldest)) {
            coldest = readings[i];
         }
      }
      System.out.println("Coldest: " + coldest.getId());
   }
}

/* What one station reported, kept after the download is over. */
class Reading {
   private String id;
   private double tempF;
   private String sky;

   public Reading(String id, double tempF, String sky) {
      this.id = id;
      this.tempF = tempF;
      this.sky = sky;
   }

   public String getId() {
      return id;
   }

   public double getTempF() {
      return tempF;
   }

   public boolean isColderThan(Reading other) {
      return tempF < other.getTempF();
   }

   public String toString() {
      return id + ": " + tempF + " F, " + sky;
   }
}
