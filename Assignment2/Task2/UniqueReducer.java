package stubs;

import java.io.IOException;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

public class UniqueReducer extends Reducer<Text, IntWritable, Text, IntWritable> {
	@Override
	public void reduce(Text key, Iterable<IntWritable> values, Context context) throws IOException, InterruptedException {
		int sum = 0; // Initialize sum for this state_territory
		
		// Sum all counts for the current key
		for (IntWritable value : values) {
			sum += value.get();
		}
		
		context.write(key, new IntWritable(sum)); // Emit the state_territory and its total count
	}
}