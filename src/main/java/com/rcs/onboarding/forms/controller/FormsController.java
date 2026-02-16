package com.rcs.onboarding.forms.controller;

import com.rcs.onboarding.common.FormType;
import com.rcs.onboarding.forms.entity.FormTemplate;
import com.rcs.onboarding.forms.service.FormTemplateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/forms")
@RequiredArgsConstructor
public class FormsController {

    private final FormTemplateService formService;

    @GetMapping("/latest")
    public ResponseEntity<FormTemplate> getLatestForm(@RequestParam FormType type) {
        return ResponseEntity.ok(formService.getLatestActiveTemplate(type));
    }

    @PostMapping("/templates")
    public ResponseEntity<FormTemplate> createTemplate(@RequestBody FormTemplate template) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(formService.createNewTemplate(template));
    }

    @GetMapping("/history")
    public ResponseEntity<List<FormTemplate>> getAllVersions(@RequestParam FormType type) {
        return ResponseEntity.ok(formService.getTemplateHistory(type));
    }
}
