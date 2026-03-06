package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {

    /**
     * The name of the city.
     */
    private String city;

    /**
     * The name of the province.
     */
    private String province;

    /**
     * Creates a City with the given city name and province.
     *
     * @param city     the name of the city
     * @param province the name of the province
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city.
     *
     * @return the city name
     */
    public String getCityName() {
        return this.city;
    }

    /**
     * Returns the name of the province.
     *
     * @return the province name
     */
    public String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city to another by city name.
     *
     * @param o the other city to compare to
     * @return a negative integer, zero, or positive integer as this city's name
     *         is less than, equal to, or greater than the other's
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName());
    }

    /**
     * Indicates whether some other object is equal to this city (same city and province names).
     *
     * @param o the reference object with which to compare
     * @return true if this city is equal to the argument; false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City city1 = (City) o;
        return java.util.Objects.equals(city, city1.city) && java.util.Objects.equals(province, city1.province);
    }

    /**
     * Returns a hash code for this city based on city and province names.
     *
     * @return a hash code value for this city
     */
    @Override
    public int hashCode() {
        return java.util.Objects.hash(city, province);
    }
}
