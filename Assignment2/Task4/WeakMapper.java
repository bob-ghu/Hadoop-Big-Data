package stubs;

import java.io.IOException;

import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class WeakMapper extends Mapper<LongWritable, Text, Text, Text> {
	@Override
	public void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
		String line = value.toString(); // Convert input line from Text to String
		
		String[] data = line.split("\\t"); // Split line by tab
		
		String lng_code = data[0];
		String[] lng_names = data[1].split(" / "); // data uses " / " as separator
		
		// Emit one (lng_code, lng_name) pair per name
		if (lng_names.length > 0) {
			for (String lng_name : lng_names) {
				context.write(new Text(lng_code), new Text(lng_name.trim()));
			}
		}
	}
}