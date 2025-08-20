package com.library.library_management_system.service;

import java.util.List;
import java.util.Optional;

import com.library.library_management_system.entity.BorrowRecord;

public interface BorrowRecordService {

	BorrowRecord addBorrowRecord(BorrowRecord record);
	List<BorrowRecord> getAllBorrowRecords();
	Optional<BorrowRecord> getBorrowRecordById(Long id);
	BorrowRecord updateBorrowRecord(long id, BorrowRecord record);
	void deleteBorrowRecord(Long id);
	List<BorrowRecord> getBorrowRecordsByMemberId(Long memberId);
	List<BorrowRecord> getBorrowRecordsByBookId(Long bookId);
	BorrowRecord returnBook(Long id);
}
