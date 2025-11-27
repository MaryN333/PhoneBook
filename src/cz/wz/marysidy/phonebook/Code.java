package cz.wz.marysidy.phonebook;

public class Code {
    private String countryCode;
    private String cityCode;
    private String countryName;
    private String cityName;


    public Code(String countryCode, String cityCode, String countryName, String cityName) {
        this.countryCode = countryCode;
        this.cityCode = cityCode;
        this.countryName = countryName;
        this.cityName = cityName;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public String getCityCode() {
        return cityCode;
    }

    public String getCountryName() {
        return countryName;
    }

    public String getCityName() {
        return cityName;
    }

    @Override
    public String toString() {
        return cityCode != null ?
                "(" + countryCode + ") " + cityCode + " "
                : "(" + countryCode + ") ";
    }
}