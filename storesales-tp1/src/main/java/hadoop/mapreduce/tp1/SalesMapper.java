package hadoop.mapreduce.tp1;

import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

import java.io.IOException;

public class SalesMapper extends Mapper<LongWritable, Text, Text, DoubleWritable> {
    private Text store = new Text();
    private DoubleWritable cost = new DoubleWritable();

    @Override
    protected void map(LongWritable key, Text value, Context context)
            throws IOException, InterruptedException {
        String[] fields = value.toString().split("\\s+");
        if (fields.length >= 5) {
            try {
                store.set(fields[2]); // store
                cost.set(Double.parseDouble(fields[4])); // cost
                context.write(store, cost);
            } catch (NumberFormatException ignored) {}
        }
    }
}
