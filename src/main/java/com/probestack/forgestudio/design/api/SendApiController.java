package com.probestack.forgestudio.design.api;

import com.probestack.forgestudio.design.model.SendNotificationRequest;
import com.probestack.forgestudio.design.model.SendNotificationResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import jakarta.validation.constraints.*;
import jakarta.annotation.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.probestack.forgestudio.design.service.SendService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-13T08:24:58.649847075Z[GMT]")
@Controller
@RequestMapping("${openapi.notificationEngineService.base-path:/notification/v1}")
public class SendApiController implements SendApi {

    private static final Logger log = LoggerFactory.getLogger(SendApiController.class);

    private final SendService sendService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public SendApiController(SendService sendService, GeneratedRequestValidator generatedRequestValidator) {
        this.sendService = sendService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<SendNotificationResponse> sendNotification(@RequestBody() SendNotificationRequest sendNotificationRequest) {
        log.info("Processing sendNotification request");
        try {
            generatedRequestValidator.validate("sendNotification", sendNotificationRequest);
            var response = sendService.sendNotification(sendNotificationRequest);
            log.info("sendNotification completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process sendNotification: {}", e.getMessage(), e);
            throw e;
        }
    }
}
