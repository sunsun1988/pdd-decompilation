package com.xunmeng.pinduoduo.popup.base;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pddplaycontrol.data.LivePlayUrlEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class Frame {
    @SerializedName("height")
    public int height;
    @SerializedName("width")
    public int width;
    @SerializedName(LivePlayUrlEntity.PLUS_SIGN)
    public int x;
    @SerializedName("y")
    public int y;

    public boolean contains(int i, int i2) {
        int i3;
        int i4 = this.x;
        if (i >= i4 && i <= i4 + this.width && i2 >= (i3 = this.y) && i2 <= i3 + this.height) {
            return true;
        }
        return false;
    }

    public Frame(int i, int i2, int i3, int i4) {
        this.x = i;
        this.y = i2;
        this.width = i3;
        this.height = i4;
    }

    public Frame() {
    }
}
