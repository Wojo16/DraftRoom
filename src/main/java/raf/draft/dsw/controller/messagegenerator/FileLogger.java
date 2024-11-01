package raf.draft.dsw.controller.messagegenerator;

import raf.draft.dsw.model.messages.Message;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileLogger implements Logger{
   private static final String filepath = "src/main/resources/log.txt";
    @Override
    public void log(Message message) {
        BufferedWriter bw = null;
        try {
            bw = new BufferedWriter(new FileWriter(filepath, true));
            bw.write(message.toString());
            bw.newLine();
        } catch (IOException e) {
            System.err.println("Greška prilikom pisanja u fajl: " + e.getMessage());
        }
    }

    @Override
    public void update(Message message) {
        log(message);
    }
}
