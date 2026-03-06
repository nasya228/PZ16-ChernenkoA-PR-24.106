package com.example.pz16_chernenkoa_pr_24106;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText edText; // Поле для ввода текста
    private TextView textView; // Поле для отображения текста
    private static final String SAVED_TEXT_KEY = "saved_text"; // Ключ для сохранения
    private SharedPreferences sharedPref; // Объект для работы с Preferences
    //private - доступ только внутри класса
    //static final - константа (неизменяемое значение)
    //SharedPreferences - объект для чтения/записи данных

    @SuppressLint("MissingInflatedId") // Подавляет предупреждение о ID
    @Override // Переопределяем метод родителя
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState); // Вызываем родительский метод
        setContentView(R.layout.activity_main); // Загружаем макет

        // Находим элементы по ID из XML
        edText = findViewById(R.id.etText);
        textView = findViewById(R.id.tvDisplay);
        Button btnSave = findViewById(R.id.btnSave);
        Button btnLoad = findViewById(R.id.btnLoad);

        // Устанавливаем обработчики нажатий
        btnSave.setOnClickListener(this);
        btnLoad.setOnClickListener(this);

        // Получаем доступ к SharedPreferences
        sharedPref = getSharedPreferences("MyAppPreferences", MODE_PRIVATE);

        // Загружаем сохраненный текст при запуске
        loadSavedText();
    }

    @Override
    public void onClick(View v) { // v - кнопка, на которую нажали
        int id = v.getId(); // Получаем ID нажатой кнопки
        if (id == R.id.btnSave) { // Если нажали Save
            saveTextToPreferences(); // Сохраняем текст
        } else if (id == R.id.btnLoad) { // Если нажали Load
            loadSavedText(); // Загружаем текст
        }
    }

    @SuppressLint("ApplySharedPref") // Подавляет предупреждение
    private void saveTextToPreferences() {
        String userInput = edText.getText().toString(); // Получаем текст из поля ввода
        SharedPreferences.Editor editor = sharedPref.edit(); // Получаем редактор для изменения данных
        editor.putString(SAVED_TEXT_KEY, userInput);  // Сохраняем текст под ключом SAVED_TEXT_KEY
        editor.commit(); // Сохраняем изменения
        Toast.makeText(this, "Сохранено", Toast.LENGTH_SHORT).show();  // Показываем всплывающее сообщение
    }

    private void loadSavedText() {
        String savedText = sharedPref.getString(SAVED_TEXT_KEY, "Пусто"); // Читаем сохраненный текст по ключу, если нет - возвращаем "Пусто"
        textView.setText(savedText);  // Устанавливаем текст в TextView
        Toast.makeText(this, "Загружено", Toast.LENGTH_SHORT).show();  // Показываем всплывающее сообщение
    }
}