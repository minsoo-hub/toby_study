package com.example.splearn.application.provided;

import static com.example.splearn.domain.MemberFixture.*;
import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import com.example.splearn.SplearnTestConfiguration;
import com.example.splearn.domain.DuplicateEmailException;
import com.example.splearn.domain.Member;
import com.example.splearn.domain.MemberRegisterRequest;
import com.example.splearn.domain.MemberStatus;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import jakarta.validation.ConstraintViolationException;

@Transactional
@SpringBootTest
@Import(SplearnTestConfiguration.class)
record MemberRegisterTest(MemberRegister memberRegister, EntityManager entityManager) {
	@Test
	void register() {
		Member member = memberRegister.register(createMemberRegisterRequest());

		assertThat(member.getId()).isNotNull();
		assertThat(member.getStatus()).isEqualTo(MemberStatus.PENDING);
	}

	@Test
	void duplicateEmailFail() {
		memberRegister.register(createMemberRegisterRequest());

		assertThatThrownBy(() -> memberRegister.register(createMemberRegisterRequest()))
			.isInstanceOf(DuplicateEmailException.class);
	}

	@Test
	void activate() {
		Member member = memberRegister.register(createMemberRegisterRequest());
		entityManager.flush();
		entityManager.clear();

		member = memberRegister.activate(member.getId());
		entityManager.flush();

		assertThat(member.getStatus()).isEqualTo(MemberStatus.ACTIVE);
	}

	@Test
	void memberRegisterRequestFail() {
		checkValidation(new MemberRegisterRequest("naminsoo1020@naver.com", "soo", "longlongsecret"));
		checkValidation(new MemberRegisterRequest("naminsoo1020@naver.com", "Minsoo____________________________", "longsecret"));
		checkValidation(new MemberRegisterRequest("naminsoo102.com", "Minsoo", "secret"));
	}

	private void checkValidation(MemberRegisterRequest invalid) {
		assertThatThrownBy(() -> memberRegister.register(invalid))
			.isInstanceOf(ConstraintViolationException.class);
	}

}
