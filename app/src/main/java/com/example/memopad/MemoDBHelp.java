package com.example.memopad;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import android.database.Cursor;

import java.util.ArrayList;
import java.util.List;

public class MemoDBHelp extends SQLiteOpenHelper{
    private static final String DATABASE_NAME = "memos.db";
    private static final int DATABASE_VERSION = 1;

    public MemoDBHelp(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE memos (" + "_id INTEGER PRIMARY KEY AUTOINCREMENT, " + "memo TEXT NOT NULL)";

        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVer, int newVer) {
        db.execSQL("DROP TABLE IF EXISTS memos");
        onCreate(db);
    }

    public void insertMemo(String memoText) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("memo", memoText);

        db.insert("memos", null, values);

        db.close();
    }

    public List<Memo> getAllMemos() {
        List<Memo> memoList = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM memos ORDER BY _id ASC", null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String memoText = cursor.getString(1);

                Memo memo = new Memo(id, memoText);
                memoList.add(memo);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return memoList;
    }
}
