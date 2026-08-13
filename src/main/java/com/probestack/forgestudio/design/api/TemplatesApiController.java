package com.probestack.forgestudio.design.api;

import com.probestack.forgestudio.design.model.CreateTemplateRequest;
import com.probestack.forgestudio.design.model.NotificationTemplate;
import java.util.UUID;
import com.probestack.forgestudio.design.model.UpdateTemplateRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.validation.constraints.*;
import java.util.List;
import jakarta.annotation.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.probestack.forgestudio.design.service.TemplatesService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-13T08:24:58.649847075Z[GMT]")
@Controller
@RequestMapping("${openapi.notificationEngineService.base-path:/notification/v1}")
public class TemplatesApiController implements TemplatesApi {

    private static final Logger log = LoggerFactory.getLogger(TemplatesApiController.class);

    private final TemplatesService templatesService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public TemplatesApiController(TemplatesService templatesService, GeneratedRequestValidator generatedRequestValidator) {
        this.templatesService = templatesService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<NotificationTemplate> createTemplate(@RequestBody() CreateTemplateRequest createTemplateRequest) {
        log.info("Processing createTemplate request");
        try {
            generatedRequestValidator.validate("createTemplate", createTemplateRequest);
            var response = templatesService.createTemplate(createTemplateRequest);
            log.info("createTemplate completed successfully");
            return ResponseEntity.status(HttpStatus.CREATED).body(response.getBody());
        } catch (Exception e) {
            log.error("Failed to process createTemplate: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Void> deleteTemplate(@PathVariable() UUID templateId) {
        log.info("Processing deleteTemplate request");
        try {
            var response = templatesService.deleteTemplate(templateId);
            log.info("deleteTemplate completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process deleteTemplate: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<NotificationTemplate> getTemplateById(@PathVariable() UUID templateId) {
        log.info("Processing getTemplateById request");
        try {
            var response = templatesService.getTemplateById(templateId);
            log.info("getTemplateById completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process getTemplateById: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<List<NotificationTemplate>> listTemplates(@RequestParam() String type) {
        log.info("Processing listTemplates request");
        try {
            var response = templatesService.listTemplates(type);
            log.info("listTemplates completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process listTemplates: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<NotificationTemplate> updateTemplate(@PathVariable() UUID templateId, @RequestBody() UpdateTemplateRequest updateTemplateRequest) {
        log.info("Processing updateTemplate request");
        try {
            generatedRequestValidator.validate("updateTemplate", updateTemplateRequest);
            var response = templatesService.updateTemplate(templateId, updateTemplateRequest);
            log.info("updateTemplate completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process updateTemplate: {}", e.getMessage(), e);
            throw e;
        }
    }
}
