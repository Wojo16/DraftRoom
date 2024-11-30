package raf.draft.dsw.controller.messagegenerator;

import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.model.messages.Message;
import raf.draft.dsw.model.nodes.DraftNode;

import java.sql.SQLOutput;

public class ConsoleLogger implements Logger
{

    @Override
    public void log(Object value) {
        System.out.println(value.toString());
    }



    @Override
    public void update(Object value) {
         log(value);
    }
}
