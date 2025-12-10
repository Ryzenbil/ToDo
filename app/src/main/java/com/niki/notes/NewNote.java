package com.niki.notes;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class NewNote extends AppCompatActivity {
    private EditText editTextTitle;
    private EditText editTextDescription;
    private Spinner spinnerDayOfWeek;
    private RadioGroup radioGroupPriority;

//    ВАЖНО ПРЯМ ЗАПОМНИЧТО НЕЛЬЗЯ ИНИЦИАЛИЗИРОВАТЬ ЗДЕСЬ ,ИНАЧЕ ВОЗНИКАЕТ ОШИБКА DATABASE IS LOCKED.А ЕЩЕ НЕ ЗАБЫВАЙ ЗАКРЫВАТЬ СОЕДИНЕНИЯ
    private NotesSQLHelper notesSQLHelper;

    private SQLiteDatabase sqLiteDatabase;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_new_note);
        editTextTitle = findViewById(R.id.editTextTitle);
        notesSQLHelper = new NotesSQLHelper(this);
        sqLiteDatabase = notesSQLHelper.getWritableDatabase();
        editTextDescription = findViewById(R.id.editTextDescription);
        spinnerDayOfWeek = findViewById(R.id.spinner);
        radioGroupPriority = findViewById(R.id.radioGroup);
    }

    public void addNewNote(View view){
        Intent intent = new Intent(this, MainActivity.class);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.VANILLA_ICE_CREAM) {
            if(!editTextTitle.getText().isEmpty() &&
                    !editTextDescription.getText().isEmpty() &&
                    radioGroupPriority.getCheckedRadioButtonId() != 0
            ){
                ContentValues contentValues = new ContentValues();
                contentValues.put(NotesContract.NotesEntry.COLUMN_TITLE, editTextTitle.getText().toString());
                contentValues.put(NotesContract.NotesEntry.COLUMN_DESCRIPTION, editTextDescription.getText().toString());
                contentValues.put(NotesContract.NotesEntry.COLUMN_DAY_OF_WEEK, spinnerDayOfWeek.getSelectedItem().toString());
                RadioButton radioButton = findViewById(radioGroupPriority.getCheckedRadioButtonId());
                contentValues.put(NotesContract.NotesEntry.COLUMN_PRIORITY, Integer.parseInt(radioButton.getText().toString()));
                sqLiteDatabase.insert(NotesContract.NotesEntry.TABLE_NAME,null, contentValues);
                startActivity(intent);
            }else{
                Toast toast = new Toast(this);
                toast.setText("ЗАПОЛНИТЕ ЗАМЕТКУ");
                toast.show();
            }
            sqLiteDatabase.close();
            notesSQLHelper.close();
        }
    }
}