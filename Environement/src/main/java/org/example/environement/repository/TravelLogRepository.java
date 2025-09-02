package org.example.environement.repository;

import org.example.environement.entity.TravelLog;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TravelLogRepository extends PagingAndSortingRepository<TravelLog,Long> {
    List<TravelLog> findTravellogByObservation_Id(long id);

//    @Query("select t from Travellog t where t.observation.observerName = ?1 and t.observation.observationDate > ?2")
//    public List<Travellog> findTravellogByUserForLastMonth (String user, LocalDate date);
}
