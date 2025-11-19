package _27834.q3;

import java.time.LocalDate;

public class TaxAuthority extends Entity {
    private String authorityName;
    private String region;
    private String email;

    public TaxAuthority(LocalDate createdDate, LocalDate updatedDate,
                        String authorityName, String region, String email) {
        super(27834, createdDate, updatedDate);
        this.authorityName = authorityName;
        this.region = region;
        this.email = email;
    }

    public String getAuthorityName() { return authorityName; }
    public String getRegion() { return region; }
    public String getEmail() { return email; }
}
