package raf.draft.dsw.controller.messagegenerator;

import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.model.messages.Message;
import raf.draft.dsw.model.nodes.DraftNode;

import java.sql.SQLOutput;

public class ConsoleLogger implements Logger
{

    @Override
    public void log(Message message) {
        System.out.println(message.toString());
    }

    @Override
    public void update(String message, DraftNode draftNode) {

    }

    @Override
    public void update(Message message) {
      log(message);
    }

    @Override
    public void update(Object value) {

    }
}
