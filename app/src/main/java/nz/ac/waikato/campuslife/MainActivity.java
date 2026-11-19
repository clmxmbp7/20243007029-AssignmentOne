package nz.ac.waikato.campuslife;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_TOPIC_INDEX = "nz.ac.waikato.campuslife.TOPIC_INDEX";
    public static final String EXTRA_TOPIC_LABEL = "nz.ac.waikato.campuslife.TOPIC_LABEL";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    /**
     * Handles all four topic buttons. Each button supplies its array index in
     * its XML tag and its display label in its content description.
     */
    public void onTopicClicked(View view) {
        String topic = view.getContentDescription().toString();
        int topicIndex = Integer.parseInt(String.valueOf(view.getTag()));

        Toast.makeText(
                this,
                getString(R.string.topic_clicked, topic),
                Toast.LENGTH_SHORT
        ).show();

        Intent detailIntent = new Intent(this, DetailActivity.class);
        detailIntent.putExtra(EXTRA_TOPIC_INDEX, topicIndex);
        detailIntent.putExtra(EXTRA_TOPIC_LABEL, topic);
        startActivity(detailIntent);
    }
}
