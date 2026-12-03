import noaa.Feed;

/*
 * Warm-up 1: one station, read live.
 *
 * Feed.load asks the National Weather Service for a station's latest report.
 * Nobody typed these numbers in; the station sends a new report about once
 * an hour. To read another station, change the id: KCLE is Cleveland Hopkins.
 */
public class Welcome01 {
   public static void main(String[] args) {
      String id = "KSEA";
      Feed obs = Feed.load("https://forecast.weather.gov/xml/current_obs/" + id + ".xml");

      String place = obs.getString("location");
      double tempF = obs.getDouble("temp_f");
      String sky = obs.getString("weather");
      String when = obs.getString("observation_time");

      System.out.println(place);
      System.out.println("  " + tempF + " F, " + sky);
      System.out.println("  " + when);
   }
}
