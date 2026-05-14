package com.example.vocabularyapp;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

import kr.ac.kopo.midtermexam.R;

public class MainActivity extends AppCompatActivity {

    EditText editWord, editMeaning;
    Button btnSave;
    ListView listView;

    ArrayList<String> wordList;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editWord = findViewById(R.id.editWord);
        editMeaning = findViewById(R.id.editMeaning);
        btnSave = findViewById(R.id.btnSave);
        listView = findViewById(R.id.listView);

        wordList = new ArrayList<>();

        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                wordList);

        listView.setAdapter(adapter);

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String word = editWord.getText().toString();
                String meaning = editMeaning.getText().toString();

                if(word.isEmpty() || meaning.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "내용을 입력하세요",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                wordList.add(word + " : " + meaning);
                adapter.notifyDataSetChanged();

                editWord.setText("");
                editMeaning.setText("");
            }
        });

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent,
                                    View view,
                                    int position,
                                    long id) {

                wordList.remove(position);
                adapter.notifyDataSetChanged();

                Toast.makeText(MainActivity.this,
                        "삭제되었습니다",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}