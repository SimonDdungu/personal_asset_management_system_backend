package com.chainbers.personal_asset_management_system.config.data_seeds.assets;

import com.chainbers.personal_asset_management_system.entity.assets.Acquisition;
import com.chainbers.personal_asset_management_system.repository.assets.AcquisitionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AcquistionSeeder {
    private final AcquisitionRepository acquisitionRepository;

    private void seedAcquisitions() {
        String[] acquisitions = {
                "Purchased",
                "Built",
                "Created",
                "Inherited",
                "Gifted",
                "Other"
        };

        for (String name : acquisitions) {
            if (!acquisitionRepository.existsByName(name)) {
                Acquisition acquisition = new Acquisition();
                acquisition.setName(name);
                acquisitionRepository.save(acquisition);
            }
        }
    }
}
