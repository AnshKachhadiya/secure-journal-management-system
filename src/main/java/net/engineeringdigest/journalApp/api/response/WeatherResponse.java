package net.engineeringdigest.journalApp.api.response;

import lombok.Data;


@Data
public class WeatherResponse{
    private Current current;

    @Data
    public class Condition{
        private String text;
        private String icon;
        private int code;
    }

    @Data
    public class Current{
        private int last_updated_epoch;
        private String last_updated;
        private double temp_c;
        private double temp_f;
        private double wind_mph;

    }
}

