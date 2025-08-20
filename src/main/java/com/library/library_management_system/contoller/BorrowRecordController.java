package com.library.library_management_system.contoller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.library.library_management_system.entity.BorrowRecord;
import com.library.library_management_system.service.BorrowRecordService;

@RestController
@RequestMapping("/api/borrow")
public class BorrowRecordController {

	@Autowired
	private BorrowRecordService borrowRecordService;
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<BorrowRecord> addBorrowRecord(@RequestBody BorrowRecord record){
		return ResponseEntity.ok(borrowRecordService.addBorrowRecord(record));
	}
	
	@GetMapping
	public ResponseEntity<List<BorrowRecord>> getAllBorrowRecords() {
	    return ResponseEntity.ok(borrowRecordService.getAllBorrowRecords());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<BorrowRecord> getRecordById(@PathVariable long id){
		return borrowRecordService.getBorrowRecordById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}
	
	@PutMapping("/{id}")
    public ResponseEntity<BorrowRecord> updateBorrowRecord(@PathVariable Long id, @RequestBody BorrowRecord record) {
        return ResponseEntity.ok(borrowRecordService.updateBorrowRecord(id, record));
    }
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteBorrowRecord(@PathVariable long id){
		borrowRecordService.deleteBorrowRecord(id);
		return ResponseEntity.noContent().build();
		}
	
	@GetMapping("/member/{memberId}")
	public ResponseEntity<List<BorrowRecord>> getBorrowRecordsByMember(@PathVariable Long memberId){
		return ResponseEntity.ok(borrowRecordService.getBorrowRecordsByMemberId(memberId));
	}
	
	 @GetMapping("/book/{bookId}")
	    public ResponseEntity<List<BorrowRecord>> getBorrowRecordsByBook(@PathVariable Long bookId) {
	        return ResponseEntity.ok(borrowRecordService.getBorrowRecordsByBookId(bookId));
	    }
	 
	 @PutMapping("/return/{id}")
	 public ResponseEntity<BorrowRecord> returnBook(@PathVariable Long id) {
	     return ResponseEntity.ok(borrowRecordService.returnBook(id));
	 }
	
}
