package com.ashokeit.repository;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ashokeit.model.FileModal;

@Repository
public interface FileRepository extends JpaRepository<FileModal, Serializable> {

//	@Query(value = "DELETE FROM FILE_MODAL WHERE id = :id", nativeQuery = true)
//	void deleteById(@Param("id") Long id);

}
