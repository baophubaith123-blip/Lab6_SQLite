package com.example.lab6_sqlitedatabase;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText edtContent;
    private Button btnSave;
    private ListView lvNotes;

    private DatabaseHandler db;
    private List<Note> noteList;
    private ArrayAdapter<Note> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtContent = findViewById(R.id.edtContent);
        btnSave = findViewById(R.id.btnSave);
        lvNotes = findViewById(R.id.lvNotes);

        db = new DatabaseHandler(this);

        // Load dữ liệu lên ListView
        loadNotes();

        // Nút LƯU (Gọi hàm addNote)
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String content = edtContent.getText().toString().trim();
                if (!content.isEmpty()) {
                    db.addNote(new Note(content));
                    edtContent.setText(""); // Xóa trắng ô nhập
                    loadNotes(); // Cập nhật lại list
                    Toast.makeText(MainActivity.this, "Đã lưu thành công!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Vui lòng nhập nội dung!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // NHẤN GIỮ một dòng để XÓA (Gọi hàm deleteNote)
        lvNotes.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                Note selectedNote = noteList.get(position);
                db.deleteNote(selectedNote);
                loadNotes(); // Cập nhật lại list
                Toast.makeText(MainActivity.this, "Đã xóa ghi chú!", Toast.LENGTH_SHORT).show();
                return true;
            }
        });
    }

    // Hàm lấy tất cả ghi chú và hiển thị lên ListView (ĐÃ CẬP NHẬT ĐỂ ĐẸP HƠN)
    private void loadNotes() {
        noteList = db.getAllNotes();
        // Dùng ArrayAdapter nhưng customize lại view để hiển thị note_item.xml
        adapter = new ArrayAdapter<Note>(this, R.layout.note_item, noteList) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                // Nếu view chưa được tạo, inflate nó
                if (convertView == null) {
                    convertView = getLayoutInflater().inflate(R.layout.note_item, parent, false);
                }

                // Ánh xạ TextView trong note_item.xml
                TextView tvNoteContent = convertView.findViewById(R.id.tvNoteContent);

                // Lấy ghi chú tại vị trí này và gán nội dung
                Note currentNote = getItem(position);
                tvNoteContent.setText(currentNote.getContent());

                return convertView;
            }
        };
        lvNotes.setAdapter(adapter);
    }
}