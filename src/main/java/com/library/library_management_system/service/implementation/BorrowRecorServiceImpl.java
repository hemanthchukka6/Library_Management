package com.library.library_management_system.service.implementation;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.library_management_system.entity.BorrowRecord;
import com.library.library_management_system.exception.ResourceNotFoundException;
import com.library.library_management_system.repository.BorrowRecordRepository;
import com.library.library_management_system.service.BorrowRecordService;

@Service
public class BorrowRecorServiceImpl implements BorrowRecordService {

	@Autowired
	private BorrowRecordRepository borrowRecordRepository;
	
	@Override
	public BorrowRecord addBorrowRecord(BorrowRecord record) {
		if (borrowRecordRepository.existsByBookIdAndReturnDateIsNull(record.getBook().getId())) {
            throw new IllegalStateException("Book is already borrowed and not returned yet!");
		}
		 record.setBorrowDate(LocalDate.now()); // set borrow date as today
	        record.setReturnDate(null); // not returned yet
	        return borrowRecordRepository.save(record);
		
	}

	@Override
	public List<BorrowRecord> getAllBorrowRecords() {
		return borrowRecordRepository.findAll();
	}

	@Override
	public Optional<BorrowRecord> getBorrowRecordById(Long id) {
		return borrowRecordRepository.findById(id);
	}
	
    @Override
    public BorrowRecord updateBorrowRecord(long id, BorrowRecord record) {
        BorrowRecord existing = borrowRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("BorrowRecord not found with id: " + id));

        // Allow updating only returnDate (to mark book as returned)
        if (record.getReturnDate() != null) {
            existing.setReturnDate(record.getReturnDate());
        }

        return borrowRecordRepository.save(existing);
    }

	@Override
	public void deleteBorrowRecord(Long id) {
		if (!borrowRecordRepository.existsById(id)) {
            throw new ResourceNotFoundException("BorrowRecord not found with id: " + id);
        }
		borrowRecordRepository.deleteById(id);
		
	}

	@Override
	public List<BorrowRecord> getBorrowRecordsByMemberId(Long memberId) {
		return borrowRecordRepository.findByMemberId(memberId);
	}

	@Override
	public List<BorrowRecord> getBorrowRecordsByBookId(Long bookId) {
		return borrowRecordRepository.findByBookId(bookId);
	}
	
	@Override
	public BorrowRecord returnBook(Long id) {
	    BorrowRecord record = borrowRecordRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Borrow record not found with id: " + id));

	    record.setReturnDate(LocalDate.now()); // mark return date as today
	    return borrowRecordRepository.save(record);
	}
}
