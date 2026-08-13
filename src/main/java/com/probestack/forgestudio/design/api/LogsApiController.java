package com.probestack.forgestudio.design.api;

import com.probestack.forgestudio.design.model.LogListResponse;
import com.probestack.forgestudio.design.model.NotificationLog;
import java.time.OffsetDateTime;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.validation.constraints.*;
import jakarta.annotation.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.probestack.forgestudio.design.service.LogsService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-13T08:24:58.649847075Z[GMT]")
@Controller
@RequestMapping("${openapi.notificationEngineService.base-path:/notification/v1}")
public class LogsApiController implements LogsApi {

    private static final Logger log = LoggerFactory.getLogger(LogsApiController.class);

    private final LogsService logsService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public LogsApiController(LogsService logsService, GeneratedRequestValidator generatedRequestValidator) {
        this.logsService = logsService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<NotificationLog> getNotificationLogById(@PathVariable() UUID logId) {
        log.info("Processing getNotificationLogById request");
        try {
            var response = logsService.getNotificationLogById(logId);
            log.info("getNotificationLogById completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process getNotificationLogById: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<LogListResponse> listNotificationLogs(@RequestParam() String recipient, @RequestParam() String type, @RequestParam() String status, @RequestParam() OffsetDateTime fromDate, @RequestParam() OffsetDateTime toDate, @RequestParam() Integer page, @RequestParam() Integer size) {
        log.info("Processing listNotificationLogs request");
        try {
            var response = logsService.listNotificationLogs(recipient, type, status, fromDate, toDate, page, size);
            log.info("listNotificationLogs completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process listNotificationLogs: {}", e.getMessage(), e);
            throw e;
        }
    }
}
