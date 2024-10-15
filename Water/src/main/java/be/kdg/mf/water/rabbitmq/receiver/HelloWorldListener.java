package be.kdg.mf.water.rabbitmq.receiver;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class HelloWorldListener {


    @RabbitListener(queues = "demo-hello-queue" )
    public void receiveHelloMessage(String message) {
        log.info("Received hello: {}", message);
    }

    @RabbitListener(queues = "demo-something-queue" )
    public void receiveSomethingMessage(String message) {
        log.info("Received something: {}", message);
    }

}
