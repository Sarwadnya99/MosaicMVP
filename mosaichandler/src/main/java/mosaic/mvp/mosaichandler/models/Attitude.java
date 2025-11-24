package mosaic.mvp.mosaichandler.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Attitude {
    private long time_boot_ms;
    private double roll;
    private double pitch;
    private double yaw;
    private double rollspeed;
    private double pitchspeed;
    private double yawspeed;
}

