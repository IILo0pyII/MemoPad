package com.example.memopad;

import com.example.memopad.dao.DAOFactory;
import com.example.memopad.dao.MemoDAO;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    EditText memoInput;
    Button addButton;
    RecyclerView memoRecyclerView;

    MemoDAO memoDAO;
    MemoAdapter adapter;
    List<Memo> memoList;

    Button deleteButton;

    private final MemoPadItemClickHandler itemClick = new MemoPadItemClickHandler();

    private Integer selectedMemoId = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        memoInput = findViewById(R.id.memoInput);
        addButton = findViewById(R.id.addButton);
        memoRecyclerView = findViewById(R.id.memoRecyclerView);
        memoList = new ArrayList<>();
        deleteButton = findViewById(R.id.deleteButton);

        DAOFactory factory = new DAOFactory(this);
        memoDAO = factory.getMemoDao();

        adapter = new MemoAdapter(this, memoList);
        memoRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        memoRecyclerView.setAdapter(adapter);

        loadMemos();

        addButton.setOnClickListener(v -> {
            String memoText = memoInput.getText().toString().trim();

            if (!memoText.isEmpty()) {
                memoDAO.create(new Memo(0, memoText));

                memoInput.setText("");

                loadMemos();
            }
        });

        deleteButton.setOnClickListener(v -> {
            if (selectedMemoId != null) {
                memoDAO.delete(selectedMemoId);

                selectedMemoId = null;

                loadMemos();

                Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Select a memo before deleting", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadMemos() {
        List<Memo> newMemos = memoDAO.list();

        adapter.setMemoList(newMemos);
    }

    public MemoPadItemClickHandler getItemClick() {
        return itemClick;
    }

    private class MemoPadItemClickHandler implements View.OnClickListener {

        @Override
        public void onClick(View v) {
            int position = memoRecyclerView.getChildLayoutPosition(v);
            MemoAdapter adapter = (MemoAdapter) memoRecyclerView.getAdapter();

            if (adapter != null) {
                Memo memo = adapter.getItem(position);
                selectedMemoId = memo.getId();
                Toast.makeText(MainActivity.this, String.valueOf(selectedMemoId), Toast.LENGTH_SHORT).show();
            }
        }
    }

}