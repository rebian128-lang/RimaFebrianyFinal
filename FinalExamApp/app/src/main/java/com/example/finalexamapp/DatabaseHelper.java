package com.example.finalexamapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    public DatabaseHelper(Context context) {
        super(context, "contacts.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE contacts (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT NOT NULL, " +
                "email TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS contacts");
        onCreate(db);
    }

    public void add(String name, String email) {
        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("email", email);
        getWritableDatabase().insert("contacts", null, cv);
    }

    public void update(long id, String name, String email) {
        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("email", email);
        getWritableDatabase().update("contacts", cv, "id = ?", new String[]{String.valueOf(id)});
    }

    public void delete(long id) {
        getWritableDatabase().delete("contacts", "id = ?", new String[]{String.valueOf(id)});
    }

    public List<Contact> getAll() {
        List<Contact> list = new ArrayList<>();
        try (Cursor c = getReadableDatabase().rawQuery(
                "SELECT id, name, email FROM contacts ORDER BY name", null)) {
            while (c.moveToNext()) {
                list.add(new Contact(c.getLong(0), c.getString(1), c.getString(2)));
            }
        }
        return list;
    }
}
