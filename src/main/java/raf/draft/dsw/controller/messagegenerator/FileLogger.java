package raf.draft.dsw.controller.messagegenerator;

import raf.draft.dsw.model.messages.Message;
import raf.draft.dsw.model.nodes.DraftNode;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileLogger implements Logger{
   private static final String filepath = "src/main/resources/log.txt";
    @Override
    public void log(Object value){
        try (FileWriter fw = new FileWriter(filepath,true);){
            fw.write(value.toString());
            fw.write("\n");
        } catch (IOException e) {
            System.err.println("Greška prilikom pisanja u fajl: " + e.getMessage());
        }
    }


    @Override
    public void update(Object value) {
        log(value);
    }
}
