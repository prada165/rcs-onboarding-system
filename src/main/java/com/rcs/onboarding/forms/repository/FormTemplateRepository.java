package com.rcs.onboarding.forms.repository;

import com.rcs.onboarding.common.FormType;
import com.rcs.onboarding.forms.entity.FormTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FormTemplateRepository extends JpaRepository<FormTemplate, Long> {

    //current active version
    Optional<FormTemplate> findFirstByTypeAndActiveTrueOrderByVersionDesc(FormType type);

    //find all versions for a type
    List<FormTemplate> findByTypeOrderByVersionDesc(FormType type);

    List<FormTemplate> findByTypeAndActiveTrue(FormType type);
}