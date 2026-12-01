package com.chainbers.personal_asset_management_system.config;

import com.chainbers.personal_asset_management_system.config.data_seeds.assets.AcquisitionSeeder;
import com.chainbers.personal_asset_management_system.config.data_seeds.assets.AssetCategorySeeder;
import com.chainbers.personal_asset_management_system.config.data_seeds.assets.AssetDocumentTypeSeeder;
import com.chainbers.personal_asset_management_system.config.data_seeds.assets.AssetTypeSeeder;
import com.chainbers.personal_asset_management_system.entity.asset_files.documents.AssetDocumentType;
import com.chainbers.personal_asset_management_system.entity.assets.Acquisition;
import com.chainbers.personal_asset_management_system.entity.assets.AssetCategory;
import com.chainbers.personal_asset_management_system.entity.assets.AssetType;
import com.chainbers.personal_asset_management_system.repository.asset_files.documents.AssetDocumentTypeRepository;
import com.chainbers.personal_asset_management_system.repository.assets.AcquisitionRepository;
import com.chainbers.personal_asset_management_system.repository.assets.AssetCategoryRepository;
import com.chainbers.personal_asset_management_system.repository.assets.AssetTypeRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final AcquisitionSeeder acquisitionSeeder;
    private final AssetTypeSeeder assetTypeSeeder;
    private final AssetCategorySeeder assetCategorySeeder;
    private final AssetDocumentTypeSeeder assetDocumentTypeSeeder;

    @Override
    @Transactional
    public void run(String... args) {
        acquisitionSeeder.seedAcquisitions();
        assetTypeSeeder.seedAssetTypes();
        assetCategorySeeder.seedAssetCategories();
        assetDocumentTypeSeeder.seedDocumentTypes();
    }

}
