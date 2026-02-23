package com.xunmeng.pinduoduo.popup.entity.control;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class FloatControl {
    public static final int TYPE_HIDE_WHEN_FULLSCREEN_SHOW = 0;
    public static final int TYPE_INTERRUPT_LOAD = 1;
    public static final int TYPE_NOT_INTERRUPT_LOAD = 0;
    public static final int TYPE_VISIBLE_WHEN_FULLSCREEN_SHOW = 1;
    @SerializedName("keep_visible_when_fullscreen_show")
    private int keepVisibleWhenFullscreenShow = 0;
    @SerializedName("interrupt_load_when_host_invisible")
    private int interruptLoadWhenHostInvisible = 0;
    @SerializedName("consume_back_press")
    private boolean allowConsumeBackPress = false;

    public boolean isHideWhenFullscreenShow() {
        if (this.keepVisibleWhenFullscreenShow == 0) {
            return true;
        }
        return false;
    }

    public void setAllowConsumeBackPress(boolean z) {
        this.allowConsumeBackPress = z;
    }

    public void setKeepVisibleWhenFullscreenShow(int i) {
        this.keepVisibleWhenFullscreenShow = i;
    }

    public int getInterruptLoadWhenHostInvisible() {
        return this.interruptLoadWhenHostInvisible;
    }

    public int getKeepVisibleWhenFullscreenShow() {
        return this.keepVisibleWhenFullscreenShow;
    }

    public boolean isAllowConsumeBackPress() {
        return this.allowConsumeBackPress;
    }
}
