package com.example.authapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Base64;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class DatabaseHelper extends SQLiteOpenHelper {

    public DatabaseHelper(Context context) {
        super(context, "auth.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "email TEXT NOT NULL UNIQUE, " +
                "salt TEXT NOT NULL, " +
                "hash TEXT NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        onCreate(db);
    }

    // false ken el email deja mawjoud
    public boolean register(String email, String password) {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);

        ContentValues values = new ContentValues();
        values.put("email", email);
        values.put("salt", Base64.encodeToString(salt, Base64.NO_WRAP));
        values.put("hash", hash(password, salt));

        return getWritableDatabase().insert("users", null, values) != -1;
    }

    public boolean login(String email, String password) {
        try (Cursor c = getReadableDatabase().rawQuery(
                "SELECT salt, hash FROM users WHERE email = ?",
                new String[]{email})) {
            if (!c.moveToFirst()) return false;
            byte[] salt = Base64.decode(c.getString(0), Base64.NO_WRAP);
            return MessageDigest.isEqual(
                    c.getString(1).getBytes(),
                    hash(password, salt).getBytes());
        }
    }

    private String hash(String password, byte[] salt) {
        try {
            PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 10000, 256);
            byte[] key = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1")
                    .generateSecret(spec).getEncoded();
            return Base64.encodeToString(key, Base64.NO_WRAP);
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
