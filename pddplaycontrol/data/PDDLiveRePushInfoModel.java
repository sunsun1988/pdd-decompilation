package com.xunmeng.pinduoduo.pddplaycontrol.data;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.component.monitor.annotation.Required;
import java.io.Serializable;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PDDLiveRePushInfoModel implements Serializable {
    @SerializedName("h264LasList")
    private String h264LasList;
    @SerializedName("h264RtcList")
    private List<LivePlayUrlEntity> h264RtcList;
    @SerializedName("h265RtcList")
    private List<LivePlayUrlEntity> h265RtcList;
    @SerializedName("h265UrlList")
    @Required
    private List<LivePlayUrlEntity> h265UrlList;
    @SerializedName("ifAdaptiveBPS")
    private boolean ifAdaptiveBPS;
    @SerializedName("ifH265")
    private boolean ifH265;
    @SerializedName("ifResolutionSmartSelect")
    private boolean ifResolutionSmartSelect;
    @SerializedName("ifSoftH265")
    private boolean ifSoftH265;
    @SerializedName("playUrlList")
    @Required
    private List<LivePlayUrlEntity> playUrlList;
    @SerializedName("rtcPlay")
    private boolean rtcPlay;
    @SerializedName("show_id")
    @Required
    private String showId;

    public boolean existH265Url() {
        List<LivePlayUrlEntity> list;
        List<LivePlayUrlEntity> list2 = this.h265UrlList;
        if ((list2 != null && !list2.isEmpty()) || ((list = this.h265RtcList) != null && !list.isEmpty())) {
            return true;
        }
        return false;
    }

    public boolean existRtcUrl() {
        List<LivePlayUrlEntity> list;
        List<LivePlayUrlEntity> list2 = this.h264RtcList;
        if ((list2 != null && !list2.isEmpty()) || ((list = this.h265RtcList) != null && !list.isEmpty())) {
            return true;
        }
        return false;
    }

    public String getH264LasList() {
        return this.h264LasList;
    }

    public List<LivePlayUrlEntity> getH264RtcList() {
        return this.h264RtcList;
    }

    public List<LivePlayUrlEntity> getH265RtcList() {
        return this.h265RtcList;
    }

    public List<LivePlayUrlEntity> getH265UrlList() {
        return this.h265UrlList;
    }

    public List<LivePlayUrlEntity> getPlayUrlList() {
        return this.playUrlList;
    }

    public String getShowId() {
        return this.showId;
    }

    public boolean isIfAdaptiveBPS() {
        return this.ifAdaptiveBPS;
    }

    public boolean isIfH265() {
        return this.ifH265;
    }

    public boolean isIfResolutionSmartSelect() {
        return this.ifResolutionSmartSelect;
    }

    public boolean isIfSoftH265() {
        return this.ifSoftH265;
    }

    public boolean isRtcPlay() {
        return this.rtcPlay;
    }

    public void setH264LasList(String str) {
        this.h264LasList = str;
    }

    public void setH264RtcList(List<LivePlayUrlEntity> list) {
        this.h264RtcList = list;
    }

    public void setH265RtcList(List<LivePlayUrlEntity> list) {
        this.h265RtcList = list;
    }

    public void setIfAdaptiveBPS(boolean z) {
        this.ifAdaptiveBPS = z;
    }

    public void setRtcPlay(boolean z) {
        this.rtcPlay = z;
    }
}
