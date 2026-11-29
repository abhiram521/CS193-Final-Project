package analytics;

import models.ListeningRecord;
import java.util.Calendar;
import java.util.List;

public class TrendAnalyzer {

    // Count plays on a specific day of the week
    public static int getPlaysOnDay(List<ListeningRecord> records, int targetDayOfWeek) {
        int count = 0;
        Calendar cal = Calendar.getInstance();

        for (ListeningRecord record : records) {
            cal.setTimeInMillis(record.getTimestamp());
            int day = cal.get(Calendar.DAY_OF_WEEK);
            if (day == targetDayOfWeek) {
                count++;
            }
        }
        return count;
    }

    // Tally plays into a 7-element array (Index 0 = Sunday, ..., 6 = Saturday) using basic arrays
    public static int[] getPlaysPerDayArray(List<ListeningRecord> records) {
        int[] dayCounts = new int[7];
        Calendar cal = Calendar.getInstance();

        for (ListeningRecord record : records) {
            cal.setTimeInMillis(record.getTimestamp());
            int dayIndex = cal.get(Calendar.DAY_OF_WEEK) - 1; // Calendar.SUNDAY is 1, so index is 0
            dayCounts[dayIndex]++;
        }
        return dayCounts;
    }
}