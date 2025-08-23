package com.dictafono;

import android.content.Context;
import android.widget.Toast;
import java.io.File;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class FileManager {
    private Context context;

    public FileManager(Context context) {
        this.context = context;
    }

    public boolean saveTextToFile(String text) {
        try {
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
            String fileName = "dictafono_" + timestamp + ".txt";
            
            File file = new File(context.getFilesDir(), fileName);
            FileWriter writer = new FileWriter(file);
            writer.write(text);
            writer.close();
            
            Toast.makeText(context, "Guardado: " + fileName, Toast.LENGTH_SHORT).show();
            return true;
        } catch (Exception e) {
            Toast.makeText(context, "Error al guardar", Toast.LENGTH_SHORT).show();
            return false;
        }
    }
}
