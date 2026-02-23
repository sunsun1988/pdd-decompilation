package com.xunmeng.pinduoduo.chat.logistics;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.BaseProps;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LogisticsChatProps extends BaseProps {
    @SerializedName("bottom_button")
    public JsonObject bottomButton;
    @SerializedName("consultation_type")
    public int consultationType = 1;
    @SerializedName("goods_name")
    public String goodsName;
    @SerializedName("last_trace")
    public String lastTrack;
    @SerializedName("logistics_icon")
    public String logisticsAvatar;
    @SerializedName("logistics_cs_name")
    public String logisticsCsName;
    @SerializedName("logistics_id")
    public String logisticsId;
    @SerializedName("order_sn")
    public String orderSn;
    @SerializedName("robot_icon")
    public String robotIcon;
    @SerializedName("service_end")
    public String serviceEndTime;
    @SerializedName("service_start")
    public String serviceStartTime;
    @SerializedName("session_status")
    public int sessionStatus;
    @SerializedName("msg_id")
    public String startMsgId;
    @SerializedName("thumb_url")
    public String thumbUrl;
    @SerializedName("trace_status")
    public String trackStatus;
    @SerializedName("tracking_number")
    public String trackingNum;
}
