package org.my.expensetrackerapi.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.my.expensetrackerapi.dto.record.RecordRequest;
import org.my.expensetrackerapi.dto.record.RecordResponse;
import org.my.expensetrackerapi.entity.ExpenseRecord;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface RecordMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", expression = "java(java.time.Instant.now())")
    ExpenseRecord toEntity(RecordRequest request);

    RecordResponse toResponse(ExpenseRecord record);
}
