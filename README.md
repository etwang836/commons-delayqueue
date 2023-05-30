
## commons-delayqueue项目说明
> commons-delayqueue是一个延时队列组件，各服务引入即可开箱即用

![Alt text](延时队列架构.png)

### 说明：
延迟队列由4个部分组成：<br />
1. 这里是列表文本JobPool用来存放所有Job的元信息。<br />
2. 这里是列表文本DelayBucket是一组以时间为维度的有序队列，用来存放所有需要延迟的Job。<br />
3. Timer(xxljob实现)负责实时扫描各个Bucket，并将已到时的Job放入到对应的Ready Queue。<br />
4. ReadyQueue存放已经到执行时间的Job，以供消费程序消费。

### 引入依赖
* 项目pom.xml文件引入
```properties
<dependency>
    <groupId>com.cti.common</groupId>
    <artifactId>commons-delayqueue</artifactId>
    <version>${latest.version}</version>
</dependency>
```
### 启用延时队列
* 项目启动入口使用@EnableDelayQueue注解
```java
@EnableDelayQueue
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

}
```

### 发送延时消息
```java
@Autowired
DelayQueue delayQueue;

Resource resource = new Resource("123","测试资源", ResourceType.ROBOT);
//将Resource资源对象发送到test_topic队列，延时5秒执行。
DelayMessage delayMessage = new DelayMessage<Resource>("test_topic",resource,5);
delayQueue.push(delayMessage);
```
**<font color=red>注意：Resource类需要实现可序列化接口 <br>
public class Resource implements Serializable {}</font>**

### 消费延时消息

```java
@Component
public class TestCustomer {

    @DelayQueueListener("test_topic")
    public boolean testTopic(DelayMessage<Resource> message) {
        System.out.println(message);
        return true;
    }

    @DelayQueueListener("test_topic1")
    public boolean testTopic1(DelayMessage<String> message) {
        System.out.println(message);
        return true;
    }
 
    @DelayQueueListener("test_topic2")
    public boolean testTopic2(DelayMessage<Integer> message) {
        System.out.println(message);
        return true;
    }
    
}
```
### 日志查看
* 在本项目mongodb库上查看发送，接收日志
```mongodb
delaySendMessageLog 发送日志
delayConsumerMessageLog 消费日志
```
### xxljob配置
```yaml
需要在xxljob上配置定时任务

任务描述	        调度类型	    运行模式
扫描延时任务桶任务	FIX_RATE：1	BEAN：delayBucketHandler (JobHandler)
扫描延时队列任务	FIX_RATE：1	BEAN：delayQueueHandler (JobHandler)
```
### 项目目录结构
```
└── src
    └── main
        ├── java
        │   └── com
        │       └── cti
        │           └── commons
        │               └── delayqueue
        │                   ├── binding
        │                   ├── config
        │                   ├── core
        │                   │   └── mode
        │                   ├── handler
        │                   ├── listener
        │                   └── repository
        │                       ├── constant
        │                       └── impl
        └── resources
            └── META-INF
```
