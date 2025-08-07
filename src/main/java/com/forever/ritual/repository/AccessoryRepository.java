package com.forever.ritual.repository;

import com.forever.ritual.model.Accessory;
import com.forever.ritual.enums.AccessoryType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccessoryRepository extends JpaRepository<Accessory, Long> {

    // Фильтрация по одному типу
    Page<Accessory> findByType(AccessoryType type, Pageable pageable);

    // Фильтрация по нескольким типам (например, для "Гробы и урны")
    @Query("SELECT a FROM Accessory a WHERE a.type IN :types")
    Page<Accessory> findByTypes(@Param("types") List<AccessoryType> types, Pageable pageable);

    // Получить все товары
    Page<Accessory> findAll(Pageable pageable);
}
