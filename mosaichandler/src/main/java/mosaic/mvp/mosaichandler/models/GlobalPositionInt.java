package mosaic.mvp.mosaichandler.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GlobalPositionInt {
    private long time_boot_ms;
    private int lat;
    private int lon;
    private int alt;
    private int relative_alt;
    private int vx;
    private int vy;
    private int vz;
    private int hdg;
}

