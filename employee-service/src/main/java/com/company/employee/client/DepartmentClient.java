package com.company.employee.client;

import com.company.employee.dto.DepartmentResponseDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

@Component
public class DepartmentClient {
    private final RestClient restClient;

    public DepartmentClient(
            RestClient.Builder builder,
            @Value("${services.department.base-url}") String departmentBaseUrl) {
        this.restClient = builder.baseUrl(departmentBaseUrl).build();
    }

    public DepartmentResponseDto getDepartmentById(Long departmentId) {
        try {
            return restClient.get()
                    .uri("/api/departments/{id}", departmentId)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (request, response) -> {
                        if (response.getStatusCode().value() == 404) {
                            throw new ResponseStatusException(
                                    org.springframework.http.HttpStatus.BAD_REQUEST,
                                    "Department ID " + departmentId + " does not exist"
                            );
                        }
                    })
                    .body(DepartmentResponseDto.class);
        } catch (ResponseStatusException ex) {
            throw ex;
        } catch (RestClientException ex) {
            throw new ResponseStatusException(
                    org.springframework.http.HttpStatus.SERVICE_UNAVAILABLE,
                    "Department Service is unavailable. Please start Department Service on port 8082.",
                    ex
            );
        }
    }
}
