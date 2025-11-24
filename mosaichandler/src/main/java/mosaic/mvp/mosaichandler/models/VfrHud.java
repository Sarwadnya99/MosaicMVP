package mosaic.mvp.mosaichandler.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VfrHud {
    private double airspeed;
    private double groundspeed;
    private int heading;
    private int throttle;
    private double alt;
    private double climb;
}

