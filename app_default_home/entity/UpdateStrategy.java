package com.xunmeng.pinduoduo.app_default_home.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class UpdateStrategy implements Serializable {
    @SerializedName("allow_dynamic")
    private Boolean allowDynamic;
    @SerializedName("allow_flash")
    private Boolean allowFlash;
    @SerializedName("allow_top")
    private Boolean allowTop;
    @SerializedName("buffer")
    private int buffer;
    @SerializedName("experience_switch")
    private String experienceSwitch;
    @SerializedName("refresh_module")
    private String refreshModule;
    @SerializedName("replace_all_list_id")
    private String replaceAllListId;
    @SerializedName("dy")
    private boolean sAllowDynamic;
    @SerializedName("fl")
    private boolean sAllowFlash;
    @SerializedName("to")
    private boolean sAllowTop;
    @SerializedName("re_id")
    private String sReplaceAllListId;
    @SerializedName("ty")
    private int sType;
    @SerializedName("type")
    private String type;

    public boolean getExperienceSwitch(int i) {
        String str = this.experienceSwitch;
        if (str == null) {
            return false;
        }
        List asList = Arrays.asList(l.k(str, ","));
        if (i < 0 || i >= l.u(asList)) {
            return false;
        }
        return l.R("1", l.y(asList, i));
    }

    public String getRefreshModule() {
        String str = this.refreshModule;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String getReplaceAllListId() {
        if (TextUtils.isEmpty(this.replaceAllListId)) {
            if (TextUtils.isEmpty(this.sReplaceAllListId)) {
                return com.pushsdk.a.d;
            }
            return this.sReplaceAllListId;
        }
        return this.replaceAllListId;
    }

    public String getType() {
        if (TextUtils.isEmpty(this.type)) {
            int i = this.sType;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return com.pushsdk.a.d;
                    }
                    return "keep_origin";
                }
                return "replace_unexposed";
            }
            return "replace_all";
        }
        return this.type;
    }

    public boolean isAllowDynamic() {
        Boolean bool = this.allowDynamic;
        if (bool == null) {
            return this.sAllowDynamic;
        }
        return p.g(bool);
    }

    public boolean isAllowFlash() {
        Boolean bool = this.allowFlash;
        if (bool == null) {
            return this.sAllowFlash;
        }
        return p.g(bool);
    }

    public boolean isAllowTop() {
        Boolean bool = this.allowTop;
        if (bool == null) {
            return this.sAllowTop;
        }
        return p.g(bool);
    }

    public String toString() {
        return "UpdateStrategy{allowFlash=" + isAllowFlash() + ", allowDynamic=" + isAllowDynamic() + ", type='" + getType() + "', buffer=" + this.buffer + ", replaceAllListId='" + getReplaceAllListId() + "', refreshModule='" + this.refreshModule + "', allowTop=" + isAllowTop() + ", experienceSwitch='" + this.experienceSwitch + "'}";
    }

    public int getBuffer() {
        return this.buffer;
    }
}
