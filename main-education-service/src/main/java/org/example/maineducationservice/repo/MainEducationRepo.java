package org.example.maineducationservice.repo;

import org.example.maineducationservice.dao.MainEducationDAO;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MainEducationRepo extends JpaRepository<MainEducationDAO, Long> {
    List<MainEducationDAO> findAllByUuid(String uuid);
}
