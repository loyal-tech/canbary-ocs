package com.adopt.OCS.ratingengine.services;

import com.adopt.OCS.ratingengine.config.RefreshRegistry;
import com.adopt.OCS.ratingengine.config.RemoveFromRegistry;
import com.adopt.OCS.ratingengine.dto.RatePackageGroupDTO;
import com.adopt.OCS.ratingengine.dto.RatePackageGroupMappingDTO;
import com.adopt.OCS.ratingengine.model.RatePackageGroup;
import com.adopt.OCS.ratingengine.model.RatePackageGroupMapping;
import com.adopt.OCS.ratingengine.registry.RatePackageGroupMappingRegistry;
import com.adopt.OCS.ratingengine.repos.RatePackageGroupMappingRepo;
import com.adopt.OCS.ratingengine.repos.RatePackageGroupRepo;
import com.adopt.OCS.ratingengine.repos.RatePackageRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import javax.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class RatePackageGroupService {

    @Autowired
    private RatePackageGroupRepo packageGroupRepo;

    @Autowired
    private RatePackageRepo ratePackageRepo;

    @Autowired
    private RatePackageGroupMappingRepo mappingRepo;

    @Autowired
    private RatePackageGroupMappingRegistry mappingRegistry;

    @Transactional
    public void saveRatePackageMapping(RatePackageGroupDTO ratePackageGroup) {
        try {
            RatePackageGroup entityToSave;

            Optional<RatePackageGroup> optionalExisting = packageGroupRepo.findById(ratePackageGroup.getGroupId());
            if (optionalExisting.isPresent()) {
                // Update existing
                RatePackageGroup existing = optionalExisting.get();
                entityToSave = dtoToEntity(existing, ratePackageGroup);
            } else {
                // Create new
                entityToSave = dtoToEntity(null, ratePackageGroup);
            }

            log.info("saved entity object: {}", entityToSave);
//            mappingRepo.saveAll(entityToSave.getRatePackageMappings());
//            ratePackageGroup.getRatePackageGroupMappingDTO();
        } catch (Exception e) {
            e.printStackTrace(); // Better for debugging
        }
    }

    private RatePackageGroup dtoToEntity(RatePackageGroup packageGroup, RatePackageGroupDTO ratePackageGroup) {
        if (packageGroup == null) {
            packageGroup = new RatePackageGroup();
            packageGroup.setGroupId(ratePackageGroup.getGroupId());
            packageGroup.setGroupName(ratePackageGroup.getGroupName());
            packageGroup.setDescription(ratePackageGroup.getDescription());
            // packageGroup.setEffectiveDate(ratePackageGroup.getEffectiveDate());
            //        packageGroup.setExpiryDate(ratePackageGroup.getExpiryDate());
            packageGroup.setCreatedDate(ratePackageGroup.getCreatedDate());
            packageGroup.setModifiedDate(ratePackageGroup.getModifiedDate());
            packageGroupRepo.save(packageGroup);
        } else {
            packageGroup.setGroupId(ratePackageGroup.getGroupId());
            packageGroup.setGroupName(ratePackageGroup.getGroupName());
            packageGroup.setDescription(ratePackageGroup.getDescription());
            // packageGroup.setEffectiveDate(ratePackageGroup.getEffectiveDate());
            //        packageGroup.setExpiryDate(ratePackageGroup.getExpiryDate());
            packageGroup.setCreatedDate(ratePackageGroup.getCreatedDate());
            packageGroup.setModifiedDate(ratePackageGroup.getModifiedDate());
            packageGroupRepo.save(packageGroup);
        }
        List<RatePackageGroupMappingDTO> ratePackageGroupMappingDTOS = ratePackageGroup.getRatePackageGroupMappingDTO();
        ArrayList<RatePackageGroupMapping> mappings = new ArrayList<>();
        for (RatePackageGroupMappingDTO ratePackageGroupMappingDTO : ratePackageGroupMappingDTOS) {
            RatePackageGroupMapping groupMapping = new RatePackageGroupMapping();
            groupMapping.setId(ratePackageGroupMappingDTO.getId());
            groupMapping.setGroupId(ratePackageGroupMappingDTO.getGroupId());
            groupMapping.setRatePackageId(ratePackageGroupMappingDTO.getRatePackageId());
            groupMapping.setCheckedItem(ratePackageGroupMappingDTO.getCheckedItem());
            groupMapping.setEffectiveDate(ratePackageGroupMappingDTO.getEffectiveDate());
            groupMapping.setExpiryDate(ratePackageGroupMappingDTO.getExpiryDate());
            mappings.add(groupMapping);
        }
        mappingRepo.saveAll(mappings);
        List<RatePackageGroupMapping> ratePackageGroupMappings = mappingRepo.saveAll(mappings);
        mappingRegistry.addMappingToRegistry(ratePackageGroupMappings);
        return packageGroup;
    }

    @Transactional
    public void updateRatePackageMapping(RatePackageGroupDTO dto) {
        Long groupId = dto.getGroupId();

        // Step 1: Check if the group exists
        Optional<RatePackageGroup> optionalGroup = packageGroupRepo.findById(groupId);
        if (!optionalGroup.isPresent()) {
            throw new EntityNotFoundException("RatePackageGroup not found with ID: " + groupId);
        }

        RatePackageGroup existingGroup = optionalGroup.get();

        // Step 2: Update basic fields
        existingGroup.setGroupId(dto.getGroupId());
        existingGroup.setGroupName(dto.getGroupName());
        existingGroup.setDescription(dto.getDescription());
//        existingGroup.setEffectiveDate(dto.getEffectiveDate());
//        existingGroup.setExpiryDate(dto.getExpiryDate());
        existingGroup.setModifiedDate(LocalDateTime.now());

        packageGroupRepo.save(existingGroup); // persist changes

        // Step 3: Delete existing mappings
        List<RatePackageGroupMapping> byGroupId = mappingRepo.findByGroupId(groupId);
//        mappingRepo.deleteMappingsByGroupId(groupId); // uses native query
        if (!byGroupId.isEmpty()) mappingRepo.deleteAllByGroupId(groupId);
        // Step 4: Save new mappings
        List<RatePackageGroupMappingDTO> mappingDTOs = dto.getRatePackageGroupMappingDTO();
        List<RatePackageGroupMapping> newMappings = new ArrayList<>();

        for (RatePackageGroupMappingDTO mappingDTO : mappingDTOs) {
            RatePackageGroupMapping mapping = new RatePackageGroupMapping();
            mapping.setId(mappingDTO.getId());
            mapping.setCheckedItem(mappingDTO.getCheckedItem());
            mapping.setRatePackageId(mappingDTO.getRatePackageId());
            mapping.setGroupId(mappingDTO.getGroupId());
            mapping.setEffectiveDate(mappingDTO.getEffectiveDate());
            mapping.setExpiryDate(mappingDTO.getExpiryDate());
            newMappings.add(mapping);
        }
        mappingRepo.saveAll(newMappings);
        List<RatePackageGroupMapping> ratePackageGroupMappings = mappingRepo.saveAll(newMappings);
        mappingRegistry.addMappingToRegistry(ratePackageGroupMappings);
    }

    @Transactional
    @RemoveFromRegistry(RatePackageGroupMappingRegistry.class)
    public void deleteRatePackageMapping(RatePackageGroupDTO dto) {

        try {
            Long groupId = dto.getGroupId();

            // First delete mappings via native query
            mappingRepo.deleteMappingsByGroupId(groupId);
            log.info("Deleted all mappings for group ID: {}", groupId);
            // Then delete the group itself (uses standard JPA method)
            Optional<RatePackageGroup> byId = packageGroupRepo.findById(groupId);
            if (byId.isPresent()) {
                RatePackageGroup ratePackageGroup = byId.get();
                ratePackageGroup.setIsDeleted(true);
                packageGroupRepo.save(ratePackageGroup);
            }
            log.info("Deleted RatePackageGroup with ID: {}", groupId);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
