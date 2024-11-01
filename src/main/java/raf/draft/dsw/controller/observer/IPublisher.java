package raf.draft.dsw.controller.observer;

import raf.draft.dsw.model.messages.Message;

import java.util.Observer;
import java.util.concurrent.Flow;

public interface IPublisher {
    void registerSubscriber(ISubscriber Isubscriber);
    void removeSubscriber(ISubscriber Isubscriber);
    void notifySubscribers(Message message);
}
