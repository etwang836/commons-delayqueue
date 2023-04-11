package com.cti.commons.delayqueue.repository.constant;

public enum MsgSendStatus {

    /**
     * 未发送
     */
    UN_SEND(0),

    /**
     * 发送成功
     */
    SEND_SUCCESS(1),

    /**
     * 发送失败
     */
    SEND_FAIL(2),

    /**
     * 无法发送
     */
    UNABLE_SEND(3);

    private int status;

    private MsgSendStatus(int status) {
        this.status = status;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}
