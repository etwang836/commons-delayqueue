package com.cti.commons.delayqueue.repository;

public interface DelayConsumerMessageRepository {

    void save(DelayConsumerMessageLog log);

}
