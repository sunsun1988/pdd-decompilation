package com.xunmeng.pinduoduo.popup.base;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PopupIdentity {
    @SerializedName("global_id")
    public long globalId;
    @SerializedName("module")
    public String module;

    public boolean equals(Object obj) {
        if (!(obj instanceof PopupIdentity)) {
            return false;
        }
        PopupIdentity popupIdentity = (PopupIdentity) obj;
        if (this.globalId != popupIdentity.globalId || !TextUtils.equals(this.module, popupIdentity.module)) {
            return false;
        }
        return true;
    }

    public String getPopupName() {
        return this.globalId + "@" + this.module;
    }

    public String getPopupNameForPMM() {
        return this.globalId + "::" + this.module;
    }

    @Deprecated
    public String getReadableKey() {
        return getPopupName();
    }

    public int hashCode() {
        return l.i(getPopupName());
    }
}
