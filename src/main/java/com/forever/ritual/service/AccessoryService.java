package com.forever.ritual.service;

import com.forever.ritual.model.Accessory;
import com.forever.ritual.enums.AccessoryType;
import com.forever.ritual.repository.AccessoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class AccessoryService {

    @Autowired
    private AccessoryRepository accessoryRepository;

    public Page<Accessory> getAccessoriesByFilter(String filter, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        switch (filter) {
            case "Гробы и урны":
                List<AccessoryType> coffinAndUrnTypes = Arrays.asList(AccessoryType.GROB, AccessoryType.URN);
                return accessoryRepository.findByTypes(coffinAndUrnTypes, pageable);
            case "Венки и цветы":
                List<AccessoryType> wreathAndFlowerTypes = Arrays.asList(AccessoryType.VENOK, AccessoryType.FLOWERS);
                return accessoryRepository.findByTypes(wreathAndFlowerTypes, pageable);
            case "Кресты и таблички":
                List<AccessoryType> crossAndPlaqueTypes = Arrays.asList(AccessoryType.CROSS, AccessoryType.SIGN);
                return accessoryRepository.findByTypes(crossAndPlaqueTypes, pageable);
            case "Одежда":
                return accessoryRepository.findByType(AccessoryType.CLOTHES, pageable);
            case "Другие принадлежности":
                return accessoryRepository.findByType(AccessoryType.ANOTHER, pageable);
            default:
                return accessoryRepository.findAll(pageable); // Все товары
        }
    }
}
