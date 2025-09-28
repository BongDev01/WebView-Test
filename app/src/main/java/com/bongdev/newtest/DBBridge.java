package com.bongdev.newtest;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.webkit.JavascriptInterface;
import android.widget.Toast;

public class DBBridge {
    private Context context;
    private DatabaseHelper dbHelper;

    public DBBridge(Context context) {
        this.context = context;
        this.dbHelper = new DatabaseHelper(context);
    }

    @JavascriptInterface
    public void saveUser(String name, String email, String phone, String address, String state) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("email", email);
        values.put("phone", phone);
        values.put("address", address);
        values.put("state", state);

        long result = db.insert("users", null, values);
        db.close();

        if (result != -1) {
            Toast.makeText(context, "User saved!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(context, "Failed to save user!", Toast.LENGTH_SHORT).show();
        }
    }

    @JavascriptInterface
    public String getUsers() {
        StringBuilder builder = new StringBuilder();
        var cursor = dbHelper.getAllUsers();
        if (cursor.moveToFirst()) {
            do {
                builder.append(cursor.getString(cursor.getColumnIndexOrThrow("name")))
                        .append(" | ")
                        .append(cursor.getString(cursor.getColumnIndexOrThrow("email")))
                        .append(" | ")
                        .append(cursor.getString(cursor.getColumnIndexOrThrow("phone")))
                        .append("\\n");
            } while (cursor.moveToNext());
        }
        cursor.close();
        return builder.toString();
    }
}
