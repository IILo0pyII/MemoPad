package com.example.memopad;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    EditText memoInput;
    Button addButton;
    RecyclerView memoRecyclerView;

    MemoDBHelp dbHelper;
    MemoAdapter adapter;
    List<Memo> memoList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        memoInput = findViewById(R.id.memoInput);
        addButton = findViewById(R.id.addButton);
        memoRecyclerView = findViewById(R.id.memoRecyclerView);
        memoList = new ArrayList<>();

        dbHelper = new MemoDBHelp(this);

        adapter = new MemoAdapter(memoList);
        memoRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        memoRecyclerView.setAdapter(adapter);

        loadMemos();

        addButton.setOnClickListener(v -> {
            String memoText = memoInput.getText().toString().trim();

            if (!memoText.isEmpty()) {
                dbHelper.insertMemo(memoText);

                memoInput.setText("");

                loadMemos();
            }
        });
    }

    private void loadMemos() {
        List<Memo> newMemos = dbHelper.getAllMemos();

        adapter.setMemoList(newMemos);
    }
}