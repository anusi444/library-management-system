package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.entity.Book;
import com.library.librarymanagementsystem.entity.IssueRecord;
import com.library.librarymanagementsystem.entity.User;
import com.library.librarymanagementsystem.repository.IssueRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IssueRecordService {

    private final IssueRecordRepository issueRecordRepository;
    private final BookService bookService;

    public void issueBook(Book book, User user) {
        if (book.getAvailableCopies() <= 0) {
            throw new RuntimeException("No copies available");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookService.updateBook(book);

        IssueRecord record = IssueRecord.builder()
                .book(book)
                .user(user)
                .issueDate(LocalDate.now())
                .dueDate(LocalDate.now().plusDays(14))
                .returned(false)
                .build();

        issueRecordRepository.save(record);
    }

    public void returnBook(Long issueId) {
        IssueRecord record = issueRecordRepository.findById(issueId).orElseThrow();

        if (!record.isReturned()) {
            record.setReturned(true);
            record.setReturnDate(LocalDate.now());

            Book book = record.getBook();
            book.setAvailableCopies(book.getAvailableCopies() + 1);
            bookService.updateBook(book);

            issueRecordRepository.save(record);
        }
    }

    public List<IssueRecord> getAllRecords() {
        return issueRecordRepository.findAll();
    }

    public List<IssueRecord> getRecordsByUser(User user) {
        return issueRecordRepository.findByUser(user);
    }
}