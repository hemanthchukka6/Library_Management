package com.library.library_management_system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.library.library_management_system.entity.BorrowRecord;

@Repository
public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long>{

	// Find all borrow records for a specific member
    List<BorrowRecord> findByMemberId(Long memberId);

    // Find all borrow records for a specific book
    List<BorrowRecord> findByBookId(Long bookId);

    // Check if a book is currently borrowed (not returned yet)
    boolean existsByBookIdAndReturnDateIsNull(Long bookId);
}
