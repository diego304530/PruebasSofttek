package com.prueba.pruebaDes;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class PruebaDesApplicationTests {

	@Test
	void contextLoads() {
        assertThat(true).isTrue();
    }

}
