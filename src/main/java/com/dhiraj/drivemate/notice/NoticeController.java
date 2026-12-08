package com.dhiraj.drivemate.notice;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NoticeController {

    private final NoticeExtractor extractor;

    public NoticeController(NoticeExtractor extractor) {
        this.extractor = extractor;
    }

    @PostMapping("/notices/extract")
    public DriveDetails extract(@RequestBody String noticeText) {
        return extractor.extract(noticeText);
    }
}