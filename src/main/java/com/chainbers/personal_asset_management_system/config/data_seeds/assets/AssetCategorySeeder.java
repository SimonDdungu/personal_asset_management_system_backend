package com.chainbers.personal_asset_management_system.config.data_seeds.assets;

import com.chainbers.personal_asset_management_system.entity.assets.AssetCategory;
import com.chainbers.personal_asset_management_system.entity.assets.AssetType;
import com.chainbers.personal_asset_management_system.repository.assets.AssetCategoryRepository;
import com.chainbers.personal_asset_management_system.repository.assets.AssetTypeRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AssetCategorySeeder {

    private final AssetCategoryRepository assetCategoryRepository;
    private final AssetTypeRepository assetTypeRepository;

    private void seedCategories(String assetTypeName, String[] categories) {
        AssetType assetType = assetTypeRepository.findByName(assetTypeName)
                .orElseThrow(() -> new EntityNotFoundException("Asset type not found: " + assetTypeName));

        for (String name : categories) {
            if (assetCategoryRepository.findByNameAndAssetType(name, assetType).isEmpty()) {

                AssetCategory category = new AssetCategory();
                category.setName(name);
                category.setAssetType(assetType);

                assetCategoryRepository.save(category);
            }
        }
    }

    public void seedAssetCategories() {
        String[] physicalCategories = {
                "Land",
                "Vehicles",
                "Electronics",
                "Furniture",
                "Real Estate",
                "Collectibles & Valuables",
                "Machinery & Equipment",
        };

        String[] financialCategories = {
                "Bank Accounts",
                "Cash",
                "Savings",
                "Investments",
                "Stocks",
                "Retirement Funds",
                "Insurance Policies",
        };

        seedCategories("Physical Assets", physicalCategories);
        seedCategories("Financial Assets", financialCategories);
    }
}
