package com.example.sit305_7_1p.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;

import androidx.annotation.Nullable;

import com.example.sit305_7_1p.model.Post;
import com.example.sit305_7_1p.util.Util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    public DatabaseHelper(@Nullable Context context) {
        super(context, Util.DATABASE_NAME, null, Util.DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_POSTS_TABLE = "CREATE TABLE " + Util.TABLE_NAME + "(" +
                Util.ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                Util.TYPE + " TEXT," +
                Util.NAME + " TEXT," +
                Util.PHONE + " TEXT," +
                Util.DESCRIPTION + " TEXT," +
                Util.TIME_STAMP + " TEXT," +
                Util.LOCATION + " TEXT," +
                Util.CATEGORY + " TEXT," +
                Util.IMAGE_URL + " TEXT)";
        db.execSQL(CREATE_POSTS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }

    public long insertPost(Post post) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(Util.TYPE, post.getType());
        contentValues.put(Util.NAME, post.getName());
        contentValues.put(Util.PHONE, post.getPhone());
        contentValues.put(Util.DESCRIPTION, post.getDescription());
        contentValues.put(Util.TIME_STAMP, post.getTimeStamp());
        contentValues.put(Util.LOCATION, post.getLocation());
        contentValues.put(Util.CATEGORY, post.getCategory());
        contentValues.put(Util.IMAGE_URL, post.getImageURL());
        long newRowId = db.insert(Util.TABLE_NAME, null, contentValues);
        post.setId((int) newRowId);
        db.close();
        return newRowId;
    }

    public List<Post> filteredFetch(List<String> filters) {
        String[] arrFilters = filters.toArray(new String[0]);
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor;
        if (filters.isEmpty()) {
            cursor = db.query(Util.TABLE_NAME, null, null, null, null, null, null);
        }
        else {
            String placeholders = TextUtils.join(",", Collections.nCopies(filters.size(), "?"));
            String selection = "category IN (" + placeholders + ")";
            cursor = db.query(Util.TABLE_NAME, null, selection, arrFilters, null, null, null);
        }
        List<Post> postList = new ArrayList<>();
        int noOfRows = cursor.getCount();
        while(cursor.moveToNext()) {
            Post post = new Post(
                    cursor.getInt(cursor.getColumnIndexOrThrow(Util.ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(Util.TYPE)),
                    cursor.getString(cursor.getColumnIndexOrThrow(Util.NAME)),
                    cursor.getString(cursor.getColumnIndexOrThrow(Util.PHONE)),
                    cursor.getString(cursor.getColumnIndexOrThrow(Util.DESCRIPTION)),
                    cursor.getString(cursor.getColumnIndexOrThrow(Util.TIME_STAMP)),
                    cursor.getString(cursor.getColumnIndexOrThrow(Util.LOCATION)),
                    cursor.getString(cursor.getColumnIndexOrThrow(Util.CATEGORY)),
                    cursor.getString(cursor.getColumnIndexOrThrow(Util.IMAGE_URL))
            );
            postList.add(post);
        }
        if (noOfRows > 0) {
            return postList;
        }
        else {
            return null;
        }
    }

    public void deletePost(Post post) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(Util.TABLE_NAME, "id = ?", new String[]{String.valueOf(post.getId())});
        db.close();
    }
}
