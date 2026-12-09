package com.example.splearn.adapter.integration;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junitpioneer.jupiter.StdIo;
import org.junitpioneer.jupiter.StdOut;

import com.example.splearn.domain.Email;

class DummyEmailSenderTest {

	@Test
	@StdIo
	void dummyEmailSender(StdOut out) {
		DummyEmailSender dummyEmailSender = new DummyEmailSender();

		dummyEmailSender.send(new Email("naminsoo1020@naver.com"), "subject", "body");

		assertThat(out.capturedLines()[0])
			.isEqualTo("DummyEmailSender send email: Email[address=naminsoo1020@naver.com]");
	}
}