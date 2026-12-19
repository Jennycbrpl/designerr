
package com.designerr.api.designer;

import java.util.List;
import java.util.ArrayList;

public class DesignerProfile {

    private int idDesigner;
    private String displayName;
    private String location;
    private String profileImageUrl;
    private List<String> socialLinks = new ArrayList<>();

    // Constructor
    public DesignerProfile(String displayName, String location, String profileImageUrl) {
        this.displayName = displayName;
        this.location = location;
        this.profileImageUrl = profileImageUrl;
    }

    // Getters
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
}
