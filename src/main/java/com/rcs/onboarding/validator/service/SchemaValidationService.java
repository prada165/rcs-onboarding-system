package com.rcs.onboarding.validator.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.schema.JsonSchema;
import com.networknt.schema.JsonSchemaFactory;
import com.networknt.schema.SpecVersion;
import com.networknt.schema.ValidationMessage;
import com.rcs.onboarding.exception.SchemaValidationException;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SchemaValidationService {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final JsonSchemaFactory factory = JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V7);

    public void validate(Map<String, Object> data, String schemaJson) {

        JsonNode node = objectMapper.valueToTree(data);
        JsonSchema schema = factory.getSchema(schemaJson);

        //validation
        Set<ValidationMessage> errors = schema.validate(node);

        if (!errors.isEmpty()) {
            throw new SchemaValidationException(errors);
        }
    }
}