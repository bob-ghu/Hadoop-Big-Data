package stubs;

import java.io.IOException;
import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

// Reducer class for MovieRating project
// Input Key: Text (genre or combination of genres)
// Input Values: Iterable<DoubleWritable> (list of movie_facebook_likes for that genre)
// Output Key: Text (genre)
// Output Value: DoubleWritable (average likes for that genre)
public class MovieRatingReducer extends Reducer<Text, DoubleWritable, Text, DoubleWritable> {
	
	@Override
	public void reduce(Text key, Iterable<DoubleWritable> values, Context context) throws IOException, InterruptedException {
		long movieCount = 0; // Number of movies in this genre
		double totalLikes = 0; // Sum of facebook likes for this genre
		
		// Sum up all likes and count movies
		for (DoubleWritable value : values) {
			movieCount++;
			totalLikes += value.get();
		}
		// Calculate the average likes for this genre
		double avgRating = totalLikes / movieCount;
		
		// Write the result to the output: (genre, average rating)
		context.write(key,  new DoubleWritable(avgRating));
	}
}
