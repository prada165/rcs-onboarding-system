package com.rcs.onboarding.forms.service;

import com.rcs.onboarding.common.FormType;
import com.rcs.onboarding.exception.ResourceNotFoundException;
import com.rcs.onboarding.forms.entity.FormTemplate;
import com.rcs.onboarding.forms.repository.FormTemplateRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class FormTemplateService {

    private final FormTemplateRepository templateRepository;

    /**
     * get recent active version for a given FormType.
     */
    public FormTemplate getLatestActiveTemplate(FormType type) {
        return templateRepository.findFirstByTypeAndActiveTrueOrderByVersionDesc(type)
                .orElseThrow(() -> new ResourceNotFoundException("No active template found for: " + type));
    }

    /**
     * save new template.
     */
    @Transactional
    public FormTemplate createNewTemplate(FormTemplate template) {
        log.info("Creating new template version for type: {}", template.getType());

        // only one active at a time
        if (Boolean.TRUE.equals(template.isActive())) {
            deactivateOldVersions(template.getType());
        }

        return templateRepository.save(template);
    }

    public List<FormTemplate> getTemplateHistory(FormType type) {
        return templateRepository.findByTypeOrderByVersionDesc(type);
    }

    private void deactivateOldVersions(FormType type) {
        List<FormTemplate> activeTemplates = templateRepository.findAll().stream()
                .filter(t -> t.getType() == type && t.isActive())
                .toList();

        activeTemplates.forEach(t -> t.setActive(false));
        templateRepository.saveAll(activeTemplates);
    }
}