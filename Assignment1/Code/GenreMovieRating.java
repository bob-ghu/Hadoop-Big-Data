package stubs;

import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.io.DoubleWritable;

public class GenreMovieRating {
	public static void main(String[] args) throws Exception {
		// Check if the program is called with the correct number of arguments (input & output path).
        // If not, display usage instructions and exit.
		if (args.length != 2) {
			System.out.printf("Usage: GenreMovieRating <input dir> <output dir>\n");
			System.exit(-1);
		}
		// Create a new Hadoop Job instance.
		Job job = new Job(); 
		// Tell Hadoop which class contains the main method (needed when running on a cluster).
		job.setJarByClass(GenreMovieRating.class);
		// Set a job name that will appear in Hadoop’s job tracker/console.
		job.setJobName("Genre Movie Rating");
		// Set the input (dataset file/directory) and output (results directory) paths.
		FileInputFormat.setInputPaths(job, new Path(args[0]));
		FileOutputFormat.setOutputPath(job, new Path(args[1]));
		// Register the Mapper and Reducer classes that perform the computation.
		job.setMapperClass(MovieRatingMapper.class);
		job.setReducerClass(MovieRatingReducer.class);
		// Define the output key and value types produced by the Reducer.
        // Key: Text (genre or combined genres), Value: DoubleWritable (average rating).
		job.setOutputKeyClass(Text.class);
		job.setOutputValueClass(DoubleWritable.class);
		
		System.out.println("Name: Siew Yat Fei");
		System.out.println("Student ID: 104841067");
		// Submit the job to Hadoop and wait for completion.
        // Exit with status 0 if successful, or 1 if failed.
		boolean success = job.waitForCompletion(true);
		System.exit(success ? 0 : 1);
	}
}