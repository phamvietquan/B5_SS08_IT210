package com.example.b5_ss08_it210.dto;



import com.example.b5_ss08_it210.validation.annotation.DateValid;
import com.example.b5_ss08_it210.validation.annotation.FutureOrPresentCustom;
import com.example.b5_ss08_it210.validation.annotation.PriceValid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@PriceValid
@DateValid
public class TourDto {

    @NotBlank(message = "Không được để trống")
    private String tourCode;

    @Min(value = 1, message = "Giá phải > 0")
    private double adultPrice;

    @Min(value = 1, message = "Giá phải > 0")
    private double childPrice;

    @NotNull(message = "Không được để trống")
    @FutureOrPresentCustom
    private LocalDate startDate;

    @NotNull(message = "Không được để trống")
    private LocalDate endDate;

    public String getTourCode() { return tourCode; }
    public void setTourCode(String tourCode) { this.tourCode = tourCode; }

    public double getAdultPrice() { return adultPrice; }
    public void setAdultPrice(double adultPrice) { this.adultPrice = adultPrice; }

    public double getChildPrice() { return childPrice; }
    public void setChildPrice(double childPrice) { this.childPrice = childPrice; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
}
