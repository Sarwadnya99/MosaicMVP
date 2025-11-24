package mosaic.mvp.mosaichandler.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MosaicHandlerInput {
    @JsonProperty("ATTITUDE")
    private Attitude attitude;
    @JsonProperty("GLOBAL_POSITION_INT")
    private GlobalPositionInt globalPositionInt;
    @JsonProperty("VFR_HUD")
    private VfrHud vfrHud;
    @JsonProperty("SYS_STATUS")
    private SysStatus sysStatus;
    @JsonProperty("GPS_RAW_INT")
    private GpsRawInt gpsRawInt;
    @JsonProperty("BATTERY_STATUS")
    private BatteryStatus batteryStatus;
    @JsonProperty("HEARTBEAT")
    private Heartbeat heartbeat;
}
