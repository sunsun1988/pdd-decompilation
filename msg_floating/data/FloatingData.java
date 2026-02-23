package com.xunmeng.pinduoduo.msg_floating.data;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class FloatingData implements BaseData {
    public static final String BIZ_TYPE_NORMAL = "normal";
    public static final String CLICK_TYPE_NORMAL = "1";
    public static final String CLICK_TYPE_SLIDE = "2";
    public static final String CLOSE_ACTION_AUTO = "0";
    public static final String CLOSE_ACTION_CLICK = "1";
    public static final String CLOSE_ACTION_SLIDE = "2";
    public static final Parcelable.Creator<FloatingData> CREATOR = new Parcelable.Creator<FloatingData>() { // from class: com.xunmeng.pinduoduo.msg_floating.data.FloatingData.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public FloatingData createFromParcel(Parcel parcel) {
            return new FloatingData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public FloatingData[] newArray(int i) {
            return new FloatingData[i];
        }
    };
    private static final String TAG = "LFS.FloatingData";
    private int clickPositionX;
    private int clickPositionY;
    private String clickType;
    private String closeAction;
    @SerializedName("ctrl_fields")
    private DisplayControlData controlData;
    private String dragDirection;
    private String endStatus;
    private long endTimeMs;
    private String implId;
    private JSONObject imprExtendTrackObject;
    private int imprOccasion;
    private JSONObject imprProcessObject;
    @SerializedName("impr_scene")
    private String imprScene;
    private String imprType;
    @SerializedName("a_debug_flag")
    private boolean isDebug;
    private boolean isForceStopExitAnimation;
    private String pageUrl;
    private PerformanceData performanceData;
    private String preloadKey;
    @SerializedName("request_id")
    private String requestId;
    @SerializedName("ipr_occasion")
    private String requestScene;
    @SerializedName("template")
    private TemplateData templateData;
    @SerializedName("tracker_info")
    private String trackerInfo;
    private long tsWhenCache;
    private String bizType = BIZ_TYPE_NORMAL;
    private boolean isMsgShowing = false;

    public void setPreloadKey(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000744C\u0005\u0007%s", "0", str);
        this.preloadKey = str;
    }

    public void addImprTimeInProcess(long j) {
        JSONObject jSONObject = this.imprProcessObject;
        if (jSONObject != null) {
            try {
                jSONObject.put("ipr_time", j);
            } catch (Exception e) {
                Logger.i(TAG, e);
            }
        }
    }

    public String getClickType() {
        if (TextUtils.isEmpty(this.clickType)) {
            return "1";
        }
        return this.clickType;
    }

    public String getDragDirection() {
        return StringUtil.getNonNullString(this.dragDirection);
    }

    public PerformanceData getPerformanceData() {
        if (this.performanceData == null) {
            this.performanceData = new PerformanceData();
        }
        return this.performanceData;
    }

    public DisplayControlData getPopupInfo() {
        if (this.controlData == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u0007441", "0");
        } else {
            Logger.logI(TAG, "getPopupInfo: " + this.controlData.getAckId(), "0");
        }
        return this.controlData;
    }

    public String getTrackerInfo() {
        String str = this.trackerInfo;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public boolean isBottomResource() {
        TemplateData templateData = this.templateData;
        if (templateData != null && templateData.n()) {
            return true;
        }
        return false;
    }

    public boolean isValid() {
        DisplayControlData displayControlData = this.controlData;
        if (displayControlData != null && displayControlData.valid() && this.templateData != null) {
            return true;
        }
        return false;
    }

    public boolean localValid() {
        long j;
        Logger.logI(TAG, "data local valid : " + this.tsWhenCache, "0");
        long currentTimeMillis = System.currentTimeMillis();
        DisplayControlData popupInfo = getPopupInfo();
        if (popupInfo != null && popupInfo.getResourceCacheTime() > 0) {
            j = popupInfo.getResourceCacheTime() * 1000;
        } else {
            j = 14400000;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007440\u0005\u0007%s", "0", Long.valueOf(j));
        long j2 = this.tsWhenCache;
        if (j2 > 0 && currentTimeMillis - j2 < j) {
            return true;
        }
        return false;
    }

    public void setBizType(String str) {
        this.bizType = str;
        Logger.logI(TAG, "setBizType: " + str, "0");
    }

    public void setImplId(String str) {
        this.implId = str;
        Logger.logI(TAG, "current impl id: " + this.implId, "0");
    }

    public void setTsWhenCache(long j) {
        if (this.tsWhenCache > 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000743M\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j), Long.valueOf(this.tsWhenCache));
        } else {
            this.tsWhenCache = j;
        }
    }

    public String toString() {
        return "FloatingData{, requestId='" + this.requestId + "', tsWhenCache=" + this.tsWhenCache + ", implScene='" + this.imprScene + "', implId='" + this.implId + "', performanceData=" + this.performanceData + ", requestScene='" + this.requestScene + "', clickType=" + this.clickType + ", isForceStopExitAnimation=" + this.isForceStopExitAnimation + ", bizType=" + this.bizType + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        String jSONObject;
        parcel.writeString(this.requestId);
        parcel.writeString(this.imprScene);
        parcel.writeParcelable(this.performanceData, i);
        parcel.writeString(this.requestScene);
        parcel.writeLong(this.tsWhenCache);
        JSONObject jSONObject2 = this.imprProcessObject;
        String str = com.pushsdk.a.d;
        if (jSONObject2 == null) {
            jSONObject = com.pushsdk.a.d;
        } else {
            jSONObject = jSONObject2.toString();
        }
        parcel.writeString(jSONObject);
        JSONObject jSONObject3 = this.imprExtendTrackObject;
        if (jSONObject3 != null) {
            str = jSONObject3.toString();
        }
        parcel.writeString(str);
    }

    protected FloatingData(Parcel parcel) {
        this.requestId = parcel.readString();
        parcel.readString();
        this.imprScene = parcel.readString();
        this.performanceData = (PerformanceData) parcel.readParcelable(PerformanceData.class.getClassLoader());
        this.requestScene = parcel.readString();
        this.tsWhenCache = parcel.readLong();
        try {
            this.imprProcessObject = (JSONObject) JSONFormatUtils.fromJson(parcel.readString(), JSONObject.class);
            this.imprExtendTrackObject = (JSONObject) JSONFormatUtils.fromJson(parcel.readString(), JSONObject.class);
        } catch (Exception e) {
            Logger.e(TAG, "fromJson exception: ", e);
        }
    }

    public String getAckId() {
        DisplayControlData popupInfo = getPopupInfo();
        if (popupInfo == null) {
            return "forward_biz_a" + TimeStamp.getRealLocalTime();
        } else if (TextUtils.isEmpty(popupInfo.getAckId())) {
            return "forward_biz_a" + TimeStamp.getRealLocalTime();
        } else {
            return popupInfo.getAckId();
        }
    }

    public long getServerTime() {
        return TimeStamp.getRealLocalTimeV2();
    }

    public void setClickPositionX(int i) {
        this.clickPositionX = i;
    }

    public void setClickPositionY(int i) {
        this.clickPositionY = i;
    }

    public void setClickType(String str) {
        this.clickType = str;
    }

    public void setCloseAction(String str) {
        this.closeAction = str;
    }

    public void setDragDirection(String str) {
        this.dragDirection = str;
    }

    public void setEndStatus(String str) {
        this.endStatus = str;
    }

    public void setEndTimeMs(long j) {
        this.endTimeMs = j;
    }

    public void setImprExtendTrackObject(JSONObject jSONObject) {
        this.imprExtendTrackObject = jSONObject;
    }

    public void setImprOccasion(int i) {
        this.imprOccasion = i;
    }

    public void setImprProcessObject(JSONObject jSONObject) {
        this.imprProcessObject = jSONObject;
    }

    public void setImprScene(String str) {
        this.imprScene = str;
    }

    public void setImprType(String str) {
        this.imprType = str;
    }

    public void setIsForceStopExitAnimation(boolean z) {
        this.isForceStopExitAnimation = z;
    }

    public void setPageUrl(String str) {
        this.pageUrl = str;
    }

    public void setRequestScene(String str) {
        this.requestScene = str;
    }

    public void setViewShowing(boolean z) {
        this.isMsgShowing = z;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBizType() {
        return this.bizType;
    }

    public int getClickPositionX() {
        return this.clickPositionX;
    }

    public int getClickPositionY() {
        return this.clickPositionY;
    }

    public String getCloseAction() {
        return this.closeAction;
    }

    public DisplayControlData getControlData() {
        return this.controlData;
    }

    public String getEndStatus() {
        return this.endStatus;
    }

    public long getEndTimeMs() {
        return this.endTimeMs;
    }

    public String getImplId() {
        return this.implId;
    }

    public JSONObject getImprExtendTrackerInfo() {
        return this.imprExtendTrackObject;
    }

    public int getImprOccasion() {
        return this.imprOccasion;
    }

    public JSONObject getImprProcess() {
        return this.imprProcessObject;
    }

    public String getImprScene() {
        return this.imprScene;
    }

    public String getImprType() {
        return this.imprType;
    }

    public String getPageUrl() {
        return this.pageUrl;
    }

    public String getPreloadKey() {
        return this.preloadKey;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public String getRequestScene() {
        return this.requestScene;
    }

    public String getResourceType() {
        return "ares";
    }

    public TemplateData getTemplateData() {
        return this.templateData;
    }

    public long getTsWhenCache() {
        return this.tsWhenCache;
    }

    public boolean isDebug() {
        return this.isDebug;
    }

    public boolean isDebugMode() {
        return this.isDebug;
    }

    public boolean isForceStopExitAnimation() {
        return this.isForceStopExitAnimation;
    }

    public boolean isMsgShowing() {
        return this.isMsgShowing;
    }
}
