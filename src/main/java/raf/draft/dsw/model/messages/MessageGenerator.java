package raf.draft.dsw.model.messages;

import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;

import java.util.ArrayList;
import java.util.List;

public class MessageGenerator implements IPublisher {
    private final List<ISubscriber> subscribers;

    public MessageGenerator() {
        subscribers = new ArrayList<>();
    }

    public void generateError(String errorCode) {
        String content;
        String type = "";
        switch (errorCode) {
            case "NODE_CANNOT_BE_DELETED":
                content = "ProjectExplorer ne može biti obrisan.";
                type= "GRESKA";
                break;case "select node":
                content = "Selektujte sobu koju zelite sacuvati kao sablon";
                type= "GRESKA";
                break;
            case "NAME_CANNOT_BE_EMPTY":
                content = "Ime ne može biti prazno.";
                type= "GRESKA";
                break;

                case "FILE_NOT_FOUND":
                content = "Datoteka nije pronađena.";
                    type= "GRESKA";
                break;
            case "SAVE_FAILED":
                content = "Neuspeh pri čuvanju.";
                type= "GRESKA";
                break;
            case "UNAUTHORIZED_ACCESS":
                content = "Nemate pravo pristupa ovom resursu.";
                type= "GRESKA";
                break;
            case "PROJECTEXPLORER_WRONG_ADD":
                content= "Project Explorer ne moze da ima Building ili Room";
                type= "GRESKA";
                break;
            case "CANTADDPROJECTINPROJECT":
                content= "Ne mozete dodati projekat u projekat";
                type= "GRESKA";
                break;
            case "CANTADDBUILDINGINBUILDING":
                content= "Ne mozete dodati building u building";
                type= "GRESKA";
                break;
                case "CANTADDROOMINROOM":
                content= "Ne mozete dodati sobu u sobu";
                    type= "GRESKA";
                break;
            case "BUILDING_WRONG_ADD":
                content= "Building ne moze da ima Projekat";
                break;
            case "ROOMISLEAF":
                content= "Room ne moze imati decu";
                type= "GRESKA";
                break;

            case "SELECTNODE":
                content= "Selektujte cvor";
                type= "GRESKA";
                break;
            case "AUTOR_ONLY_FOR_PROJECT":
                content= "Autor moze biti dodat samo za projekat";
                type= "GRESKA";
                break;
            case "sekuseelementi":
                content= "Ne mozete staviti element na element";
                type= "GRESKA";
                break;
            case "greskasoba":
                content= "Nisu unete dimenzije sobe";
                type= "GRESKA";
                break;
            case "addstategreska":
                content= "Nisu unete dimenzije elementa";
                type= "GRESKA";
                break;
            case "Selectujte jedan element":
                content= "Selektujte jedan element";
                type= "GRESKA";
                break;
            case "Elementonelement":
                content= "Ne mozete dodati element preko elementa";
                type= "GRESKA";
                break;
            case "Elementnotinroom":
                content= "Ne mozete dodati element van sobe";
                type= "GRESKA";
                break;
            default:
                content = "Nepoznata greška.";
                type= "GRESKA";

        }

        Message message = new Message(content, type);
        notifySubscribers(message);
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
    public void notifySubscribers(Object value) {
        if(value instanceof Message) {
            for (ISubscriber subscriber : subscribers) {
                subscriber.update(((Message) value).getSadrzaj());
            }
        }
    }
}
