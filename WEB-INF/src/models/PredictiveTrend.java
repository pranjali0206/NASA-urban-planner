package models;

public class PredictiveTrend {
    private Integer trendId;
    private Location location;
    private String riskType;    // values: air_quality, water_security, green_cover, heat_island, infrastructure
    private Integer forecastYear;
    private Double forecastValue;
    private String modelUsed;

    // --- Getters and Setters ---
    public Integer getTrendId() {
        return trendId;
    }
    public void setTrendId(Integer trendId) {
        this.trendId = trendId;
    }

    public Location getLocation() {
        return location;
    }
    public void setLocation(Location location) {
        this.location = location;
    }

    public String getRiskType() {
        return riskType;
    }
    public void setRiskType(String riskType) {
        this.riskType = riskType;
    }

    public Integer getForecastYear() {
        return forecastYear;
    }
    public void setForecastYear(Integer forecastYear) {
        this.forecastYear = forecastYear;
    }

    public Double getForecastValue() {
        return forecastValue;
    }
    public void setForecastValue(Double forecastValue) {
        this.forecastValue = forecastValue;
    }

    public String getModelUsed() {
        retur
