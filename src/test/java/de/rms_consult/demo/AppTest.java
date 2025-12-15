package de.rms_consult.demo;

import de.rms_consult.feature.HelloService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class AppTest {

    @Autowired
    HelloService helloService;

    @Test
    void contextLoads_andBeanIsReachable() {
        assertThat(helloService).isNotNull();
        assertThat(helloService.message()).isEqualTo("Hello");
    }
}
