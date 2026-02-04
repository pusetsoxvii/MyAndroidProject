package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final String SPACE = " ";
    private static final String EMPTY_STRING = "";

    private EditText firstNameInput;
    private EditText lastNameInput;
    private TextView nameDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        setupWindowInsets();
        initializeViews();
        setupSubmitButton();
    }

    private void setupWindowInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (view, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void initializeViews() {
        firstNameInput = findViewById(R.id.editTextFirstName);
        lastNameInput = findViewById(R.id.editTextLastName);
        nameDisplay = findViewById(R.id.textViewDisplay);
    }

    private void setupSubmitButton() {
        Button submitButton = findViewById(R.id.buttonSubmit);
        submitButton.setOnClickListener(view -> handleSubmit());
    }

    private void handleSubmit() {
        String firstName = getInputText(firstNameInput);
        String lastName = getInputText(lastNameInput);

        if (isInputValid(firstName, lastName)) {
            String fullName = buildFullName(firstName, lastName);
            displayGreeting(fullName);
        } else {
            showValidationError();
        }
    }

    private String getInputText(EditText editText) {
        return editText.getText().toString().trim();
    }

    private boolean isInputValid(String firstName, String lastName) {
        return !firstName.isEmpty() || !lastName.isEmpty();
    }

    private String buildFullName(String firstName, String lastName) {
        StringBuilder fullName = new StringBuilder();
        
        if (!firstName.isEmpty()) {
            fullName.append(firstName);
        }
        
        if (!lastName.isEmpty()) {
            if (fullName.length() > 0) {
                fullName.append(SPACE);
            }
            fullName.append(lastName);
        }
        
        return fullName.toString();
    }

    private void displayGreeting(String fullName) {
        String greeting = getString(R.string.greeting_format, fullName);
        nameDisplay.setText(greeting);
    }

    private void showValidationError() {
        Toast.makeText(this, R.string.validation_error, Toast.LENGTH_SHORT).show();
    }
}