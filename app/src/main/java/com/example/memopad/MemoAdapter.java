package com.example.memopad;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
public class MemoAdapter extends RecyclerView.Adapter<MemoAdapter.MemoViewHolder>{
    private List<Memo> memoList;

    public MemoAdapter(MainActivity activity, List<Memo> memoList) {
        this.memoList = memoList;
        this.activity = activity;
    }

    public void setMemoList(List<Memo> memoList) {
        this.memoList = memoList;
        notifyDataSetChanged();
    }

    private final MainActivity activity;

    @NonNull
    @Override
    public MemoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.memo_item, parent, false);

        view.setOnClickListener(activity.getItemClick());

        return new MemoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MemoViewHolder holder, int position) {
        Memo memo = memoList.get(position);
        holder.memoText.setText(memo.getMemo());
    }

    @Override
    public int getItemCount() {
        return memoList.size();
    }

    public static class MemoViewHolder extends RecyclerView.ViewHolder {
        TextView memoText;

        public MemoViewHolder(@NonNull View itemView) {
            super(itemView);

            memoText = itemView.findViewById(R.id.memoText);
        }
    }

    public Memo getItem(int position) {
        return memoList.get(position);
    }

}
