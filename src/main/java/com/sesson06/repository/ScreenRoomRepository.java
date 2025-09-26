package com.sesson06.repository;

import com.sesson06.model.entity.ScreenRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ScreenRoomRepository extends JpaRepository<ScreenRoom, Long> {
}
