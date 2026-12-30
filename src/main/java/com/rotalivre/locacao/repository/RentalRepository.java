package com.rotalivre.locacao.repository;

import com.rotalivre.locacao.entity.Rental;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface RentalRepository extends JpaRepository<Rental, Long> {

    List<Rental> findByCustomerIdOrderByPickupAt(Long customerId);

    @Query("""
            select count(r) > 0 from Rental r
            where r.vehicle.id = :vehicleId
              and r.pickupAt < :end
              and r.returnDueAt > :start
            """)
    boolean existsOverlapping(@Param("vehicleId") Long vehicleId,
                              @Param("start") LocalDateTime start,
                              @Param("end") LocalDateTime end);
}
