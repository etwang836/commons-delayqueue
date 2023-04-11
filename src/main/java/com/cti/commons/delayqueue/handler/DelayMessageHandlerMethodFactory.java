package com.cti.commons.delayqueue.handler;

import java.lang.reflect.Method;

import org.springframework.web.method.support.InvocableHandlerMethod;

/**
 * 方法处理
 * @author et.wang
 */
public interface DelayMessageHandlerMethodFactory {

    /**
     * 生成可执行的方法
     * @param bean
     * @param method
     * @return
     */
    InvocableHandlerMethod createInvocableHandlerMethod(Object bean, Method method);


}
