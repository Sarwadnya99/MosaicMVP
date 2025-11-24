package mosaic.mvp.mosaichandler.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GpsRawInt {
    private long time_usec;
    private int fix_type;
    private int lat;
    private int lon;
    private int alt;
    private int eph;
    private int epv;
    private int vel;
    private int cog;
    private int satellites_visible;
    private int alt_ellipsoid;
    private int h_acc;
    private int v_acc;
    private int vel_acc;
    private int hdg_acc;
    private int yaw;
}

