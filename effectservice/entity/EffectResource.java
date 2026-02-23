package com.xunmeng.pinduoduo.effectservice.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class EffectResource implements Serializable {
    @SerializedName("external_res_list")
    private List<a> external_res_list;
    @SerializedName("requireFriendRelation")
    private boolean requireFriendRelation;
    @SerializedName("style_effect")
    StyleEffect styleEffect;
    @SerializedName("requireRenderAbility")
    private final List<String> requireRenderAbility = null;
    @SerializedName("needDownload")
    boolean needDownload = false;
    @SerializedName("expiredTime")
    long expiredTime = -1;
    @SerializedName("interact")
    public InteractData interactData = new InteractData();

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class InteractData implements Serializable {
        @SerializedName("events")
        public List<String> eventList;
        @SerializedName("listeners")
        public List<String> responseList;

        public String toString() {
            return "InteractData{eventList=" + this.eventList + ", responseList=" + this.responseList + '}';
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class StyleEffect implements Serializable {
        @SerializedName("intensity")
        public float intensity;
        @SerializedName("lut_intensity")
        float lutIntensity = -1.0f;
        @SerializedName("makeup_intensity")
        float makeupIntensity = -1.0f;

        public float getLutIntensity() {
            float f = this.lutIntensity;
            if (f == -1.0f) {
                return this.intensity;
            }
            return f;
        }

        public float getMakeupIntensity() {
            float f = this.makeupIntensity;
            if (f == -1.0f) {
                return this.intensity;
            }
            return f;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("name")

        /* renamed from: a  reason: collision with root package name */
        public String f14564a;
        @SerializedName("type")
        public String b;
        @SerializedName("min_version")
        public String c;
        @SerializedName("file_list")
        public List<String> d;

        public String toString() {
            return JSONFormatUtils.toJson(this);
        }
    }

    public List<String> getRequireRenderAbility() {
        List<String> list = this.requireRenderAbility;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public boolean isContainType(MaterialFeatureType materialFeatureType) {
        List<a> list = this.external_res_list;
        if (list == null) {
            return false;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            a aVar = (a) V.next();
            if (aVar != null && materialFeatureType != null && TextUtils.equals(aVar.f14564a, materialFeatureType.name)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return JSONFormatUtils.toJson(this);
    }

    public void setExpiredTime(long j) {
        this.expiredTime = j;
    }

    public void setNeedDownload(boolean z) {
        this.needDownload = z;
    }

    public long getExpiredTime() {
        return this.expiredTime;
    }

    public List<a> getExternalResList() {
        return this.external_res_list;
    }

    public boolean isNeedDownload() {
        return this.needDownload;
    }

    public boolean isRequireFriendRelation() {
        return this.requireFriendRelation;
    }
}
