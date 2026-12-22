package com.example.simple_service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;
import org.springframework.test.context.ActiveProfiles;

import javax.sql.DataSource;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Uygulama bağlamı (ApplicationContext) testi
 *
 * Testler, geliştiricinin application.properties'te seçtiği profilden bağımsız
 * olarak her zaman gömülü H2 veritabanı ile çalışır (@ActiveProfiles).
 */
@SpringBootTest
@ActiveProfiles("h2")
class SimpleServiceApplicationTests {

	@Autowired
	private Environment environment;

	@Autowired
	private DataSource dataSource;

	@Test
	void contextLoadsWithEmbeddedH2() throws Exception {
		assertThat(environment.getActiveProfiles()).containsExactly("h2");

		try (var connection = dataSource.getConnection()) {
			assertThat(connection.getMetaData().getDatabaseProductName()).isEqualTo("H2");
		}
	}
}
