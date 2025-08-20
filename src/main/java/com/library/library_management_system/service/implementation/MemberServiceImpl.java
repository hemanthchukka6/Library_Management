package com.library.library_management_system.service.implementation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.library_management_system.entity.Member;
import com.library.library_management_system.repository.MemberRepository;
import com.library.library_management_system.service.MemberSevice;

@Service
public class MemberServiceImpl implements MemberSevice{

	@Autowired
	private MemberRepository memberRepository;
	
	@Override
	public Member addMember(Member member) {
		memberRepository.findByEmail(member.getEmail())
        .ifPresent(existing -> {
            throw new RuntimeException("Email already exists: " + member.getEmail());
        });
		return memberRepository.save(member);
	}

	@Override
	public List<Member> getAllMembers() {
		return memberRepository.findAll();
	}

	@Override
	public Optional<Member> getMemberById(Long id) {
		return memberRepository.findById(id);
	}

	@Override
    public Member updateMember(Long id, Member member) {
        Member existing = memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Member not found"));
        memberRepository.findByEmail(member.getEmail())
        .ifPresent(existingEmail -> {
            if (!existingEmail.getId().equals(id)) {
                throw new RuntimeException("Email already exists: " + member.getEmail());
            }
        });
        existing.setName(member.getName());
        existing.setEmail(member.getEmail());
        existing.setPhone(member.getPhone());
        return memberRepository.save(existing);
    }

	@Override
	public void deleteMember(Long id) {
		memberRepository.deleteById(id);
		
	}

	
}
