package com.xunmeng.pinduoduo.popup.highlayer.model;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ShowOptions extends ShowModel {
    @SerializedName("alpha_threshold")
    public float alphaThreshold = 0.0f;
    @SerializedName("overlay_navigation_bar")
    public int overlayNavigationBar = 1;
    @SerializedName("overlay_status_bar")
    public int overlayStatusBar = 1;
    @SerializedName("enable_screen_detect")
    public int enableScreenDetect = 1;
    @SerializedName("dispatch_event")
    public int dispatchEvent = 0;
}
