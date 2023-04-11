package com.cti.commons.delayqueue.repository.constant;

import java.util.Date;

import org.springframework.data.mongodb.core.index.Indexed;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Data;

/**
 * @author et.wang
 * @description:
 * @date 2022/11/15 16:06
 */
@Data
public abstract class AbstractMessageLog {

    protected String id;

    /**
     * 消息ID
     */
    protected String messageId;

    /**
     * 消息内容
     */
    protected String content;

    /**
     * 0 未发送  1 成功  -1 失败
     */
    protected Integer status;

    /**
     * 主题
     */
    protected String topic;

    /**
     * 发送异常信息
     */
    protected String exception;

    /**
     * 业务ID
     */
    protected String businessId;

    /**
     * 创建时间
     */
    protected String createdTime;

    /**
     * 更新时间
     */
    protected String updatedTime;

    /**
     * 过期时间
     */
    @JsonIgnore
    @Indexed(background = true, sparse = true, expireAfterSeconds = 1)
    protected Date expiryTime;

    public abstract void success();

    public abstract void fail();

}
