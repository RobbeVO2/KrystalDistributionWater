package be.kdg.mf.water.rabbitmq.config;


import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQTopology {





    @Bean
    TopicExchange demoExchange() {
        return new TopicExchange("demo-exchange");
    }

    @Bean
    Queue demoHelloQueue() {
        return new Queue("demo-hello-queue");
    }

    @Bean
    Queue demoSomethingQueue() {
        return new Queue("demo-something-queue");
    }

    @Bean
    public Binding topicHelloBinding(TopicExchange demoExchange, Queue demoHelloQueue) {
        return BindingBuilder.bind(demoHelloQueue).to(demoExchange).with("say.hello.*");
    }

    @Bean
    public Binding topicSomethingBinding(TopicExchange demoExchange, Queue demoSomethingQueue) {
        return BindingBuilder.bind(demoSomethingQueue).to(demoExchange).with("say.something.*");
    }


}
