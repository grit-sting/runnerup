/*
 *  This program is free software: you can redistribute it and/or modify
 *  it under the terms of the GNU General Public License as published by
 *  the Free Software Foundation, either version 3 of the License, or
 *  (at your option) any later version.
 *
 *  This program is distributed in the hope that it will be useful,
 *  but WITHOUT ANY WARRANTY; without even the implied warranty of
 *  MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *  GNU General Public License for more details.
 *
 *  You should have received a copy of the GNU General Public License
 *  along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */

package org.runnerup.export;

import java.util.Calendar;
import java.util.TimeZone;
import org.runnerup.workout.Sport;

/**
 * A title such as "Evening Run" from the sport and the local start time. English, like the export
 * track names it replaces.
 */
public final class ActivityName {

  private ActivityName() {}

  public static String of(Sport sport, long startTimeSeconds, TimeZone timeZone) {
    Calendar start = Calendar.getInstance(timeZone);
    start.setTimeInMillis(startTimeSeconds * 1000);
    return timeOfDay(start.get(Calendar.HOUR_OF_DAY)) + " " + activity(sport);
  }

  static String timeOfDay(int hour) {
    if (hour >= 5 && hour < 12) {
      return "Morning";
    }
    if (hour >= 12 && hour < 17) {
      return "Afternoon";
    }
    if (hour >= 17 && hour < 21) {
      return "Evening";
    }
    return "Night";
  }

  static String activity(Sport sport) {
    if (sport == null) {
      return "Workout";
    }
    switch (sport) {
      case RUNNING:
        return "Run";
      case TREADMILL:
        return "Treadmill Run";
      case BIKING:
        return "Ride";
      case STATIONARY_BIKE:
        return "Indoor Ride";
      case WALKING:
        return "Walk";
      case ORIENTEERING:
        return "Orienteering";
      case GYM:
        return "Gym Workout";
      default:
        return "Workout";
    }
  }
}
