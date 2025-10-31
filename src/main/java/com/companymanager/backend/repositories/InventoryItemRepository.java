
package com.companymanager.backend.repositories;

import com.companymanager.backend.models.InventoryItem;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.lang.NonNull;

import java.util.List;

@Repository
public interface InventoryItemRepository extends JpaRepository<InventoryItem, Integer> {

    @NonNull
    List<InventoryItem> findAll(@NonNull Sort sort); 

}