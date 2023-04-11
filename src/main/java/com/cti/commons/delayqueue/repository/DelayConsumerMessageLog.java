package com.cti.commons.delayqueue.repository;

import java.io.Serializable;
import java.time.Duration;
import java.util.Date;

import org.springframework.data.mongodb.core.mapping.Document;

import com.cti.commons.delayqueue.repository.constant.AbstractMessageLog;
import com.cti.commons.delayqueue.repository.constant.MsgReveiceStatus;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author et.wang
 * @description: 接收消息日志
 * @date 2022/11/15 14:34
 */
@Data
@Document
@NoArgsConstructor
public class DelayConsumerMessageLog extends AbstractMessageLog implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer failTimes = 0;

    private Long expiryDays = 3L;

    public DelayConsumerMessageLog(String id, String topic, String message, String businessId) {
        this.messageId = id;
        this.topic = topic;
        this.content = message;
        this.businessId = businessId;
        this.status = MsgReveiceStatus.PROCESS.getStatus();
        this.createdTime = DateUtil.formatDateTime(new Date());
        this.updatedTime = DateUtil.formatDateTime(new Date());
        this.expiryTime = new Date(System.currentTimeMillis() + Duration.ofDays(expiryDays).toMillis());
    }

    public DelayConsumerMessageLog(String message) {
        this.messageId = IdUtil.getSnowflakeNextIdStr();
        this.content = message;
        this.status = MsgReveiceStatus.PROCESS.getStatus();
        this.createdTime = DateUtil.formatDateTime(new Date());
        this.updatedTime = DateUtil.formatDateTime(new Date());
    }

    @Override
    public void success() {
        this.status = MsgReveiceStatus.SUCCESS.getStatus();
    }

    @Override
    public void fail() {
        this.status = MsgReveiceStatus.FAIL.getStatus();
    }

}
