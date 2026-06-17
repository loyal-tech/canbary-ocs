package com.adopt.OCS.ratingengine.utils;

import com.adopt.OCS.ratingengine.dto.ErrorConfigCheckStatusDTO;
import com.adopt.OCS.ratingengine.dto.RequestParameters;
import com.adopt.OCS.ratingengine.model.ErrorConfigCheckResult;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class RegistryUtils {

    public static LocalDateTime parseDate(String str) {
        // parse from string; e.g. ISO format, or your format
        if (str == null) return null;
        LocalDate date = LocalDate.parse(str);
        return date.atStartOfDay();
    }

    public static String toStringDate(LocalDateTime dt) {
        if (dt == null) return null;
        return dt.toLocalDate().toString();
    }

    public static String convertParameterJsonToString(List<RequestParameters> params) {
        return params.parallelStream()
                .map(p -> p.getParameterField() + "=" + p.getParameterValue())
                .collect(Collectors.joining(",", "", ",")); // joiner with comma, and also a trailing comma
    }

    public static List<RequestParameters> convertParameterStringToJson(String input) {
        List<RequestParameters> result = new ArrayList<>();

        if (input == null || input.isEmpty()) {
            return result;
        }

        // Remove a trailing comma if present
        if (input.endsWith(",")) {
            input = input.substring(0, input.length() - 1);
        }

        // Split by comma to get each pair
        String[] pairs = input.split(",");

        for (String pair : pairs) {
            // For each "field=value"
            String[] parts = pair.split("=", 2); // split into max 2 parts

            if (parts.length == 2) {
                String field = parts[0];
                String value = parts[1];
                RequestParameters param = new RequestParameters(field, value);
                result.add(param);
            } else {
                // handle malformed pair if needed
                // e.g. skip, or throw an exception
                System.out.println("Ignoring malformed pair: " + pair);
            }
        }

        return result;
    }

    public static ErrorConfigCheckStatusDTO toDto(ErrorConfigCheckResult errorConfigCheckResult){
        return ErrorConfigCheckStatusDTO.builder()
                .id(errorConfigCheckResult.getId())
                .isConfigReady(errorConfigCheckResult.getReady())
                .errorMessage(errorConfigCheckResult.getErrorMessage())
                .errorRatedRecordId(errorConfigCheckResult.getErrorRatedRecord().getErrorRatedRecordId())
                .failureData(Collections.singletonList(errorConfigCheckResult.getFailures()))
                .successData(Collections.singletonList(errorConfigCheckResult.getSuccessfulChecks()))
                .errorRateReqId(errorConfigCheckResult.getErrorRateReqId())
                .build();
    }
}
