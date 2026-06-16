package stubs;

import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class WeakEntities {
	public static void main(String[] args) throws Exception {
		// Check command-line arguments: exactly 2 expected (input and output paths)
		if (args.length != 2) {
			System.err.println("Usage: WeakEntities <input path> <output path>");
			System.exit(-1);
		}
		Job job = new Job(); // Create a new Job
		
		// Set the jar by finding the class location
		job.setJarByClass(WeakEntities.class);
			    
		// Set mapper class
		job.setMapperClass(WeakMapper.class);
			    
		// Set the output key and value types for the job
		job.setOutputKeyClass(Text.class);		  // e.g., lng_code as Text
		job.setOutputValueClass(Text.class);	  // e.g., lng_name as Text
		
        // Set input and output paths from command-line arguments
        FileInputFormat.setInputPaths(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));
		    
        // Print student info
        System.out.println("Name: Siew Yat Fei");
        System.out.println("Student ID: 104841067");
		
		// Submit the job and wait for completion
		boolean success = job.waitForCompletion(true);
		System.exit(success ? 0 : 1);
	}
}