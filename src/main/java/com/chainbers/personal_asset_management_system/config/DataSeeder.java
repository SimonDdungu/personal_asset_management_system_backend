package com.chainbers.personal_asset_management_system.config;

import com.chainbers.personal_asset_management_system.config.data_seeds.assets.AcquisitionSeeder;
import com.chainbers.personal_asset_management_system.config.data_seeds.assets.AssetCategorySeeder;
import com.chainbers.personal_asset_management_system.config.data_seeds.assets.AssetDocumentTypeSeeder;
import com.chainbers.personal_asset_management_system.config.data_seeds.assets.AssetTypeSeeder;
import com.chainbers.personal_asset_management_system.config.data_seeds.assets_properties.LiabilitySeeder;
import com.chainbers.personal_asset_management_system.config.data_seeds.assets_properties.RealEstateSeeder;
import com.chainbers.personal_asset_management_system.entity.asset_files.documents.AssetDocumentType;
import com.chainbers.personal_asset_management_system.entity.assets.Acquisition;
import com.chainbers.personal_asset_management_system.entity.assets.AssetCategory;
import com.chainbers.personal_asset_management_system.entity.assets.AssetType;
import com.chainbers.personal_asset_management_system.entity.user.User;
import com.chainbers.personal_asset_management_system.repository.asset_files.documents.AssetDocumentTypeRepository;
import com.chainbers.personal_asset_management_system.repository.assets.AcquisitionRepository;
import com.chainbers.personal_asset_management_system.repository.assets.AssetCategoryRepository;
import com.chainbers.personal_asset_management_system.repository.assets.AssetTypeRepository;
import com.chainbers.personal_asset_management_system.repository.user.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.util.UUID;

@Configuration
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

//    @Value("${app.seeder.user-id}")
//    private UUID userId;

    private final AcquisitionSeeder acquisitionSeeder;
    private final AssetTypeSeeder assetTypeSeeder;
    private final AssetCategorySeeder assetCategorySeeder;
    private final AssetDocumentTypeSeeder assetDocumentTypeSeeder;

    private final UserRepository userRepository;
    private final RealEstateSeeder realEstateSeeder;
    private final LiabilitySeeder liabilitySeeder;

    @Override
    @Transactional
    public void run(String... args) {
        acquisitionSeeder.seedAcquisitions();
        assetTypeSeeder.seedAssetTypes();
        assetCategorySeeder.seedAssetCategories();
        assetDocumentTypeSeeder.seedDocumentTypes();

//        User user = userRepository.findById(userId)
//                .orElseThrow(() -> new EntityNotFoundException("User not found with ID: " + userId));

//        realEstateSeeder.seedRealEstate(user);
//        liabilitySeeder.seedLiabilities(user);
    }

}
