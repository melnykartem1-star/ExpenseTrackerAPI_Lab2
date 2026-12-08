package org.my.expensetrackerapi.repository;

import org.my.expensetrackerapi.entity.ExpenseRecord;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryRecordRepository {
    private final Map<Long, ExpenseRecord> storage = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public ExpenseRecord save(ExpenseRecord record) {
        if (record.getId() == null) {
            record.setId(idGenerator.getAndIncrement());
        }
        storage.put(record.getId(), record);
        return record;
    }

    public Optional<ExpenseRecord> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public boolean deleteById(Long id) {
        return storage.remove(id) != null;
    }

    public List<ExpenseRecord> findByFilters(Long userId, Long categoryId) {
        return storage.values().stream()
                .filter(r -> userId == null || r.getUserId().equals(userId))
                .filter(r -> categoryId == null || r.getCategoryId().equals(categoryId))
                .toList();
    }
}