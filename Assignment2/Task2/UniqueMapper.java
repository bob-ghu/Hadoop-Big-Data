package stubs;

import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class UniqueMapper extends Mapper<LongWritable, Text, Text, IntWritable> {
	@Override
	public void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
		String line = value.toString(); // Convert input line from Text to String
		
        String[] data = line.split("\\t"); // Split line by tab
		
		String[] StateTerritories = data[7].split(","); // Split state_territory column by comma
		
		// For each non-empty state_territory value, trim and emit it with a count of 1
		for (String st : StateTerritories){
			if (st.length() > 0){
				context.write(new Text(st.trim()), new IntWritable(1));
			}
		}
	}
}