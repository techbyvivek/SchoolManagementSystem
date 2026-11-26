package com.school.backend.service;

import com.school.backend.entity.Notice;
import com.school.backend.repository.NoticeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoticeServiceImpl implements NoticeService {

    private final NoticeRepository noticeRepository;

    public NoticeServiceImpl(NoticeRepository noticeRepository) {
        this.noticeRepository = noticeRepository;
    }

    @Override
    public Notice createNotice(Notice notice) {
        return noticeRepository.save(notice);
    }

    @Override
    public List<Notice> getAllNotices() {
        return noticeRepository.findAll();
    }

    @Override
    public List<Notice> getPublishedNotices() {
        return noticeRepository.findByStatus("Published");
    }

    @Override
    public Notice getNoticeById(Long id) {
        return noticeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notice not found with id: " + id));
    }

    @Override
    public Notice updateNotice(Long id, Notice notice) {
        Notice existing = getNoticeById(id);
        if (notice.getTitle() != null) existing.setTitle(notice.getTitle());
        if (notice.getContent() != null) existing.setContent(notice.getContent());
        if (notice.getCategory() != null) existing.setCategory(notice.getCategory());
        if (notice.getTargetAudience() != null) existing.setTargetAudience(notice.getTargetAudience());
        if (notice.getPublishDate() != null) existing.setPublishDate(notice.getPublishDate());
        if (notice.getExpiryDate() != null) existing.setExpiryDate(notice.getExpiryDate());
        if (notice.getStatus() != null) existing.setStatus(notice.getStatus());
        return noticeRepository.save(existing);
    }

    @Override
    public void deleteNotice(Long id) {
        noticeRepository.deleteById(id);
    }
}
