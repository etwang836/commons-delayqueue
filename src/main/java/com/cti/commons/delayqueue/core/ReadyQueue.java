package com.cti.commons.delayqueue.core;

import org.redisson.api.RBlockingQueue;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * @author et.wang
 * @description: 存放可以消费的任务
 * @date 2022/10/27 19:36
 */
public class ReadyQueue {

    @Autowired
    private RedissonClient redissonClient;

    /**
     * 添加任务Id到准备队列
     *
     * @param topic
     * @param messageId
     */
    public void pushToReadyQueue(String topic, long messageId) {
        RBlockingQueue<Long> blockingQueue = redissonClient.getBlockingQueue(topic);
        blockingQueue.offer(messageId);
    }

    /**
     * 从准备队列中获取任务Id
     *
     * @param topic
     * @return messageId
     */
    public Long pollFormReadyQueue(String topic) {
        RBlockingQueue<Long> blockingQueue = redissonClient.getBlockingQueue(topic);
        return blockingQueue.poll();
    }

}
