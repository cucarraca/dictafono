package com.dictafono;

import android.content.Context;
import android.graphics.Color;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.widget.EditText;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class SpellChecker {
    private Context context;
    private Set<String> commonWords;

    public SpellChecker(Context context) {
        this.context = context;
        initializeCommonWords();
    }

    private void initializeCommonWords() {
        String[] words = {
            "el", "la", "de", "que", "y", "es", "en", "un", "una", "se", "no", 
            "casa", "tiempo", "vida", "día", "mundo", "trabajo", "año", "agua",
            "bien", "mal", "grande", "pequeño", "bueno", "malo", "todo", "nada"
        };
        commonWords = new HashSet<>(Arrays.asList(words));
    }

    public void checkTextInRealTime(EditText editText) {
        // Verificación básica en tiempo real
    }

    public void checkSpelling(EditText editText) {
        String text = editText.getText().toString();
        if (text.trim().isEmpty()) return;

        String[] words = text.split("\\s+");
        SpannableString spannableString = new SpannableString(text);
        
        int currentIndex = 0;
        for (String word : words) {
            String cleanWord = word.toLowerCase().replaceAll("[^a-z]", "");
            
            if (!cleanWord.isEmpty() && !isWordCorrect(cleanWord)) {
                int startIndex = text.indexOf(word, currentIndex);
                if (startIndex >= 0) {
                    spannableString.setSpan(
                        new BackgroundColorSpan(Color.YELLOW), 
                        startIndex, 
                        startIndex + word.length(), 
                        Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
                    );
                }
            }
            currentIndex = text.indexOf(word, currentIndex) + word.length();
        }
        
        editText.setText(spannableString);
        editText.setSelection(spannableString.length());
    }

    private boolean isWordCorrect(String word) {
        return commonWords.contains(word.toLowerCase()) || word.length() <= 2;
    }
}
