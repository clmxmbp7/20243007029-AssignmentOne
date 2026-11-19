package nz.ac.waikato.campuslife;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onTopicClicked(View view) {
        String topic = view.getContentDescription().toString();
        Toast.makeText(
                this,
                getString(R.string.topic_clicked, topic),
                Toast.LENGTH_SHORT
        ).show();
    }
}
