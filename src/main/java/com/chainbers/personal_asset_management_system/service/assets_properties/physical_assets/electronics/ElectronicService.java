package com.chainbers.personal_asset_management_system.service.assets_properties.physical_assets.electronics;

import com.chainbers.personal_asset_management_system.dto.asset_properties.physical_assets.electronics.*;
import com.chainbers.personal_asset_management_system.entity.asset_properties.physical_assets.electronics.Electronics;
import com.chainbers.personal_asset_management_system.entity.assets.Assets;
import com.chainbers.personal_asset_management_system.repository.asset_properties.physical_assets.electronics.ElectronicsRepository;
import com.chainbers.personal_asset_management_system.service.asset_files.documents.AssetDocumentService;
import com.chainbers.personal_asset_management_system.service.asset_files.images.AssetImageService;
import com.chainbers.personal_asset_management_system.service.assets.AssetsService;
import com.chainbers.personal_asset_management_system.specifications.asset_properties.physical_assets.electronics.ElectronicSpecification;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ElectronicService {
    private final ElectronicsRepository electronicsRepository;
    private final AssetsService assetsService;
    private final AssetImageService assetImageService;
    private final AssetDocumentService assetDocumentService;

    private Electronics findElectronic(UUID id, UUID userId){
        return electronicsRepository.findByIdAndAssetsUserId(id, userId)
                .orElseThrow(() -> new EntityNotFoundException(("Electronic not found: " + id)));
    }

    @Transactional(readOnly = true)
    public ElectronicsResponse getById(UUID id, UUID userId){
        return toResponse(findElectronic(id, userId));
    }

    @Transactional
    public ElectronicsResponse create(CreateElectronicsRequest request, UUID userId){
        Assets asset = assetsService.createEntity(request.asset(), userId);

        Electronics electronics = new Electronics();
        electronics.setAssets(asset);
        electronics.setBrand(request.brand());
        electronics.setModel(request.model());
        electronics.setColor(request.color());
        electronics.setYear(request.year());
        electronics.setSerialNumber(request.serialNumber());

        Electronics savedElectronics = electronicsRepository.save(electronics);

        if (request.images() != null && !request.images().images().isEmpty()) {
            assetImageService.create(request.images(), asset);
        }

        if (request.documents() != null && !request.documents().documents().isEmpty()) {
            assetDocumentService.create(request.documents(), asset);
        }

        return toResponse(savedElectronics);
    }

    @Transactional
    public ElectronicsResponse update(UUID id, UpdateElectronicsRequest request, UUID userId){
        Electronics electronics = findElectronic(id, userId);

        if(request.brand() != null && !request.brand().isBlank()){
            electronics.setBrand(request.brand());
        }

        electronics.setModel(request.model());

        electronics.setColor(request.color());

        if (request.year() == null) {
            electronics.setYear(null);
        } else if (request.year() >= 0) {
            electronics.setYear(request.year());
        }

        electronics.setSerialNumber(request.serialNumber());

        return toResponse(electronics);
    }

    @Transactional(readOnly = true)
    public Page<ElectronicSearchResponse> search(ElectronicSearchFilter filters, UUID userId, Pageable pageable){
        Specification<Electronics> specification = Specification.allOf(
                ElectronicSpecification.belongsTo(userId),
                ElectronicSpecification.nameContainsAsset(filters.assetName()),
                ElectronicSpecification.nameContainsBrand(filters.brand()),
                ElectronicSpecification.nameContainsModel(filters.model()),
                ElectronicSpecification.currencyIs(filters.currency()),
                ElectronicSpecification.nameContainsSerialNumber(filters.serialNumber()),
                ElectronicSpecification.nameContainsColor(filters.color()),
                ElectronicSpecification.currentValueFrom(filters.minValue()),
                ElectronicSpecification.currentValueTo(filters.maxValue()),
                ElectronicSpecification.yearFrom(filters.minYear()),
                ElectronicSpecification.yearTo(filters.maxYear()),
                ElectronicSpecification.isNotDeleted()
        );

        return electronicsRepository.findAll(specification, pageable).map(this::toSearchResponse);
    }


    private ElectronicsResponse toResponse(Electronics e){
        Assets assets = e.getAssets();

        return new ElectronicsResponse(
                e.getId(),
                e.getAssets().getId(),
                e.getAssets().getName(),
                e.getAssets().getAcquisition().getName(),
                e.getAssets().getAssetCategory().getAssetType().getName(),
                e.getAssets().getAssetCategory().getName(),
                e.getAssets().getDescription(),
                e.getBrand(),
                e.getModel(),
                e.getColor(),
                e.getSerialNumber(),
                e.getYear(),
                e.getAssets().getCurrency(),
                e.getAssets().getCurrentValue(),
                e.getAssets().getCurrentValueUpdatedAt(),
                assetImageService.getImagesByAssetId(assets.getId()),
                assetDocumentService.getDocumentByAssetId(assets.getId()),
                e.getCreatedAt(),
                e.getUpdatedAt()
        );
    }

    private ElectronicSearchResponse toSearchResponse(Electronics e){
        Assets assets = e.getAssets();

        return new ElectronicSearchResponse(
                e.getId(),
                e.getAssets().getId(),
                e.getAssets().getName(),
                e.getAssets().getAssetCategory().getAssetType().getName(),
                e.getAssets().getAssetCategory().getName(),
                e.getBrand(),
                assetImageService.getPrimaryImageByAssetId(assets.getId()),
                e.getAssets().getCurrency(),
                e.getAssets().getCurrentValue()
        );
    }
}
