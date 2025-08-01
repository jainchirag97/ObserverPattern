package com.observer.pattern.channel;

import com.observer.pattern.subscriber.ISubscriber;
import java.util.ArrayList;
import java.util.List;

public class Channel implements IChannel {

    List<ISubscriber> subscribers;
    String name, latestVideo;

    public Channel(String name) {
        subscribers = new ArrayList<>();
        this.name = name;
    }

    @Override
    public void addSubscriber(ISubscriber observer) {
        subscribers.add(observer);
    }

    @Override
    public void removeSubscriber(ISubscriber observer) {
        subscribers.remove(observer);
    }

    @Override
    public void notifySubscriber() {
        for (ISubscriber subscriber : subscribers) {
            subscriber.update();
        }
    }

    public void uploadVideo(String video){
        latestVideo = video;
        System.out.println("Video uploaded: " + latestVideo);
        notifySubscriber();
    }

    public String getVideo(){
        return "Checkout our new Video : " + latestVideo + " on channel " + name;
    }
}
