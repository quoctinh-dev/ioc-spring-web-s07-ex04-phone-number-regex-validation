package ioc.session07.candidateregistrationproject.controller;

import ioc.session07.candidateregistrationproject.common.response.ApiResponse;
import ioc.session07.candidateregistrationproject.dto.request.CandidateCreateDto;
import ioc.session07.candidateregistrationproject.dto.request.CandidateUpdateDto;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api/candidates")
public class CandidateController {

    @PostMapping
    public ResponseEntity<ApiResponse<CandidateCreateDto>> createCandidate(
            @Valid @RequestBody CandidateCreateDto createDto
    ) {
        ApiResponse<CandidateCreateDto> successResponse = new ApiResponse<>(
                true,
                "Đã tạo thành công 1 candidate",
                createDto,
                null,
                HttpStatus.CREATED
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(successResponse);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<CandidateUpdateDto>> updateCandidate(
            @PathVariable Long id,
            @Valid @ModelAttribute CandidateUpdateDto updateDto
    ) {
        ApiResponse<CandidateUpdateDto> successResponse = new ApiResponse<>(
                true,
                "Cập nhật hồ sơ thành công cho ứng viên ID: " + id,
                updateDto,
                null,
                HttpStatus.OK
        );

        return ResponseEntity.ok(successResponse);
    }
}