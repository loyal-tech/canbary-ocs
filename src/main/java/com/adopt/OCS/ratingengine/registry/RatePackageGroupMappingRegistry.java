package com.adopt.OCS.ratingengine.registry;

import com.adopt.OCS.ratingengine.model.RatePackage;
import com.adopt.OCS.ratingengine.model.RatePackageGroupMapping;
import com.adopt.OCS.ratingengine.repos.RatePackageGroupMappingRepo;
import com.adopt.OCS.ratingengine.repos.RatePackageRepo;
import com.adopt.OCS.ratingengine.services.Registry;
import com.adopt.OCS.ratingengine.utils.RegexRatePackageMapping;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class RatePackageGroupMappingRegistry implements Registry {

    private final RatePackageGroupMappingRepo repo;
    private final RatePackageRepo ratePackageRepo;

    private final ConcurrentHashMap<Long, CopyOnWriteArrayList<RegexRatePackageMapping>> groupToRegexMappings = new ConcurrentHashMap<>();

    public RatePackageGroupMappingRegistry(RatePackageGroupMappingRepo repo, RatePackageRepo ratePackageRepo) {
        this.repo = repo;
        this.ratePackageRepo = ratePackageRepo;
    }

    public void addValuesToRegistry() {
        List<RatePackageGroupMapping> allMappings = repo.findAll();

        for (RatePackageGroupMapping mapping : allMappings) {
            String checkedItem = mapping.getCheckedItem();
            Long groupId = mapping.getGroupId();
            Optional<RatePackage> ratePackageOp = ratePackageRepo.findById(mapping.getRatePackageId());
            ratePackageOp.ifPresent(ratePackage -> groupToRegexMappings
                    .computeIfAbsent(groupId, k -> new CopyOnWriteArrayList<>())
                    .add(new RegexRatePackageMapping(checkedItem, ratePackage)));
        }
    }

    @Override
    public void clear() {
        this.groupToRegexMappings.clear();
    }

    // Granular update - update single RatePackage across all groups
    @Override
    public void updateItem(Object item) {
        if (item instanceof RatePackage) {
            updateRatePackageInRegistry((RatePackage) item);
        }
    }

    // Granular remove - remove by groupId
    @Override
    public void removeItem(Object key) {
        if (key instanceof Long) {
            removeByGroupId((Long) key);
        }
    }

    public void addMappingToRegistry(List<RatePackageGroupMapping> mappings) {
        for (RatePackageGroupMapping mapping : mappings) {
            String checkedItem = mapping.getCheckedItem();
            Long groupId = mapping.getGroupId();
            ratePackageRepo.findById(mapping.getRatePackageId()).ifPresent(ratePackage -> {
                List<RegexRatePackageMapping> list =
                        groupToRegexMappings.computeIfAbsent(groupId, k -> new CopyOnWriteArrayList<>());

                RegexRatePackageMapping newMapping = new RegexRatePackageMapping(checkedItem, ratePackage);
                if (!list.contains(newMapping)) { // Prevent duplicates
                    list.add(newMapping);
                }
            });
        }
    }

    public CopyOnWriteArrayList<RegexRatePackageMapping> getRatePackageMappingsByGroupId(Long groupId) {
        return groupToRegexMappings.get(groupId);
    }

    public void removeByGroupId(Long groupId) {
        groupToRegexMappings.remove(groupId);
    }

    /**
     * Update all cached mappings when a RatePackage changes
     */
    public void updateRatePackageInRegistry(RatePackage updatedPackage) {
        groupToRegexMappings.forEach((groupId, list) -> {
            for (int i = 0; i < list.size(); i++) {
                RegexRatePackageMapping mapping = list.get(i);
                if (mapping.getRatePackage().getId().equals(updatedPackage.getId())) {
                    // Replace old mapping with updated package instance
                    list.set(i, new RegexRatePackageMapping(mapping.getCheckedItem(), updatedPackage));
                }
            }
        });
    }
}
