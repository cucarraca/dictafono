package com.dictafono;

import android.Manifest;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.speech.RecognitionListener;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    
    private static final int REQUEST_AUDIO_PERMISSION = 100;
    private SpeechRecognizer speechRecognizer;
    private Intent speechRecognizerIntent;
    private boolean isListening = false;
    
    private Button btnPlay, btnStop, btnCopy, btnDelete, btnSave, btnSpellCheck;
    private EditText editTextTranscription;
    private TextView textViewStatus;
    private SpellChecker spellChecker;
    private FileManager fileManager;
    private Handler silenceHandler;
    private Runnable silenceRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        initializeViews();
        initializeSpeechRecognizer();
        setupListeners();
        checkAudioPermission();
    }

    private void initializeViews() {
        btnPlay = findViewById(R.id.btnPlay);
        btnStop = findViewById(R.id.btnStop);
        btnCopy = findViewById(R.id.btnCopy);
        btnDelete = findViewById(R.id.btnDelete);
        btnSave = findViewById(R.id.btnSave);
        btnSpellCheck = findViewById(R.id.btnSpellCheck);
        editTextTranscription = findViewById(R.id.editTextTranscription);
        textViewStatus = findViewById(R.id.textViewStatus);
        
        spellChecker = new SpellChecker(this);
        fileManager = new FileManager(this);
        
        updateStatus("🎤 Listo para escuchar", false);
    }

    private void initializeSpeechRecognizer() {
        speechRecognizer = SpeechRecognizer.createSpeechRecognizer(this);
        speechRecognizerIntent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        speechRecognizerIntent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, 
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        speechRecognizerIntent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "es-ES");
        speechRecognizerIntent.putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true);

        silenceHandler = new Handler();
        silenceRunnable = new Runnable() {
            @Override
            public void run() {
                if (isListening) {
                    stopListening();
                    updateStatus("⏹️ Detenido por silencio", false);
                }
            }
        };

        speechRecognizer.setRecognitionListener(new RecognitionListener() {
            @Override
            public void onReadyForSpeech(Bundle params) {
                updateStatus("👂 Escuchando...", true);
            }

            @Override
            public void onBeginningOfSpeech() {
                resetSilenceTimer();
            }

            @Override
            public void onRmsChanged(float rmsdB) {
                if (rmsdB > 2.0f) {
                    resetSilenceTimer();
                }
            }

            @Override
            public void onBufferReceived(byte[] buffer) {}

            @Override
            public void onEndOfSpeech() {
                updateStatus("⏸️ Procesando...", false);
            }

            @Override
            public void onError(int error) {
                String errorMsg = getErrorMessage(error);
                updateStatus("❌ Error: " + errorMsg, false);
                isListening = false;
                cancelSilenceTimer();
            }

            @Override
            public void onResults(Bundle results) {
                ArrayList<String> matches = results.getStringArrayList(
                        SpeechRecognizer.RESULTS_RECOGNITION);
                if (matches != null && !matches.isEmpty()) {
                    String bestMatch = matches.get(0);
                    editTextTranscription.append(bestMatch + " ");
                    updateStatus("✅ Texto agregado", false);
                }
                isListening = false;
                cancelSilenceTimer();
            }

            @Override
            public void onPartialResults(Bundle partialResults) {
                ArrayList<String> matches = partialResults.getStringArrayList(
                        SpeechRecognizer.RESULTS_RECOGNITION);
                if (matches != null && !matches.isEmpty()) {
                    resetSilenceTimer();
                }
            }

            @Override
            public void onEvent(int eventType, Bundle params) {}
        });
    }

    private void setupListeners() {
        btnPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startListening();
            }
        });
        
        btnStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stopListening();
            }
        });
        
        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyText();
            }
        });
        
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearText();
            }
        });
        
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveText();
            }
        });
        
        btnSpellCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkSpelling();
            }
        });
    }

    private void startListening() {
        if (!isListening && hasAudioPermission()) {
            isListening = true;
            speechRecognizer.startListening(speechRecognizerIntent);
            resetSilenceTimer();
            updateStatus("🔴 Escuchando...", true);
        }
    }

    private void stopListening() {
        if (isListening) {
            isListening = false;
            speechRecognizer.stopListening();
            cancelSilenceTimer();
            updateStatus("⏹️ Detenido", false);
        }
    }

    private void resetSilenceTimer() {
        cancelSilenceTimer();
        silenceHandler.postDelayed(silenceRunnable, 6000);
    }

    private void cancelSilenceTimer() {
        silenceHandler.removeCallbacks(silenceRunnable);
    }

    private void copyText() {
        String text = editTextTranscription.getText().toString();
        if (!text.isEmpty()) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("Transcripción", text);
            clipboard.setPrimaryClip(clip);
            updateStatus("📋 Texto copiado", false);
        }
    }

    private void clearText() {
        editTextTranscription.setText("");
        updateStatus("🗑️ Texto borrado", false);
    }

    private void saveText() {
        String text = editTextTranscription.getText().toString();
        if (!text.isEmpty()) {
            boolean saved = fileManager.saveTextToFile(text);
            updateStatus(saved ? "💾 Texto guardado" : "❌ Error al guardar", false);
        }
    }

    private void checkSpelling() {
        String text = editTextTranscription.getText().toString();
        if (!text.isEmpty()) {
            updateStatus("🔍 Revisando ortografía...", false);
            spellChecker.checkSpelling(editTextTranscription);
            updateStatus("✅ Revisión completada", false);
        }
    }

    private void updateStatus(String message, boolean isActive) {
        textViewStatus.setText(message);
        textViewStatus.setTextColor(getColor(isActive ? R.color.status_active : R.color.status_inactive));
    }

    private void checkAudioPermission() {
        if (!hasAudioPermission()) {
            ActivityCompat.requestPermissions(this, 
                    new String[]{Manifest.permission.RECORD_AUDIO}, REQUEST_AUDIO_PERMISSION);
        }
    }

    private boolean hasAudioPermission() {
        return ContextCompat.checkSelfPermission(this, 
                Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED;
    }

    private String getErrorMessage(int errorCode) {
        switch (errorCode) {
            case SpeechRecognizer.ERROR_AUDIO:
                return "Error de audio";
            case SpeechRecognizer.ERROR_CLIENT:
                return "Error del cliente";
            case SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS:
                return "Permisos insuficientes";
            case SpeechRecognizer.ERROR_NETWORK:
                return "Error de red";
            case SpeechRecognizer.ERROR_NO_MATCH:
                return "No se encontró coincidencia";
            case SpeechRecognizer.ERROR_RECOGNIZER_BUSY:
                return "Reconocedor ocupado";
            case SpeechRecognizer.ERROR_SERVER:
                return "Error del servidor";
            case SpeechRecognizer.ERROR_SPEECH_TIMEOUT:
                return "Tiempo de espera agotado";
            default:
                return "Error desconocido";
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (speechRecognizer != null) {
            speechRecognizer.destroy();
        }
        cancelSilenceTimer();
    }
}
