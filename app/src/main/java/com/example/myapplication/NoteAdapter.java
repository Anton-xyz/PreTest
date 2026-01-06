package com.example.myapplication;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.ViewHolder> {

    Context context;
    ArrayList<Note> notes;

    public NoteAdapter(Context context, ArrayList<Note> notes) {
        this.context = context;
        this.notes = notes;
    }

    class ViewHolder extends RecyclerView.ViewHolder {

        TextView title, content;

        ViewHolder(View itemView) {
            super(itemView);

            title = itemView.findViewById(R.id.tvNoteTitle);
            content = itemView.findViewById(R.id.tvNoteContent);

            // KLIK → EDIT
            itemView.setOnClickListener(v -> {
                Intent intent = new Intent(context, AddNoteActivity.class);
                intent.putExtra("title", notes.get(getAdapterPosition()).title);
                intent.putExtra("content", notes.get(getAdapterPosition()).content);
                intent.putExtra("position", getAdapterPosition());
                ((MainActivity) context).startActivityForResult(intent, 2);
            });

            // LONG CLICK → HAPUS
            itemView.setOnLongClickListener(v -> {
                new AlertDialog.Builder(context)
                        .setTitle("Hapus Catatan")
                        .setMessage("Yakin ingin menghapus catatan ini?")
                        .setPositiveButton("Hapus", (d, w) -> {
                            notes.remove(getAdapterPosition());
                            notifyDataSetChanged();
                        })
                        .setNegativeButton("Batal", null)
                        .show();
                return true;
            });
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_note, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        holder.title.setText(notes.get(position).title);
        holder.content.setText(notes.get(position).content);
    }

    @Override
    public int getItemCount() {
        return notes.size();
    }
}
