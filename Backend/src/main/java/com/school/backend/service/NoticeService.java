package com.school.backend.service;

import com.school.backend.entity.Notice;
import java.util.List;

public interface NoticeService {
    Notice createNotice(Notice notice);
    List<Notice> getAllNotices();
    List<Notice> getPublishedNotices();
    Notice getNoticeById(Long id);
    Notice updateNotice(Long id, Notice notice);
    void deleteNotice(Long id);
}
