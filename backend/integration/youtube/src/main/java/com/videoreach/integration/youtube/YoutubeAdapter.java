package com.videoreach.integration.youtube;

import org.springframework.stereotype.Component;

@Component
public class YoutubeAdapter {

    public String getPlatformName() {
        return "youtube";
    }
}
