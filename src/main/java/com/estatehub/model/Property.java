package com.estatehub.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "properties")
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Property name is required")
    private String name;

    @NotBlank(message = "Location is required")
    private String location;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")
    private Long price;

    @NotBlank(message = "Select a property type")
    private String type;

    @NotNull(message = "Bedrooms is required")
    @Min(value = 0, message = "Bedrooms cannot be negative")
    private Integer bedrooms;

    @NotNull(message = "Area is required")
    @Positive(message = "Area must be positive")
    private Integer area;

    @NotBlank(message = "Select a status")
    private String status;

    @NotBlank(message = "Description is required")
    @Column(length = 1000)
    private String description;

    public Property() {}

    public Property(String name, String location, Long price, String type,
                    Integer bedrooms, Integer area, String status, String description) {
        this.name = name; this.location = location; this.price = price; this.type = type;
        this.bedrooms = bedrooms; this.area = area; this.status = status; this.description = description;
    }

    /** Indian grouping: 12000000 -> ₹1,20,00,000 */
    public String getFormattedPrice() {
        if (price == null) return "";
        String s = Long.toString(price);
        if (s.length() <= 3) return "₹" + s;
        String last3 = s.substring(s.length() - 3);
        String rest = s.substring(0, s.length() - 3);
        StringBuilder sb = new StringBuilder();
        while (rest.length() > 2) {
            sb.insert(0, "," + rest.substring(rest.length() - 2));
            rest = rest.substring(0, rest.length() - 2);
        }
        sb.insert(0, rest);
        return "₹" + sb + "," + last3;
    }

    public String getImage() {
        if ("Apartment".equalsIgnoreCase(type)) return "/images/apartment.jpg";
        if ("Villa".equalsIgnoreCase(type)) return "/images/villa.jpg";
        return "/images/house.jpg";
    }

    public String getLargeImage() {
        if ("Apartment".equalsIgnoreCase(type)) return "/images/apartment.jpg";
        if ("Villa".equalsIgnoreCase(type)) return "/images/villa-large.jpg";
        return "/images/house.jpg";
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public Long getPrice() { return price; }
    public void setPrice(Long price) { this.price = price; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Integer getBedrooms() { return bedrooms; }
    public void setBedrooms(Integer bedrooms) { this.bedrooms = bedrooms; }
    public Integer getArea() { return area; }
    public void setArea(Integer area) { this.area = area; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
