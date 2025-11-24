package mosaic.mvp.mosaichandler.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BatteryStatus {
    private int id;
    private int battery_function;
    private int type;
    private int temperature;
    private List<Integer> voltages;
    private int current_battery;
    private int current_consumed;
    private int energy_consumed;
    private int battery_remaining;
    private int time_remaining;
    private int charge_state;
    private List<Integer> voltages_ext;
    private int mode;
    private int fault_bitmask;
}

