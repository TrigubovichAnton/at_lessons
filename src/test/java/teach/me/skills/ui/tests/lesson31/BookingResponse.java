package teach.me.skills.ui.tests.lesson31;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class BookingResponse {
    private String firstname,
                    lastname;
    private int totalprice;
    private boolean depositpaid;
    private BookingDates bookingdates;

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class BookingDates{
     private  String checkin,
                    checkout;
    }

}


