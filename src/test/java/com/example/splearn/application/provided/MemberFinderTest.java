package com.example.splearn.application.provided;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import com.example.splearn.SplearnTestConfiguration;
import com.example.splearn.domain.Member;
import com.example.splearn.domain.MemberFixture;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Transactional
@SpringBootTest
@Import(SplearnTestConfiguration.class)
record MemberFinderTest(MemberFinder memberFinder, MemberRegister memberRegister, EntityManager entityManager) {

	@Test
	void find() {
		Member member = memberRegister.register(MemberFixture.createMemberRegisterRequest());
		entityManager.flush();
		entityManager.clear();

		Member found = memberFinder.find(member.getId());

		assertThat(member.getId()).isEqualTo(found.getId());
	}

	@Test
	void findFail() {
		assertThatThrownBy(() -> memberFinder.find(999L))
			.isInstanceOf(IllegalArgumentException.class);
	}
}