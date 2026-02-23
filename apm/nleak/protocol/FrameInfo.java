package com.xunmeng.pinduoduo.apm.nleak.protocol;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class FrameInfo {
    @SerializedName("imageUuid")
    public String imageUuid;
    @SerializedName("objectName")
    public String objectName;
    @SerializedName("offset")
    public long offset;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FrameInfo frameInfo = (FrameInfo) obj;
        return this.offset == frameInfo.offset && this.imageUuid == frameInfo.imageUuid && l.R(this.objectName, frameInfo.objectName);
    }

    public int hashCode() {
        int i;
        int hashCode = Long.valueOf(this.offset).hashCode() * 31;
        int i2 = 0;
        if (TextUtils.isEmpty(this.imageUuid)) {
            i = 0;
        } else {
            i = l.i(this.imageUuid);
        }
        int i3 = (hashCode + i) * 31;
        if (!TextUtils.isEmpty(this.objectName)) {
            i2 = l.i(this.objectName);
        }
        return i3 + i2;
    }

    public String toString() {
        return Long.toHexString(this.offset) + " " + this.objectName;
    }

    public FrameInfo(long j, String str) {
        this.offset = j;
        this.objectName = str;
    }

    public FrameInfo(long j, String str, String str2) {
        this.offset = j;
        this.imageUuid = str;
        this.objectName = str2;
    }

    public FrameInfo() {
    }
}
