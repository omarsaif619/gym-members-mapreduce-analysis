import java.io.IOException;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;
public class gymmembersmapper    
extends Mapper<LongWritable, Text, Text, Text> {
@Override
public void map(LongWritable key, Text value,Context context)
throws IOException, InterruptedException {
String line = value.toString();
if (line.trim().isEmpty()) { return; }
if (line.startsWith("Age")) {
return;
}
String[] columns = line.split("\t", -1);
  if (columns.length == 15) {
try {
String workoutType = columns[9].trim();
double caloriesBurned =
Double.parseDouble(columns[8].trim());
double sessionDuration =
Double.parseDouble(columns[7].trim());
int averageBPM =
Integer.parseInt(columns[5].trim());
String result = caloriesBurned + "," +
sessionDuration + "," +
averageBPM;
context.write(new Text(workoutType),
new Text(result));
} catch (NumberFormatException e) {
context.getCounter("Data Quality","Invalid Records").increment(1);
}
} else {
context.getCounter("Data Quality","Invalid Records").increment(1);
}
    }
}
