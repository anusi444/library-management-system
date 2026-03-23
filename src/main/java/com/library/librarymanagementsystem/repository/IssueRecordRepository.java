package com.library.librarymanagementsystem.repository;

import com.library.librarymanagementsystem.entity.IssueRecord;
import com.library.librarymanagementsystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IssueRecordRepository extends JpaRepository<IssueRecord, Long> {
    List<IssueRecord> findByUser(User user);
    List<IssueRecord> findByReturnedFalse();
}