package ir.ac.kntu;

import java.util.Date;

public class Support{
    private String supportRequest;
    private Date date;
    private User user;
    private SupportType supportType;
    public Support(String supportRequest, Date date, User user, SupportType supportType){
        setSupportRequest(supportRequest);
        setDate(date);
        setUser(user);
        setSupportType(supportType);
    }

    @Override
    public String toString() {
        return "Support Massage from " + user.getFirstName() + " " + user.getLastName() + "\n Massage: " + getSupportRequest() + "\nDate: " + getDate();
    }

    // setters and getters
    public void setDate(Date date) {
        this.date = date;
    }

    public void setSupportRequest(String supportRequest) {
        this.supportRequest = supportRequest;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getSupportRequest() {
        return supportRequest;
    }

    public User getUser(User user) {
        return this.user;
    }

    public Date getDate() {
        return date;
    }

    public SupportType getSupportType() {
        return supportType;
    }

    public void setSupportType(SupportType supportType) {
        this.supportType = supportType;
    }
}