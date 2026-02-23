package com.xunmeng.pinduoduo.timeline.extension.entity;

import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class VideoAlbumInfo {
    public List<String> albumTagList;
    public List<VideoAlbumImageInfo> photoInfoList;
    public String ruleId;
    public String title;

    public String toString() {
        return "VideoAlbumInfo{photoInfoList=" + this.photoInfoList + ", ruleId='" + this.ruleId + "'}";
    }
}
