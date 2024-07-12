package ir.ac.kntu;

public enum AdminType {
    Manager("Manager"),
    MassageSupporter("Support");
    private String description;

    AdminType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public static AdminType fromDescription(String description) {
        for (AdminType adminType : AdminType.values()) {
            if (adminType.getDescription().equals(description)) {
                return adminType;
            }
        }
        throw new IllegalArgumentException("No enum constant with description " + description);
    }

}