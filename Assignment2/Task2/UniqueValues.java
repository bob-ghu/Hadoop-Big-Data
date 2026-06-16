package stubs;

import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class UniqueValues {
	public static void main(String[] args) throws Exception {
        // Check command-line arguments: exactly 2 expected (input and output paths)
        if (args.length != 2) {
            System.err.println("Usage: UniqueValues <input path> <output path>");
            System.exit(-1);
        }

        Job job = new Job(); // Create a new Job

        // Set the jar by finding the class location
        job.setJarByClass(UniqueValues.class);

        // Set mapper and reducer classes
        job.setMapperClass(UniqueMapper.class);
        job.setReducerClass(UniqueReducer.class);

        // Set the output key and value types for the job
        job.setOutputKeyClass(Text.class);         // e.g., state_territory as Text
        job.setOutputValueClass(IntWritable.class); // e.g., count as IntWritable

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