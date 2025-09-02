package org.example.environement.service;

import org.example.environement.dto.travellogs.TravelLogDtoResponse;
import org.example.environement.dto.travellogs.TravelLogDtoStat;
import org.example.environement.entity.TravelLog;
import org.example.environement.repository.TravelLogRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class TravelLogsService {

    private final TravelLogRepository travellogRepository;

    public TravelLogsService(TravelLogRepository travellogRepository) {
        this.travellogRepository = travellogRepository;
    }

    public List<TravelLogDtoResponse> get(int pageSize) {
        return travellogRepository.findAll(PageRequest.of(0, pageSize)).stream()
                .map(TravelLog::entityToDto)
                .collect(Collectors.toList());
    }

    public TravelLogDtoStat getStat(long observationId) {
        List<TravelLog> logs = travellogRepository.findTravellogByObservation_Id(observationId);
        return toStat(logs);
    }

    public Map<String, TravelLogDtoStat> getStatForUserLastMonth(String user) {
        // As we don't have the query implemented, return empty map placeholder
        return new HashMap<>();
    }

    private TravelLogDtoStat toStat(List<TravelLog> logs) {
        TravelLogDtoStat stat = new TravelLogDtoStat();
        logs.forEach(t -> {
            stat.addTotalDistanceKm(t.getDistanceKm());
            stat.addTotalEmissionsKg(t.getEstimatedCo2Kg());
            stat.addMode(t.getMode().toString(),
                    stat.getByMode().getOrDefault(t.getMode().toString(), 0.0) + t.getDistanceKm());
        });
        return stat;
    }
}
