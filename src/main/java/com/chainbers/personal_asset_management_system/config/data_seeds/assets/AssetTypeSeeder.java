package com.chainbers.personal_asset_management_system.config.data_seeds.assets;

import com.chainbers.personal_asset_management_system.entity.assets.AssetType;
import com.chainbers.personal_asset_management_system.repository.assets.AssetTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AssetTypeSeeder {
    private final AssetTypeRepository assetTypeRepository;

    public void seedAssetTypes() {
        String[] assetTypes = {
                "Physical Assets",
                "Financial Assets"
        };

        for (String name : assetTypes) {
            if (assetTypeRepository.findByName(name).isEmpty()) {
                AssetType assetType = new AssetType();
                assetType.setName(name);
                assetTypeRepository.save(assetType);
            }
        }
    }
}
