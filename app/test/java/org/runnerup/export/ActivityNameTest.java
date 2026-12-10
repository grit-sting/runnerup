package org.runnerup.export;

import static org.junit.Assert.assertEquals;

import java.util.TimeZone;
import org.junit.Test;
import org.runnerup.workout.Sport;

public class ActivityNameTest {

  private static final TimeZone UTC = TimeZone.getTimeZone("UTC");

  // 2026-12-10T00:00:00Z
  private static final long MIDNIGHT_UTC = 1796860800L;

  private static long atHour(int hour) {
    return MIDNIGHT_UTC + hour * 3600L;
  }

  @Test
  public void timeOfDayBoundaries() {
    assertEquals("Night", ActivityName.timeOfDay(4));
    assertEquals("Morning", ActivityName.timeOfDay(5));
    assertEquals("Morning", ActivityName.timeOfDay(11));
    assertEquals("Afternoon", ActivityName.timeOfDay(12));
    assertEquals("Afternoon", ActivityName.timeOfDay(16));
    assertEquals("Evening", ActivityName.timeOfDay(17));
    assertEquals("Evening", ActivityName.timeOfDay(20));
    assertEquals("Night", ActivityName.timeOfDay(21));
    assertEquals("Night", ActivityName.timeOfDay(0));
  }

  @Test
  public void sportsAndFallback() {
    assertEquals("Morning Run", ActivityName.of(Sport.RUNNING, atHour(7), UTC));
    assertEquals("Evening Treadmill Run", ActivityName.of(Sport.TREADMILL, atHour(19), UTC));
    assertEquals("Afternoon Ride", ActivityName.of(Sport.BIKING, atHour(14), UTC));
    assertEquals("Night Indoor Ride", ActivityName.of(Sport.STATIONARY_BIKE, atHour(22), UTC));
    assertEquals("Morning Walk", ActivityName.of(Sport.WALKING, atHour(9), UTC));
    assertEquals("Afternoon Orienteering", ActivityName.of(Sport.ORIENTEERING, atHour(13), UTC));
    assertEquals("Evening Gym Workout", ActivityName.of(Sport.GYM, atHour(18), UTC));
    assertEquals("Evening Workout", ActivityName.of(Sport.OTHER, atHour(18), UTC));
    assertEquals("Evening Workout", ActivityName.of(null, atHour(18), UTC));
  }

  @Test
  public void usesTheGivenTimeZone() {
    // 20:49 UTC is 21:49 in Amsterdam in winter: evening in UTC, night locally.
    long start = MIDNIGHT_UTC + 20 * 3600L + 49 * 60L;
    assertEquals("Evening Run", ActivityName.of(Sport.RUNNING, start, UTC));
    assertEquals(
        "Night Run",
        ActivityName.of(Sport.RUNNING, start, TimeZone.getTimeZone("Europe/Amsterdam")));
  }
}
