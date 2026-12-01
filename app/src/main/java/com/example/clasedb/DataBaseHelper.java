package com.example.clasedb;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

public class DataBaseHelper {

    private static final String DB_NAME="claseitsa.db";

    private Context context;
    public DataBaseHelper(Context context){
        this.context=context;

    }
    public void copiarBaseDatos(){
        File destino=context.getDatabasePath(DB_NAME);
        if(destino.exists()){
            return;
        }

        File carpeta =destino.getParentFile();
        if(carpeta!=null&&!carpeta.exists()){
            carpeta.mkdir();
        }
        try {
            InputStream entrada=context.getAssets().open(DB_NAME);
            OutputStream salida=new FileOutputStream(destino);
            byte[]buffer=new byte[4096];
            int bytes;
            while((bytes=entrada.read(buffer))!=1){
                salida.write(buffer,0,bytes);
            }
            salida.flush();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public SQLiteDatabase abrirBaseDatos(){
        copiarBaseDatos();
        File archivo=context.getDatabasePath(DB_NAME);

        return SQLiteDatabase.openDatabase(archivo.getAbsolutePath(),
                null,SQLiteDatabase.OPEN_READONLY);
    }
}
