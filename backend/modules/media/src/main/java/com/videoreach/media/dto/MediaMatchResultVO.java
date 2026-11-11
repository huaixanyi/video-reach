package com.videoreach.media.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class MediaMatchResultVO implements Serializable {

    private String visualQuery;
    private String shotType;
    private List<MediaSliceMatchVO> matchedSlices = new ArrayList<>();
    private List<MediaAssetMatchVO> matchedAssets = new ArrayList<>();

    public MediaMatchResultVO() {}

    public String getVisualQuery() { return visualQuery; }
    public void setVisualQuery(String visualQuery) { this.visualQuery = visualQuery; }

    public String getShotType() { return shotType; }
    public void setShotType(String shotType) { this.shotType = shotType; }

    public List<MediaSliceMatchVO> getMatchedSlices() { return matchedSlices; }
    public void setMatchedSlices(List<MediaSliceMatchVO> matchedSlices) { this.matchedSlices = matchedSlices; }

    public List<MediaAssetMatchVO> getMatchedAssets() { return matchedAssets; }
    public void setMatchedAssets(List<MediaAssetMatchVO> matchedAssets) { this.matchedAssets = matchedAssets; }
}
