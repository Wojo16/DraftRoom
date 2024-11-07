package raf.draft.dsw.controller.messagegenerator;

import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.model.messages.Message;

import java.util.ArrayList;
import java.util.List;

public class MessageGenerator implements IPublisher {
    private  List<ISubscriber> subscribers;

    public MessageGenerator() {
        subscribers = new ArrayList<>();
    }

    public void generateError(String errorCode) {
        String content;
        switch (errorCode) {
            case "NODE_CANNOT_BE_DELETED":
                content = "ProjectExplorer ne može biti obrisan.";
                break;
            case "NAME_CANNOT_BE_EMPTY":
                content = "Ime ne može biti prazno.";
                break;

                case "FILE_NOT_FOUND":
                content = "Datoteka nije pronađena.";
                break;
            case "SAVE_FAILED":
                content = "Neuspeh pri čuvanju.";
                break;
            case "UNAUTHORIZED_ACCESS":
                content = "Nemate pravo pristupa ovom resursu.";
                break;
            case "PROJECTEXPLORER_WRONG_ADD":
                content= "Project Explorer ne moze da ima Building ili Room";
                break;
            default:
                content = "Nepoznata greška.";

        }

        Message message = new Message(content, "GREŠKA");
        notifySubscribers(message);
        System.out.println(errorCode);
    }


    @Override
    public void registerSubscriber(ISubscriber Isubscriber) {
       subscribers.add(Isubscriber);

    }

    @Override
    public void removeSubscriber(ISubscriber Isubscriber) {
       subscribers.remove(Isubscriber);
    }

    @Override
    public void notifySubscribers(Message message) {
        if(subscribers.isEmpty()) System.out.println("prazan");
        for (ISubscriber subscriber : subscribers) {
            System.out.println(subscriber.toString());
            subscriber.update(message);
        }
    }
}
