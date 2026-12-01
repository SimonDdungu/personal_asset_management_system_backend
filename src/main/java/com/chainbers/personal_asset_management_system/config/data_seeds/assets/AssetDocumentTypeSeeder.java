package com.chainbers.personal_asset_management_system.config.data_seeds.assets;

import com.chainbers.personal_asset_management_system.entity.asset_files.documents.AssetDocumentType;
import com.chainbers.personal_asset_management_system.repository.asset_files.documents.AssetDocumentTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AssetDocumentTypeSeeder {

    private final AssetDocumentTypeRepository assetDocumentTypeRepository;

    public void seedDocumentTypes() {
        String[] documentTypes = {
                "Receipt",
                "Proof of Ownership",
                "Purchase Document",
                "Transaction Document",
                "User Manual",
                "Contract",
                "Report",
                "Invoice",
                "Record",
                "Financial Statement",
                "Ledger",
                "Journal",
                "Appraisal",
                "Other"
        };

        for (String documentType : documentTypes) {
            if (!assetDocumentTypeRepository.existsByName(documentType)) {
                AssetDocumentType assetDocumentType = new AssetDocumentType();
                assetDocumentType.setName(documentType);
                assetDocumentTypeRepository.save(assetDocumentType);
            }
        }
    }
}