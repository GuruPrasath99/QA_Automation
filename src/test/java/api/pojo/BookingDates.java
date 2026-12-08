package api.pojo;

public class BookingDates {

    private String checkin;     // format: yyyy-MM-dd
    private String checkout;

    public BookingDates() { }                        // needed for deserialization

    public BookingDates(String checkin, String checkout) {
        this.checkin = checkin;
        this.checkout = checkout;
    }

    public String getCheckin() { return checkin; }
    public void setCheckin(String checkin) { this.checkin = checkin; }

    public String getCheckout() { return checkout; }
    public void setCheckout(String checkout) { this.checkout = checkout; }
}