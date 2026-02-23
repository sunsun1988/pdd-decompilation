package com.xunmeng.pinduoduo.pddplaycontrol.data;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PlayInfo implements Serializable {
    @SerializedName(alternate = {"h264_rtc_list"}, value = "h264RtcList")
    private List<LivePlayUrlEntity> h264RtcList;
    @SerializedName(alternate = {"h265_rtc_list"}, value = "h265RtcList")
    private List<LivePlayUrlEntity> h265RtcList;
    @SerializedName(alternate = {"h265_url_list"}, value = "h265UrlList")
    private List<LivePlayUrlEntity> h265UrlList;
    @SerializedName(alternate = {"if_adaptive_bps"}, value = "ifAdaptiveBPS")
    private boolean ifAdaptiveBPS;
    @SerializedName(alternate = {"if_h265"}, value = "ifH265")
    private boolean ifH265;
    @SerializedName(alternate = {"if_smart_select"}, value = "ifSmartSelect")
    private boolean ifResolutionSmartSelect;
    @SerializedName(alternate = {"if_soft_h265"}, value = "ifSoftH265")
    private boolean ifSoftH265;
    @SerializedName(alternate = {"play_url_list"}, value = "playUrlList")
    private List<LivePlayUrlEntity> playUrlList;
    @SerializedName(alternate = {"room_id"}, value = "roomId")
    private String roomId;
    @SerializedName(alternate = {"rtc_play"}, value = "rtcPlay")
    private boolean rtcPlay;
    @SerializedName(alternate = {"show_id"}, value = "showId")
    private String showId;
    @SerializedName(alternate = {"switch_quality"}, value = "switchQuality")
    private boolean switchQuality;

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

    public String getRoomId() {
        return this.roomId;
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

    public boolean isSwitchQuality() {
        return this.switchQuality;
    }

    public void setH264RtcList(List<LivePlayUrlEntity> list) {
        this.h264RtcList = list;
    }

    public void setH265RtcList(List<LivePlayUrlEntity> list) {
        this.h265RtcList = list;
    }

    public void setH265UrlList(List<LivePlayUrlEntity> list) {
        this.h265UrlList = list;
    }

    public void setIfAdaptiveBPS(boolean z) {
        this.ifAdaptiveBPS = z;
    }

    public void setIfH265(boolean z) {
        this.ifH265 = z;
    }

    public void setIfResolutionSmartSelect(boolean z) {
        this.ifResolutionSmartSelect = z;
    }

    public void setIfSoftH265(boolean z) {
        this.ifSoftH265 = z;
    }

    public void setPlayUrlList(List<LivePlayUrlEntity> list) {
        this.playUrlList = list;
    }

    public void setRoomId(String str) {
        this.roomId = str;
    }

    public void setRtcPlay(boolean z) {
        this.rtcPlay = z;
    }

    public void setShowId(String str) {
        this.showId = str;
    }

    public void setSwitchQuality(boolean z) {
        this.switchQuality = z;
    }
}
