package mosaic.mvp.mosaichandler.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SysStatus {
    private long onboard_control_sensors_present;
    private long onboard_control_sensors_enabled;
    private long onboard_control_sensors_health;
    private int load;
    private int voltage_battery;
    private int current_battery;
    private int battery_remaining;
    private int drop_rate_comm;
    private int errors_comm;
    private int errors_count1;
    private int errors_count2;
    private int errors_count3;
    private int errors_count4;
}

