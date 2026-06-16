package stubs;

import java.io.IOException;
import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

// Mapper class for MovieRating project
// Input Key: LongWritable (line offset in the file)
// Input Value: Text (a single line from the CSV dataset)
// Output Key: Text (genre or combination of genres)
// Output Value: DoubleWritable (movie_facebook_likes)
public class MovieRatingMapper extends Mapper<LongWritable, Text, Text, DoubleWritable> {
	
	@Override
	public void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
		// Split the current line of the dataset into individual columns using a comma delimiter.
		String[] columns = value.toString().split(",");
		// Check if the movie is in the "Color" or "Black and White" category.
		if(columns[0].equals("Color") || columns[0].equals("Black and White")) {
			// Extract the movie_facebook_likes field (last column in the dataset).
			double mvfb_likes = Double.parseDouble(columns[columns.length - 1]);
			// Extract the genre information (column index 9).
			String genre = columns[9];
			// Write the result to the output: (genre, movie_facebook_likes)
			context.write(new Text(genre), new DoubleWritable(mvfb_likes));
		}
	}
}
