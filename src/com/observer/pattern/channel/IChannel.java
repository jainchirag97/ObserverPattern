package com.observer.pattern.channel;

import com.observer.pattern.subscriber.ISubscriber;

public interface IChannel {

    void addSubscriber(ISubscriber observer);

    void removeSubscriber(ISubscriber observer);

    void notifySubscriber();
}
