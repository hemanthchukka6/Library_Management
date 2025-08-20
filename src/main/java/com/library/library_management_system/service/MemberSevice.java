package com.library.library_management_system.service;

import java.util.List;
import java.util.Optional;
import com.library.library_management_system.entity.Member;

public interface MemberSevice {

	Member addMember(Member member);
	List<Member> getAllMembers();
	Optional<Member> getMemberById(Long id);
	Member updateMember(Long id, Member member);
	void deleteMember(Long id);
}
