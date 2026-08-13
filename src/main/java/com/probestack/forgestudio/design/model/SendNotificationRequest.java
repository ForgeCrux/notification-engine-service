package com.probestack.forgestudio.design.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.*;
import jakarta.annotation.Generated;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * SendNotificationRequest
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-13T08:24:58.649847075Z[GMT]")
@Document(collection = "notification_engine_service_send")
public class SendNotificationRequest {

    private String recipient;

    /**
     * Gets or Sets type
     */
    public enum TypeEnum {

        EMAIL("EMAIL"), SMS("SMS"), PUSH("PUSH");

        private String value;

        TypeEnum(String value) {
            this.value = value;
        }

        @JsonValue
        public String getValue() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        @JsonCreator
        public static TypeEnum fromValue(String value) {
            for (TypeEnum b : TypeEnum.values()) {
                if (b.value.equals(value)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + value + "'");
        }
    }

    private TypeEnum type;

    private UUID templateId;

    private String subject;

    private String content;

    @Valid
    private Map<String, String> variables = new HashMap<>();

    /**
     * Gets or Sets priority
     */
    public enum PriorityEnum {

        LOW("LOW"), NORMAL("NORMAL"), HIGH("HIGH");

        private String value;

        PriorityEnum(String value) {
            this.value = value;
        }

        @JsonValue
        public String getValue() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        @JsonCreator
        public static PriorityEnum fromValue(String value) {
            for (PriorityEnum b : PriorityEnum.values()) {
                if (b.value.equals(value)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + value + "'");
        }
    }

    private PriorityEnum priority = PriorityEnum.NORMAL;

    private String sender;

    public SendNotificationRequest() {
        super();
    }

    /**
     * Constructor with only required parameters
     */
    public SendNotificationRequest(String recipient, TypeEnum type) {
        this.recipient = recipient;
        this.type = type;
    }

    public SendNotificationRequest recipient(String recipient) {
        this.recipient = recipient;
        return this;
    }

    /**
     * Get recipient
     * @return recipient
     */
    @NotNull
    @Schema(name = "recipient", example = "user@example.com", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("recipient")
    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public SendNotificationRequest type(TypeEnum type) {
        this.type = type;
        return this;
    }

    /**
     * Get type
     * @return type
     */
    @NotNull
    @Schema(name = "type", example = "EMAIL", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("type")
    public TypeEnum getType() {
        return type;
    }

    public void setType(TypeEnum type) {
        this.type = type;
    }

    public SendNotificationRequest templateId(UUID templateId) {
        this.templateId = templateId;
        return this;
    }

    /**
     * If provided, template is used; otherwise `subject` and `content` are required.
     * @return templateId
     */
    @Valid
    @Schema(name = "templateId", description = "If provided, template is used; otherwise `subject` and `content` are required.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("templateId")
    public UUID getTemplateId() {
        return templateId;
    }

    public void setTemplateId(UUID templateId) {
        this.templateId = templateId;
    }

    public SendNotificationRequest subject(String subject) {
        this.subject = subject;
        return this;
    }

    /**
     * Get subject
     * @return subject
     */
    @Schema(name = "subject", example = "Welcome to Probestack!", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("subject")
    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public SendNotificationRequest content(String content) {
        this.content = content;
        return this;
    }

    /**
     * Get content
     * @return content
     */
    @Schema(name = "content", example = "Hello {{name}}, welcome to the platform.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("content")
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public SendNotificationRequest variables(Map<String, String> variables) {
        this.variables = variables;
        return this;
    }

    public SendNotificationRequest putVariablesItem(String key, String variablesItem) {
        if (this.variables == null) {
            this.variables = new HashMap<>();
        }
        this.variables.put(key, variablesItem);
        return this;
    }

    /**
     * Key-value pairs for template interpolation
     * @return variables
     */
    @Schema(name = "variables", example = "{\"name\":\"John\"}", description = "Key-value pairs for template interpolation", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("variables")
    public Map<String, String> getVariables() {
        return variables;
    }

    public void setVariables(Map<String, String> variables) {
        this.variables = variables;
    }

    public SendNotificationRequest priority(PriorityEnum priority) {
        this.priority = priority;
        return this;
    }

    /**
     * Get priority
     * @return priority
     */
    @Schema(name = "priority", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("priority")
    public PriorityEnum getPriority() {
        return priority;
    }

    public void setPriority(PriorityEnum priority) {
        this.priority = priority;
    }

    public SendNotificationRequest sender(String sender) {
        this.sender = sender;
        return this;
    }

    /**
     * Get sender
     * @return sender
     */
    @Schema(name = "sender", example = "no-reply@probestack.io", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("sender")
    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SendNotificationRequest sendNotificationRequest = (SendNotificationRequest) o;
        return Objects.equals(this.recipient, sendNotificationRequest.recipient) && Objects.equals(this.type, sendNotificationRequest.type) && Objects.equals(this.templateId, sendNotificationRequest.templateId) && Objects.equals(this.subject, sendNotificationRequest.subject) && Objects.equals(this.content, sendNotificationRequest.content) && Objects.equals(this.variables, sendNotificationRequest.variables) && Objects.equals(this.priority, sendNotificationRequest.priority) && Objects.equals(this.sender, sendNotificationRequest.sender);
    }

    @Override
    public int hashCode() {
        return Objects.hash(recipient, type, templateId, subject, content, variables, priority, sender);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SendNotificationRequest {\n");
        sb.append("    recipient: ").append(toIndentedString(recipient)).append("\n");
        sb.append("    type: ").append(toIndentedString(type)).append("\n");
        sb.append("    templateId: ").append(toIndentedString(templateId)).append("\n");
        sb.append("    subject: ").append(toIndentedString(subject)).append("\n");
        sb.append("    content: ").append(toIndentedString(content)).append("\n");
        sb.append("    variables: ").append(toIndentedString(variables)).append("\n");
        sb.append("    priority: ").append(toIndentedString(priority)).append("\n");
        sb.append("    sender: ").append(toIndentedString(sender)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }

    @Id()
    private String id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
