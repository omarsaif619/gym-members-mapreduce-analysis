import java.io.IOException;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;
 
public class gymmebersreducer
    extends Reducer<Text, Text, Text, Text> {
 
    @Override
    public void reduce(Text key, Iterable<Text> values,
                       Context context)
                       throws IOException, InterruptedException {
double totalCalories = 0.0;
        double totalDuration = 0.0;
        double totalBPM = 0.0;
        int count = 0;
for (Text value : values) {
 
            String[] data = value.toString().split(",");
 
            totalCalories += Double.parseDouble(data[0]);
            totalDuration += Double.parseDouble(data[1]);
            totalBPM += Double.parseDouble(data[2]);
 
            count++;
        }
 
        double averageDuration = 0.0;
        double averageBPM = 0.0;
        if (count > 0) {
            averageDuration = totalDuration / count;
            averageBPM = totalBPM / count;
        }
 
        String result = String.format(
            java.util.Locale.US,
            "Total Calories Burned: %.2f, " +
            "Average Session Duration: %.2f hours, " +
            "Average BPM: %.2f",
            totalCalories,
            averageDuration,
            averageBPM
        );
context.write(key, new Text(result));
    }
}
