package ca.concordia.tutorial3_sql;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    protected FloatingActionButton fabAddCourse;
    protected TextView tvCourses;

    int counter = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        fabAddCourse = findViewById(R.id.fabAddCourse);
        tvCourses = findViewById(R.id.tvCourses);

        fabAddCourse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DatabaseHelper myDbHelper = new DatabaseHelper(MainActivity.this);

                Course course390 = new Course("Product Design", "ELEC 390"+counter);
                counter++;
                myDbHelper.insertCourse(course390);

                List<Course> courseList = myDbHelper.getAllCourses();
                String courseString = "";
                for(Course course : courseList) {
                    courseString += course.getCourseCode() + " - " + course.getCourseName() + "\n";
                }
                tvCourses.setText(courseString);
            }
        });
    }
}