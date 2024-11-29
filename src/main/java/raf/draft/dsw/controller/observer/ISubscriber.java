package raf.draft.dsw.controller.observer;

import raf.draft.dsw.model.messages.Message;
import raf.draft.dsw.model.nodes.DraftNode;

public interface ISubscriber {
    void update(String message, DraftNode draftNode);

    void update(Message message);

    void update(Object value);
}
