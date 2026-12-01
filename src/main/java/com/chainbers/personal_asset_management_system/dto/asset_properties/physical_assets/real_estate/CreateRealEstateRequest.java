package com.chainbers.personal_asset_management_system.dto.asset_properties.physical_assets.real_estate;

import com.chainbers.personal_asset_management_system.dto.asset_files.documents.CreateAssetDocumentRequest;
import com.chainbers.personal_asset_management_system.dto.asset_files.images.CreateAssetImageRequest;
import com.chainbers.personal_asset_management_system.dto.assets.CreateAssetsRequest;
import com.chainbers.personal_asset_management_system.entity.asset_properties.physical_assets.real_estate.PropertySizeUnit;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Currency;

public record CreateRealEstateRequest(
        @Valid @NotNull(message = "Asset is required.")
        CreateAssetsRequest asset,

        @Valid
        CreateAssetImageRequest images,

        @Valid
        CreateAssetDocumentRequest documents,

        @NotBlank(message = "Address of real estate is required.")
        @Size(max = 255, message = "Address of real estate exceeds limit.")
        String address,

        @NotNull(message = "Number of bedrooms is required.")
        @Min(value = 0, message = "Number of Bedrooms cannot be less than 0.")
        Integer numberBedrooms,

        @NotNull(message = "Number of bathrooms is required.")
        @Min(value = 0, message = "Number of Bathrooms cannot be less than 0.")
        Integer numberBathrooms,

        @Min(value = 0, message = "Number of Units cannot be less than 0.")
        Integer numberUnits,

        @Digits(integer = 10, fraction = 2, message = "Property size exceeds limit.")
        @DecimalMin(value = "0.00", message = "Property size cannot be negative.")
        BigDecimal propertySize,

        PropertySizeUnit propertySizeUnit,

        Currency constructionCostCurrency,

        @Digits(integer = 17, fraction = 2, message = "Construction cost exceeds limit.")
        @DecimalMin(value = "0.00", message = "Construction cost cannot be negative.")
        BigDecimal constructionCost,

        LocalDate constructionCompletionDate,

        Currency rentalIncomeCurrency,

        @Digits(integer = 17, fraction = 2, message = "Rental income exceeds limit.")
        @DecimalMin(value = "0.00", message = "Rental income cannot be negative.")
        BigDecimal rentalIncome

) {
}
