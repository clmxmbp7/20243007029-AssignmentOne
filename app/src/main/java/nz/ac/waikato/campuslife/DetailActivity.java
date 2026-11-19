package nz.ac.waikato.campuslife;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        populateTopic();
    }

    /**
     * Uses the shared array index to read the matching image, title and body.
     * The supplied data stores drawable names, so the image identifier is
     * resolved once when this screen is created.
     */
    @SuppressLint("DiscouragedApi")
    private void populateTopic() {

        String[] imageNames = getResources().getStringArray(R.array.string_array_images);
        String[] titles = getResources().getStringArray(R.array.string_array_titles);
        String[] content = getResources().getStringArray(R.array.string_array_content);

        int requestedIndex = getIntent().getIntExtra(MainActivity.EXTRA_TOPIC_INDEX, 0);
        int topicIndex = Math.max(0, Math.min(requestedIndex, titles.length - 1));
        String topicLabel = getIntent().getStringExtra(MainActivity.EXTRA_TOPIC_LABEL);

        int imageResource = getResources().getIdentifier(
                imageNames[topicIndex].trim(),
                "drawable",
                getPackageName()
        );

        ImageView detailIcon = findViewById(R.id.detail_icon);
        TextView detailTopic = findViewById(R.id.detail_topic);
        TextView detailTitle = findViewById(R.id.detail_title);
        TextView detailContent = findViewById(R.id.detail_content);

        detailIcon.setImageResource(imageResource);
        detailIcon.setContentDescription(topicLabel);
        detailTopic.setText(topicLabel);
        detailTitle.setText(titles[topicIndex].trim());
        detailContent.setText(content[topicIndex].trim());
    }
}
