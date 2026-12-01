package com.chainbers.personal_asset_management_system.config.data_seeds.assets_properties;

import com.chainbers.personal_asset_management_system.dto.asset_properties.physical_assets.real_estate.CreateRealEstateRequest;
import com.chainbers.personal_asset_management_system.dto.assets.CreateAssetsRequest;
import com.chainbers.personal_asset_management_system.entity.asset_properties.physical_assets.real_estate.PropertySizeUnit;
import com.chainbers.personal_asset_management_system.entity.user.User;
import com.chainbers.personal_asset_management_system.service.assets_properties.physical_assets.real_estate.RealEstateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Currency;
import java.util.List;

@Component
@RequiredArgsConstructor
public class RealEstateSeeder {

    private final RealEstateService realEstateService;

    private static final Currency UGX = Currency.getInstance("UGX");
    private static final Currency USD = Currency.getInstance("USD");

    public void seedRealEstate(User user) {

        List<CreateRealEstateRequest> properties = List.of(

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Residential House - Muyenga",
                                "Four-bedroom residential house in Muyenga.",
                                "Real Estate", "Purchased", UGX,
                                BigDecimal.valueOf(850_000_000)
                        ),
                        null, null, "Muyenga, Kampala",
                        4, 3, 1, BigDecimal.valueOf(350),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(450_000_000),
                        LocalDate.of(2018, 6, 15),
                        UGX, BigDecimal.valueOf(5_000_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Rental Apartments - Ntinda",
                                "Residential apartment block with multiple rental units.",
                                "Real Estate", "Built", UGX,
                                BigDecimal.valueOf(1_500_000_000L)
                        ),
                        null, null, "Ntinda, Kampala",
                        12, 12, 12, BigDecimal.valueOf(600),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(900_000_000),
                        LocalDate.of(2020, 3, 20),
                        UGX, BigDecimal.valueOf(18_000_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Family Home - Kira",
                                "Three-bedroom family home in a residential neighbourhood.",
                                "Real Estate", "Purchased", UGX,
                                BigDecimal.valueOf(420_000_000)
                        ),
                        null, null, "Kira, Wakiso",
                        3, 2, 1, BigDecimal.valueOf(250),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(280_000_000),
                        LocalDate.of(2016, 9, 10),
                        UGX, BigDecimal.valueOf(2_500_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Commercial Office Building - Nakasero",
                                "Commercial office building in Kampala's central business district.",
                                "Real Estate", "Purchased", UGX,
                                BigDecimal.valueOf(3_500_000_000L)
                        ),
                        null, null, "Nakasero, Kampala",
                        0, 0, 8, BigDecimal.valueOf(1200),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(2_000_000_000L),
                        LocalDate.of(2015, 4, 12),
                        UGX, BigDecimal.valueOf(35_000_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Residential House - Entebbe",
                                "Three-bedroom house near Entebbe town.",
                                "Real Estate", "Inherited", UGX,
                                BigDecimal.valueOf(550_000_000)
                        ),
                        null, null, "Entebbe, Wakiso",
                        3, 2, 1, BigDecimal.valueOf(300),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(250_000_000),
                        LocalDate.of(2012, 7, 5),
                        UGX, BigDecimal.valueOf(3_000_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Rental Units - Kisaasi",
                                "Six-unit residential rental property.",
                                "Real Estate", "Built", UGX,
                                BigDecimal.valueOf(780_000_000)
                        ),
                        null, null, "Kisaasi, Kampala",
                        12, 12, 6, BigDecimal.valueOf(450),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(500_000_000),
                        LocalDate.of(2019, 2, 18),
                        UGX, BigDecimal.valueOf(9_000_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Residential Plot - Lubowa",
                                "Residential land intended for future development.",
                                "Real Estate", "Purchased", UGX,
                                BigDecimal.valueOf(300_000_000)
                        ),
                        null, null, "Lubowa, Wakiso",
                        0, 0, 0, BigDecimal.valueOf(1000),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.ZERO,
                        null,
                        UGX, BigDecimal.ZERO
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Retail Shops - Bweyogerere",
                                "Commercial property containing multiple retail shops.",
                                "Real Estate", "Built", UGX,
                                BigDecimal.valueOf(950_000_000)
                        ),
                        null, null, "Bweyogerere, Wakiso",
                        0, 0, 10, BigDecimal.valueOf(500),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(650_000_000),
                        LocalDate.of(2021, 8, 14),
                        UGX, BigDecimal.valueOf(12_000_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Residential House - Kololo",
                                "Luxury four-bedroom residential property.",
                                "Real Estate", "Purchased", UGX,
                                BigDecimal.valueOf(2_800_000_000L)
                        ),
                        null, null, "Kololo, Kampala",
                        4, 4, 1, BigDecimal.valueOf(700),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(1_500_000_000L),
                        LocalDate.of(2017, 11, 25),
                        UGX, BigDecimal.valueOf(15_000_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Apartment - Naalya",
                                "Two-bedroom apartment in a residential development.",
                                "Real Estate", "Gifted", UGX,
                                BigDecimal.valueOf(280_000_000)
                        ),
                        null, null, "Naalya, Wakiso",
                        2, 2, 1, BigDecimal.valueOf(120),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(180_000_000),
                        LocalDate.of(2022, 5, 10),
                        UGX, BigDecimal.valueOf(1_800_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Residential House - Mbarara",
                                "Four-bedroom family home in Mbarara.",
                                "Real Estate", "Purchased", UGX,
                                BigDecimal.valueOf(380_000_000)
                        ),
                        null, null, "Kakoba, Mbarara",
                        4, 3, 1, BigDecimal.valueOf(400),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(240_000_000),
                        LocalDate.of(2014, 3, 16),
                        UGX, BigDecimal.valueOf(2_000_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Commercial Warehouse - Namanve",
                                "Industrial warehouse suitable for storage and distribution.",
                                "Real Estate", "Built", UGX,
                                BigDecimal.valueOf(1_800_000_000L)
                        ),
                        null, null, "Namanve Industrial Park, Mukono",
                        0, 0, 1, BigDecimal.valueOf(2500),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(1_200_000_000L),
                        LocalDate.of(2020, 10, 1),
                        UGX, BigDecimal.valueOf(20_000_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Residential House - Mukono",
                                "Three-bedroom residential house.",
                                "Real Estate", "Purchased", UGX,
                                BigDecimal.valueOf(260_000_000)
                        ),
                        null, null, "Mukono Town, Mukono",
                        3, 2, 1, BigDecimal.valueOf(280),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(170_000_000),
                        LocalDate.of(2015, 6, 22),
                        UGX, BigDecimal.valueOf(1_500_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Rental Apartments - Makerere",
                                "Student accommodation apartments near Makerere University.",
                                "Real Estate", "Built", UGX,
                                BigDecimal.valueOf(1_100_000_000L)
                        ),
                        null, null, "Makerere, Kampala",
                        10, 10, 10, BigDecimal.valueOf(550),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(700_000_000),
                        LocalDate.of(2019, 1, 15),
                        UGX, BigDecimal.valueOf(15_000_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Residential Land - Wakiso",
                                "Undeveloped residential land.",
                                "Real Estate", "Inherited", UGX,
                                BigDecimal.valueOf(180_000_000)
                        ),
                        null, null, "Wakiso Town, Wakiso",
                        0, 0, 0, BigDecimal.valueOf(800),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.ZERO,
                        null,
                        UGX, BigDecimal.ZERO
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Guest House - Jinja",
                                "Guest house with multiple accommodation rooms.",
                                "Real Estate", "Created", UGX,
                                BigDecimal.valueOf(900_000_000)
                        ),
                        null, null, "Main Street, Jinja",
                        15, 15, 15, BigDecimal.valueOf(900),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(600_000_000),
                        LocalDate.of(2018, 12, 5),
                        UGX, BigDecimal.valueOf(10_000_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Residential House - Fort Portal",
                                "Three-bedroom residential home.",
                                "Real Estate", "Purchased", UGX,
                                BigDecimal.valueOf(320_000_000)
                        ),
                        null, null, "Fort Portal City",
                        3, 2, 1, BigDecimal.valueOf(350),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(200_000_000),
                        LocalDate.of(2016, 4, 20),
                        UGX, BigDecimal.valueOf(1_800_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Retail Complex - Gulu",
                                "Commercial retail building with several shops.",
                                "Real Estate", "Built", UGX,
                                BigDecimal.valueOf(1_200_000_000L)
                        ),
                        null, null, "Gulu City",
                        0, 0, 12, BigDecimal.valueOf(850),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(800_000_000),
                        LocalDate.of(2021, 6, 30),
                        UGX, BigDecimal.valueOf(14_000_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Residential House - Bugolobi",
                                "Three-bedroom residential property.",
                                "Real Estate", "Purchased", UGX,
                                BigDecimal.valueOf(650_000_000)
                        ),
                        null, null, "Bugolobi, Kampala",
                        3, 3, 1, BigDecimal.valueOf(300),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(350_000_000),
                        LocalDate.of(2017, 2, 10),
                        UGX, BigDecimal.valueOf(4_500_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Residential House - Kyanja",
                                "Four-bedroom residential house.",
                                "Real Estate", "Purchased", UGX,
                                BigDecimal.valueOf(580_000_000)
                        ),
                        null, null, "Kyanja, Kampala",
                        4, 3, 1, BigDecimal.valueOf(320),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(350_000_000),
                        LocalDate.of(2018, 8, 12),
                        UGX, BigDecimal.valueOf(3_500_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Residential House - Kansanga",
                                "Three-bedroom residential property.",
                                "Real Estate", "Purchased", UGX,
                                BigDecimal.valueOf(480_000_000)
                        ),
                        null, null, "Kansanga, Kampala",
                        3, 2, 1, BigDecimal.valueOf(280),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(300_000_000),
                        LocalDate.of(2018, 8, 12),
                        UGX, BigDecimal.valueOf(3_000_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Residential Apartments - Wandegeya",
                                "Student rental apartments near Makerere University.",
                                "Real Estate", "Built", UGX,
                                BigDecimal.valueOf(1_300_000_000L)
                        ),
                        null, null, "Wandegeya, Kampala",
                        14, 14, 14, BigDecimal.valueOf(650),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(850_000_000),
                        LocalDate.of(2020, 2, 15),
                        UGX, BigDecimal.valueOf(17_000_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Residential House - Masaka",
                                "Four-bedroom family home.",
                                "Real Estate", "Inherited", UGX,
                                BigDecimal.valueOf(290_000_000)
                        ),
                        null, null, "Nyendo, Masaka",
                        4, 2, 1, BigDecimal.valueOf(400),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(180_000_000),
                        LocalDate.of(2013, 5, 20),
                        UGX, BigDecimal.valueOf(1_500_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Commercial Property - Mbale",
                                "Commercial building with office and retail space.",
                                "Real Estate", "Purchased", UGX,
                                BigDecimal.valueOf(750_000_000)
                        ),
                        null, null, "Mbale City",
                        0, 0, 6, BigDecimal.valueOf(500),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(450_000_000),
                        LocalDate.of(2019, 7, 10),
                        UGX, BigDecimal.valueOf(8_000_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Residential House - Luzira",
                                "Three-bedroom home in a residential neighbourhood.",
                                "Real Estate", "Gifted", UGX,
                                BigDecimal.valueOf(720_000_000)
                        ),
                        null, null, "Luzira, Kampala",
                        3, 3, 1, BigDecimal.valueOf(350),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(400_000_000),
                        LocalDate.of(2016, 10, 18),
                        UGX, BigDecimal.valueOf(4_000_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Industrial Property - Hoima",
                                "Industrial property with warehouse facilities.",
                                "Real Estate", "Built", UGX,
                                BigDecimal.valueOf(1_600_000_000L)
                        ),
                        null, null, "Hoima City",
                        0, 0, 2, BigDecimal.valueOf(1800),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(1_000_000_000L),
                        LocalDate.of(2022, 4, 15),
                        UGX, BigDecimal.valueOf(16_000_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Residential House - Nansana",
                                "Three-bedroom family home in Nansana.",
                                "Real Estate", "Purchased", UGX,
                                BigDecimal.valueOf(250_000_000)
                        ),
                        null, null, "Nansana, Wakiso",
                        3, 2, 1, BigDecimal.valueOf(250),
                        PropertySizeUnit.SQUARE_METERS,
                        UGX, BigDecimal.valueOf(160_000_000),
                        LocalDate.of(2017, 3, 12),
                        UGX, BigDecimal.valueOf(1_500_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Residential Property - Arua",
                                "Four-bedroom residential property.",
                                "Real Estate", "Built", USD,
                                BigDecimal.valueOf(400_000)
                        ),
                        null, null, "Arua City",
                        4, 3, 1, BigDecimal.valueOf(450),
                        PropertySizeUnit.SQUARE_METERS,
                        USD, BigDecimal.valueOf(280_000),
                        LocalDate.of(2019, 9, 8),
                        USD, BigDecimal.valueOf(1000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Residential Apartments - Kyaliwajjala",
                                "Eight-unit residential rental apartment property.",
                                "Real Estate", "Built", USD,
                                BigDecimal.valueOf(350_000)
                        ),
                        null, null, "Kyaliwajjala, Wakiso",
                        8, 8, 8, BigDecimal.valueOf(500),
                        PropertySizeUnit.SQUARE_METERS,
                        USD, BigDecimal.valueOf(200_000),
                        LocalDate.of(2021, 11, 20),
                        USD, BigDecimal.valueOf(10_000)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Residential House - Gulu",
                                "Three-bedroom residential home in Gulu.",
                                "Real Estate", "Other", USD,
                                BigDecimal.valueOf(230_000)
                        ),
                        null, null, "Gulu City",
                        3, 2, 1, BigDecimal.valueOf(300),
                        PropertySizeUnit.SQUARE_METERS,
                        USD, BigDecimal.valueOf(100_000),
                        LocalDate.of(2015, 12, 10),
                        USD, BigDecimal.valueOf(500)
                ),

                new CreateRealEstateRequest(
                        new CreateAssetsRequest(
                                "Commercial Building - Jinja",
                                "Mixed-use commercial property with rental shops and offices.",
                                "Real Estate", "Created", USD,
                                BigDecimal.valueOf(200_000L)
                        ),
                        null, null, "Jinja City",
                        0, 0, 9, BigDecimal.valueOf(750),
                        PropertySizeUnit.SQUARE_METERS,
                        USD, BigDecimal.valueOf(90_000),
                        LocalDate.of(2020, 6, 25),
                        USD, BigDecimal.valueOf(700)
                )
        );

        properties.forEach(request -> realEstateService.create(request, user.getId()));
    }
}