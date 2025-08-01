package com.observer.pattern;

import com.observer.pattern.channel.Channel;
import com.observer.pattern.subscriber.ISubscriber;
import com.observer.pattern.subscriber.Subscriber;

public class SubscriberChannelApplication {

    public static void main(String[] args) {
        Channel channel = new Channel("Tech Insights");

        ISubscriber subscriber1 = new Subscriber("John Doe", channel);
        ISubscriber subscriber2 = new Subscriber("Sashi Anne", channel);

        channel.addSubscriber(subscriber1);
        channel.addSubscriber(subscriber2);

        channel.uploadVideo("Understanding Observer Pattern in Java");

        channel.removeSubscriber(subscriber1);

        channel.uploadVideo("Advanced Observer Pattern Techniques");
    }
}
