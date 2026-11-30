package ru.study.groups.web;

import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import ru.study.groups.domain.*;
import ru.study.groups.service.*;
import java.util.Map;

@RestController @RequestMapping("/api") @RequiredArgsConstructor
public class SessionController {
    private final LiveUpdates updates;
    @GetMapping("/session") public Map<String,String> session(CsrfToken token) {
        return Map.of("csrfToken", token.getToken(), "csrfHeader", token.getHeaderName());
    }
    @GetMapping("/enums") public Map<String,Object> enums() {
        return Map.of("forms", FormOfEducation.values(), "semesters", Semester.values(), "colors", Color.values(), "countries", Country.values());
    }
    @GetMapping(value = "/events", produces = MediaType.TEXT_EVENT_STREAM_VALUE) public SseEmitter events() { return updates.connect(); }
}
