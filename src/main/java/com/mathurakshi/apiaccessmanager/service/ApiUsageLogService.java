package com.mathurakshi.apiaccessmanager.service;

import com.mathurakshi.apiaccessmanager.entity.ApiUsageLog;
import com.mathurakshi.apiaccessmanager.repository.ApiUsageLogRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ApiUsageLogService {

    private final ApiUsageLogRepository logRepository;

    public ApiUsageLogService(ApiUsageLogRepository logRepository) {
        this.logRepository = logRepository;
    }

    public List<ApiUsageLog> getAllLogs() {
        return logRepository.findAll();
    }

    public List<ApiUsageLog> getLogsByClientId(Long clientId) {
        return logRepository.findByClientId(clientId);
    }

    public List<ApiUsageLog> searchLogs(Long clientId, String endpoint, String status, String fromDate, String toDate) {
        LocalDateTime from = fromDate != null ? LocalDateTime.parse(fromDate + "T00:00:00") : null;
        LocalDateTime to = toDate != null ? LocalDateTime.parse(toDate + "T23:59:59") : null;

        return logRepository.findAll().stream()
                .filter(log -> clientId == null || (log.getClient() != null && log.getClient().getId().equals(clientId)))
                .filter(log -> endpoint == null || (log.getEndpoint() != null && log.getEndpoint().equals(endpoint)))
                .filter(log -> status == null || (log.getStatus() != null && log.getStatus().equalsIgnoreCase(status)))
                .filter(log -> from == null || (log.getTimestamp() != null && !log.getTimestamp().isBefore(from)))
                .filter(log -> to == null || (log.getTimestamp() != null && !log.getTimestamp().isAfter(to)))
                .toList();
    }

    public long getRequestCountByClient(Long clientId) {
        return logRepository.countByClientId(clientId);
    }

    public Map<String, Long> getDailyRequestCounts(Long clientId) {
        return logRepository.findByClientId(clientId).stream()
                .collect(Collectors.groupingBy(
                        log -> log.getTimestamp().toLocalDate().toString(),
                        Collectors.counting()
                ));
    }

    public Page<ApiUsageLog> getLogsPaged(Pageable pageable) {
        return logRepository.findAll(pageable);
    }

    public long getBlockedCountByClient(Long clientId) {
        return logRepository.countByClientIdAndStatus(clientId, "BLOCKED");
    }

    public Map<String, Long> getRequestCountPerEndpoint(Long clientId) {
        return logRepository.findByClientId(clientId).stream()
                .collect(Collectors.groupingBy(
                        ApiUsageLog::getEndpoint,
                        Collectors.counting()
                ));
    }
}