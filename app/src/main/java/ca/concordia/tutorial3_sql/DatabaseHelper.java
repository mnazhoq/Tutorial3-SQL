package ca.concordia.tutorial3_sql;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.Toast;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private Context context;

    public static final String DATABASE_NAME = "coursesDb";
    public static final int DATABASE_VERSION = 1;


    public DatabaseHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
        this.context = context;
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        //Create TABLE courses (id INTEGER PRIMARY KEY, courseName TEXT, courseCode TEXT);
        String sql = "CREATE TABLE courses (id INTEGER PRIMARY KEY AUTOINCREMENT, courseName TEXT, courseCode TEXT);";
        sqLiteDatabase.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS courses");
        onCreate(sqLiteDatabase);
    }

    public void insertCourse(Course course) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("courseName", course.getCourseName());
        values.put("courseCode", course.getCourseCode());

        try {
            db.insertOrThrow("courses", null, values);
        }catch (Exception e) {
            Toast.makeText(context, "Error in inserting data : " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
        finally {
            db.close();
        }
    }


    public List<Course> getAllCourses()
    {
        List<Course> courseList = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

//        String sql = "SELECT * FROM courses";
//
//        try {
//            db.rawQuery(sql, null);
//        }catch (Exception e) {
//            Toast.makeText(context, "Error in retrieving data : " + e.getMessage(), Toast.LENGTH_LONG).show();
//        }finally {db.close();}

        Cursor cursor = null;

        try {
            cursor = db.query("courses", null, null, null, null, null, null);

            if(cursor.moveToFirst()) {
                do {
                    long id = cursor.getLong(0);
                    String courseName = cursor.getString(1);
                    String courseCode = cursor.getString(2);

                    Course course = new Course(courseName, courseCode, id);
                    courseList.add(course);

                }while (cursor.moveToNext());
            }
        }
        catch (Exception e) {
            Toast.makeText(context, "Error in retrieving data : " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
        finally {db.close();}



        return courseList;
    }
}
