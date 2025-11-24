package mosaic.mvp.mosaichandler.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import mosaic.mvp.mosaichandler.models.MosaicHandlerInput;

@RestController
public class MosaicHandlerController {
    @GetMapping("/mosaic")
    public String getMosaic() {
        return "Welcome to Mosaic! The one place stop for all your Military Grade AI needs!";
    }
    @PostMapping("/mosaic")
    public String postMosaic(@RequestBody MosaicHandlerInput request) {
        return "Welcome to Mosaic! The one place stop for all your Military Grade AI needs! This is the post response";
    }
}
