package com.example.memopad.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.memopad.Memo;

import java.util.ArrayList;
import java.util.List;

public class MemoDAO {
    private final DAOFactory daoFactory;

    public MemoDAO(DAOFactory daoFactory) {
        this.daoFactory = daoFactory;
    }

    public void create(Memo m) {
        SQLiteDatabase db = daoFactory.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("memo", m.getMemo());

        db.insert("memos", null, values);
    }

    public void delete(Integer id) {
        SQLiteDatabase db = daoFactory.getWritableDatabase();
        db.delete("memos", "_id = ?", new String[]{String.valueOf(id)});
    }

    public Memo find(int id) {
        SQLiteDatabase db = daoFactory.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT _id, memo FROM memos WHERE _id = ?", new String[]{String.valueOf(id)});

        Memo memo = null;
        if (cursor.moveToFirst()) {
            int memoId = cursor.getInt(0);
            String memoText = cursor.getString(1);

            memo = new Memo(memoId, memoText);
        }

        cursor.close();
        return memo;
    }

    public List<Memo> list() {
        List<Memo> memos = new ArrayList<>();

        SQLiteDatabase db = daoFactory.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT _id, memo FROM memos ORDER BY _id ASC", null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String memoText = cursor.getString(1);

                Memo memo = new Memo(id, memoText);
                memos.add(memo);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return memos;
    }
}
