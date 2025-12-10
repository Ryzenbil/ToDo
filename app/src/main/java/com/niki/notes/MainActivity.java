package com.niki.notes;

import static android.content.ContentValues.TAG;

import static java.lang.Integer.getInteger;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerViewNotes;
    private NotesSQLHelper notesSQLHelper;

    private List<Note> notes;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        recyclerViewNotes = findViewById(R.id.recycleViewNotes);
        notes = new ArrayList<>();
        notesSQLHelper = new NotesSQLHelper(this);
        SQLiteDatabase readableDatabase = notesSQLHelper.getReadableDatabase();
        Cursor cursor = readableDatabase.query(NotesContract.NotesEntry.TABLE_NAME, null,
                null, null, null, null, null);
        while (cursor.moveToNext()){
            int id = cursor.getInt(cursor.getColumnIndexOrThrow(NotesContract.NotesEntry._ID));
            String title = cursor.getString(cursor.getColumnIndexOrThrow(NotesContract.NotesEntry.COLUMN_TITLE));
            String description = cursor.getString(cursor.getColumnIndexOrThrow(NotesContract.NotesEntry.COLUMN_DESCRIPTION));
            String dayOfWeek = cursor.getString(cursor.getColumnIndexOrThrow(NotesContract.NotesEntry.COLUMN_DAY_OF_WEEK));
            int priority = cursor.getInt(cursor.getColumnIndexOrThrow(NotesContract.NotesEntry.COLUMN_PRIORITY));
            notes.add(new Note(id, title, priority, dayOfWeek, description));
        }
        cursor.close();
        recyclerViewNotes.setLayoutManager(new LinearLayoutManager(this));
        NotesAdapter notesAdapter = new NotesAdapter(notes);
        recyclerViewNotes.setAdapter(notesAdapter);
        readableDatabase.close();
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT|ItemTouchHelper.RIGHT) {
            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
                return false;
            }
            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                SQLiteDatabase writableDatabase = notesSQLHelper.getWritableDatabase();
                String where = NotesContract.NotesEntry._ID + " = ?";
                String[] args = new String[]{Integer.toString(notes.get(viewHolder.getAdapterPosition()).getId())};
                writableDatabase.delete(NotesContract.NotesEntry.TABLE_NAME,where,args);
                notes.remove(viewHolder.getAdapterPosition());
                notesAdapter.notifyDataSetChanged();
            }
        });
        itemTouchHelper.attachToRecyclerView(recyclerViewNotes);
        notesSQLHelper.close();
    }

    @Override
    protected void onDestroy() {
        notesSQLHelper.close();
        super.onDestroy();
    }

    public void addNew(View view) {
        Intent intent = new Intent(this, NewNote.class);
        startActivity(intent);
    }
}