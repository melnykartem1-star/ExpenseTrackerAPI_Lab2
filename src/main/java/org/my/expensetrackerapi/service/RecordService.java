package org.my.expensetrackerapi.service;

import lombok.RequiredArgsConstructor;
import org.my.expensetrackerapi.dto.record.RecordRequest;
import org.my.expensetrackerapi.dto.record.RecordResponse;
import org.my.expensetrackerapi.exception.BadRequestException;
import org.my.expensetrackerapi.exception.NotFoundException;
import org.my.expensetrackerapi.mapper.RecordMapper;
import org.my.expensetrackerapi.repository.InMemoryCategoryRepository;
import org.my.expensetrackerapi.repository.InMemoryRecordRepository;
import org.my.expensetrackerapi.repository.InMemoryUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecordService {
    private final InMemoryRecordRepository recordRepository;
    private final InMemoryUserRepository userRepository;
    private final InMemoryCategoryRepository categoryRepository;
    private final RecordMapper recordMapper;

    public RecordResponse createRecord(RecordRequest request) {
        if (!userRepository.existsById(request.userId())) {
            throw new NotFoundException("User not found with id: " + request.userId());
        }
        if (!categoryRepository.existsById(request.categoryId())) {
            throw new NotFoundException("Category not found with id: " + request.categoryId());
        }
        var record = recordMapper.toEntity(request);
        return recordMapper.toResponse(recordRepository.save(record));
    }

    public RecordResponse getRecordById(Long id) {
        return recordRepository.findById(id)
                .map(recordMapper::toResponse)
                .orElseThrow(() -> new NotFoundException("Record not found with id: " + id));
    }

    public void deleteRecord(Long id) {
        if (!recordRepository.deleteById(id)) {
            throw new NotFoundException("Record not found with id: " + id);
        }
    }

    public List<RecordResponse> getFilteredRecords(Long userId, Long categoryId) {
        if (userId == null && categoryId == null) {
            throw new BadRequestException(
                    "At least one query parameter ('user_id' or 'category_id') is required for filtration"
            );
        }
        return recordRepository.findByFilters(userId, categoryId).stream()
                .map(recordMapper::toResponse)
                .toList();
    }
}