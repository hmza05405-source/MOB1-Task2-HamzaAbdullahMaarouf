package com.example.courseslist;

import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private GridLayout coursesGrid;

    private final int[] courseNames = {
            R.string.course_1,
            R.string.course_2,
            R.string.course_3,
            R.string.course_4,
            R.string.course_5,
            R.string.course_6
    };

    private final int[] courseIcons = {
            R.string.course_icon_1,
            R.string.course_icon_2,
            R.string.course_icon_3,
            R.string.course_icon_4,
            R.string.course_icon_5,
            R.string.course_icon_6
    };

    private final int[] lessonCounts = {
            12, 15, 10, 8, 14, 11
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        coursesGrid = findViewById(R.id.coursesGrid);

        addCourses();
    }

    private void addCourses() {

        for (int i = 0; i < courseNames.length; i++) {

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setGravity(Gravity.CENTER);
            card.setPadding(12, 22, 12, 22);

            GradientDrawable background = new GradientDrawable();
            background.setColor(getColor(R.color.courses_card));
            background.setCornerRadius(25);
            background.setStroke(
                    2,
                    getColor(R.color.courses_primary)
            );

            card.setBackground(background);

            TextView icon = new TextView(this);
            icon.setText(getString(courseIcons[i]));
            icon.setTextSize(48);
            icon.setGravity(Gravity.CENTER);

            card.addView(icon);

            TextView name = new TextView(this);
            name.setText(getString(courseNames[i]));
            name.setTextSize(16);
            name.setTypeface(null, Typeface.BOLD);
            name.setTextColor(getColor(R.color.courses_text));
            name.setGravity(Gravity.CENTER);
            name.setPadding(5, 15, 5, 10);

            card.addView(name);

            TextView lessons = new TextView(this);
            lessons.setText(
                    getString(R.string.lessons_count, lessonCounts[i])
            );
            lessons.setTextSize(13);
            lessons.setTextColor(
                    getColor(R.color.courses_secondary)
            );
            lessons.setGravity(Gravity.CENTER);

            card.addView(lessons);

            GridLayout.LayoutParams params =
                    new GridLayout.LayoutParams();

            params.width = 0;
            params.height = ViewGroup.LayoutParams.WRAP_CONTENT;
            params.columnSpec = GridLayout.spec(
                    i % 2, 1, 1f
            );

            params.setMargins(7, 7, 7, 14);

            card.setLayoutParams(params);

            coursesGrid.addView(card);
        }
    }
}