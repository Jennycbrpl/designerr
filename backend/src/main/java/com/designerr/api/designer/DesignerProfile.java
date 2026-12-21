
package com.designerr.api.designer;

import java.util.List;
import java.util.ArrayList;
// Importes nuevos
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ElementCollection;

@Entity
@Table(name = "designer_profiles")
public class DesignerProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idDesigner;
    private String displayName;
    private String location;
    private String profileImageUrl;
    @ElementCollection
    private List<String> socialLinks = new ArrayList<>();

    // Constructor
    public DesignerProfile(String displayName, String location, String profileImageUrl) {
        this.displayName = displayName;
        this.location = location;
        this.profileImageUrl = profileImageUrl;
    }

    // Getters
    public int getIdDesigner() {
    return idDesigner;
    }

    public String getProfileImageUrl() {
    return profileImageUrl;
    }
    public String getDisplayName() {
        return displayName;
    }

    public String getLocation() {
        return location;
    }

    // Setters
    public void setLocation(String location) {
        this.location = location;
    }

    // Social links
    public void addSocialLink(String socialLink) {
        socialLinks.add(socialLink);
    }

    public List<String> getSocialLinks() {
        return List.copyOf(socialLinks);
    }
    // Agregando constructor vacio
    protected DesignerProfile() {
        // Requerido por JPA
}
}
