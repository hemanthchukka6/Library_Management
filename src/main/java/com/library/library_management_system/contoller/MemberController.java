package com.library.library_management_system.contoller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.library.library_management_system.entity.Member;
import com.library.library_management_system.service.MemberSevice;

@RestController
@RequestMapping("/api/members")
public class MemberController {

	@Autowired
    private MemberSevice memberService;
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
    public Member addMember(@RequestBody Member member) {
        return memberService.addMember(member);
    }
	
	@GetMapping
    public ResponseEntity<List<Member>> getAllMembers() {
        return ResponseEntity.ok(memberService.getAllMembers());
    }
	
	@GetMapping("/{id}")
    public ResponseEntity<Member> getMemberById(@PathVariable Long id) {
        return memberService.getMemberById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
	
	@PutMapping("/{id}")
    public ResponseEntity<Member> updateMember(@PathVariable Long id, @RequestBody Member member) {
        return ResponseEntity.ok(memberService.updateMember(id, member));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMember(@PathVariable Long id) {
        memberService.deleteMember(id);
    }
}
