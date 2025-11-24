package mosaic.mvp.mosaichandler.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Heartbeat {
    private int type;
    private int autopilot;
    private int base_mode;
    private int custom_mode;
    private int system_status;
    private int mavlink_version;
}

