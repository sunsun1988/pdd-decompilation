package com.xunmeng.pinduoduo.push;

import android.net.Uri;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PushEntity {
    @SerializedName("new_channel")
    private int allowNewChannel;
    private String attach_image;
    @SerializedName("banner_close_strategy")
    private int bannerCloseStrategy;
    @SerializedName("banner_duration")
    private int bannerDuration;
    private BoxEntity box;
    @SerializedName("box_popup_data")
    private JsonElement boxPopupData;
    private String box_image;
    @SerializedName("channel_id")
    private String channelId;
    private String cid;
    private String content;
    @SerializedName("card_style_ab_result")
    private int expMsgStyle;
    private long expire_time;
    private int forbid_msgbox;
    private int force_notify;
    @SerializedName("front_icon_style")
    private String front_icon_style;
    private GlobalEntity global;
    @SerializedName("huawei_banner")
    private int huaweiBanner;
    @SerializedName("special_message")
    private String hw_real_message;
    @SerializedName("special_title")
    private String hw_real_title;
    @SerializedName("icon_image")
    private String icon_image;
    @SerializedName("icon_text")
    private String icon_text;
    private boolean isFirstSyncMsg;
    private boolean isHideBigIconWhenExpand;
    @SerializedName("is_remind_closed")
    private boolean isRemindClosed;
    private boolean is_msg_sync_first_send;
    private boolean is_pdd_id_msg;
    @SerializedName("lego_area")
    private JsonElement legoArea;
    @SerializedName("template_data")
    private JsonElement legoTemplateData;
    @SerializedName("template_name")
    private String legoTemplateName;
    @SerializedName("screen_lock_data")
    private JsonElement lockScreenData;
    private String message;
    @SerializedName("message_fold_sign")
    private String msgFoldSign;
    private transient String msgId;
    private String msg_type;
    @SerializedName("notification")
    private NotificationEntity newNotificationData;
    @SerializedName("notice_data")
    private JsonElement noticeData;
    @SerializedName("notice_type")
    private int noticeType;
    @SerializedName("notification_priority")
    private int notificationPriority;
    @SerializedName("notification_protocol_version")
    private int notificationProtocolVersion;
    private String notify_sound;
    @SerializedName("oppo_banner")
    private int oppoBanner;
    @SerializedName("order_sn")
    private String orderSn;
    private ForwardProps props;
    @SerializedName("screen_light_up")
    private int screenLightUp;
    private long send_time;
    private long send_time_ms;
    @SerializedName("show_control")
    private JsonElement showControl;
    private int show_style;
    private String status_bar_icon;
    private String status_bar_image;
    private JsonElement template;
    private String title;
    @SerializedName("tracker_info")
    private String trackerInfo;
    private int type;
    private String uid;
    @SerializedName("vivo_banner")
    private int vivoBanner;
    @SerializedName("vivo_unfold")
    private int vivo_unfold;
    @SerializedName("wait_timing")
    private int waitTiming;
    @SerializedName("xiaomi_banner")
    private int xiaomiBanner;
    private int foreground_display = 1;
    private int msg_group = -1;
    private int action = 0;
    private boolean renew = true;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class BoxEntity {
        public String attach_image;
        public String content;
        public String message;
        public String summary;
        public String title;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class GlobalEntity {
        public String attach_image;
        public String content;
        public String message;
        public String title;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PushEntity)) {
            return false;
        }
        PushEntity pushEntity = (PushEntity) obj;
        if (this.type != pushEntity.type || this.foreground_display != pushEntity.foreground_display || this.msg_group != pushEntity.msg_group || this.action != pushEntity.action || this.send_time != pushEntity.send_time || this.expire_time != pushEntity.expire_time || this.show_style != pushEntity.show_style) {
            return false;
        }
        String str = this.title;
        if (str == null ? pushEntity.title != null : !l.R(str, pushEntity.title)) {
            return false;
        }
        String str2 = this.content;
        if (str2 == null ? pushEntity.content != null : !l.R(str2, pushEntity.content)) {
            return false;
        }
        String str3 = this.message;
        if (str3 == null ? pushEntity.message != null : !l.R(str3, pushEntity.message)) {
            return false;
        }
        String str4 = this.msg_type;
        if (str4 == null ? pushEntity.msg_type != null : !l.R(str4, pushEntity.msg_type)) {
            return false;
        }
        ForwardProps forwardProps = this.props;
        if (forwardProps == null ? pushEntity.props != null : !forwardProps.equals(pushEntity.props)) {
            return false;
        }
        String str5 = this.uid;
        if (str5 == null ? pushEntity.uid != null : !l.R(str5, pushEntity.uid)) {
            return false;
        }
        String str6 = this.cid;
        if (str6 == null ? pushEntity.cid != null : !l.R(str6, pushEntity.cid)) {
            return false;
        }
        String str7 = this.attach_image;
        if (str7 == null ? pushEntity.attach_image != null : !l.R(str7, pushEntity.attach_image)) {
            return false;
        }
        String str8 = this.box_image;
        if (str8 == null ? pushEntity.box_image != null : !l.R(str8, pushEntity.box_image)) {
            return false;
        }
        if (!TextUtils.equals(this.legoTemplateName, pushEntity.legoTemplateName)) {
            return false;
        }
        JsonElement jsonElement = this.legoTemplateData;
        if (jsonElement == null ? pushEntity.legoTemplateData != null : !jsonElement.equals(pushEntity.legoTemplateData)) {
            return false;
        }
        String str9 = this.channelId;
        if (str9 == null ? pushEntity.channelId != null : !l.R(str9, pushEntity.channelId)) {
            return false;
        }
        JsonElement jsonElement2 = this.template;
        JsonElement jsonElement3 = pushEntity.template;
        if (jsonElement2 != null) {
            return jsonElement2.equals(jsonElement3);
        }
        return jsonElement3 == null;
    }

    public String getMsgId() {
        if (this.msgId == null && !TextUtils.isEmpty(this.content) && this.content.contains("msgid")) {
            try {
                String queryParameter = Uri.parse(this.content).getQueryParameter("msgid");
                this.msgId = queryParameter;
                if (queryParameter == null) {
                    this.msgId = com.pushsdk.a.d;
                }
            } catch (Exception unused) {
                this.msgId = com.pushsdk.a.d;
            }
        }
        return this.msgId;
    }

    public String getMsg_type() {
        String str = this.msg_type;
        if (str == null) {
            return "marketing_push";
        }
        return str;
    }

    public String getTrackerInfo() {
        return StringUtil.getNonNullString(this.trackerInfo);
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        String str = this.title;
        int i13 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i14 = i * 31;
        String str2 = this.content;
        if (str2 != null) {
            i2 = l.i(str2);
        } else {
            i2 = 0;
        }
        int i15 = (((i14 + i2) * 31) + this.type) * 31;
        String str3 = this.message;
        if (str3 != null) {
            i3 = l.i(str3);
        } else {
            i3 = 0;
        }
        int i16 = (i15 + i3) * 31;
        String str4 = this.msg_type;
        if (str4 != null) {
            i4 = l.i(str4);
        } else {
            i4 = 0;
        }
        int i17 = (i16 + i4) * 31;
        ForwardProps forwardProps = this.props;
        if (forwardProps != null) {
            i5 = l.q(forwardProps);
        } else {
            i5 = 0;
        }
        int i18 = (i17 + i5) * 31;
        String str5 = this.uid;
        if (str5 != null) {
            i6 = l.i(str5);
        } else {
            i6 = 0;
        }
        int i19 = (i18 + i6) * 31;
        String str6 = this.cid;
        if (str6 != null) {
            i7 = l.i(str6);
        } else {
            i7 = 0;
        }
        int i20 = (((((((i19 + i7) * 31) + this.foreground_display) * 31) + this.msg_group) * 31) + this.action) * 31;
        String str7 = this.attach_image;
        if (str7 != null) {
            i8 = l.i(str7);
        } else {
            i8 = 0;
        }
        int i21 = (i20 + i8) * 31;
        String str8 = this.box_image;
        if (str8 != null) {
            i9 = l.i(str8);
        } else {
            i9 = 0;
        }
        long j = this.send_time;
        long j2 = this.expire_time;
        int i22 = (((((((i21 + i9) * 31) + this.show_style) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        JsonElement jsonElement = this.template;
        if (jsonElement != null) {
            i10 = l.q(jsonElement);
        } else {
            i10 = 0;
        }
        int i23 = (i22 + i10) * 31;
        String str9 = this.legoTemplateName;
        if (str9 != null) {
            i11 = l.i(str9);
        } else {
            i11 = 0;
        }
        int i24 = (i23 + i11) * 31;
        JsonElement jsonElement2 = this.legoTemplateData;
        if (jsonElement2 != null) {
            i12 = l.q(jsonElement2);
        } else {
            i12 = 0;
        }
        int i25 = (i24 + i12) * 31;
        String str10 = this.channelId;
        if (str10 != null) {
            i13 = l.i(str10);
        }
        return i25 + i13;
    }

    public boolean isResidentNotice() {
        if (this.noticeType > 0) {
            return true;
        }
        return false;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("PushEntity{title='");
        sb.append(this.title);
        sb.append('\'');
        sb.append(", content='");
        sb.append(this.content);
        sb.append('\'');
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", show_style=");
        sb.append(this.show_style);
        sb.append(", message='");
        sb.append(this.message);
        sb.append('\'');
        sb.append(", msg_type='");
        sb.append(this.msg_type);
        sb.append('\'');
        sb.append(", props=");
        sb.append(this.props);
        sb.append(", uid='");
        sb.append(this.uid);
        sb.append('\'');
        sb.append(", cid='");
        sb.append(this.cid);
        sb.append('\'');
        sb.append(", foreground_display=");
        sb.append(this.foreground_display);
        sb.append(", notify_sound=");
        sb.append(this.notify_sound);
        sb.append(", msg_group=");
        sb.append(this.msg_group);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(", attach_image='");
        sb.append(this.attach_image);
        sb.append('\'');
        sb.append(", box_image='");
        sb.append(this.box_image);
        sb.append('\'');
        sb.append(", send_time=");
        sb.append(this.send_time);
        sb.append(", expire_time=");
        sb.append(this.expire_time);
        sb.append(", template=");
        sb.append(this.template);
        sb.append(", lego_template_name=");
        sb.append(this.legoTemplateName);
        sb.append(", lego_template_data=");
        sb.append(this.legoTemplateData);
        sb.append(", showControl=");
        sb.append(this.showControl);
        sb.append(", channel_id=");
        sb.append(this.channelId);
        if (this.lockScreenData != null) {
            str = ", screen_lock_data=" + this.lockScreenData;
        } else {
            str = com.pushsdk.a.d;
        }
        sb.append(str);
        sb.append(", order_sn=");
        sb.append(this.orderSn);
        sb.append(", message_fold_sign=");
        sb.append(this.msgFoldSign);
        sb.append(", hw_real_message=");
        sb.append(this.hw_real_message);
        sb.append(", hw_real_title=");
        sb.append(this.hw_real_title);
        sb.append(", vivo_unfold=");
        sb.append(this.vivo_unfold);
        sb.append(", xiaomi_banner=");
        sb.append(this.xiaomiBanner);
        sb.append(", allowNewChannel=");
        sb.append(this.allowNewChannel);
        sb.append(", oppo_banner=");
        sb.append(this.oppoBanner);
        sb.append(", vivo_banner=");
        sb.append(this.vivoBanner);
        sb.append(", card_style_ab_result=");
        sb.append(this.expMsgStyle);
        sb.append('}');
        return sb.toString();
    }

    public PushEntity() {
    }

    public PushEntity(String str, String str2, int i, String str3, ForwardProps forwardProps, String str4) {
        this.title = str;
        this.content = str2;
        this.type = i;
        this.message = str3;
        this.props = forwardProps;
        this.msg_type = str4;
    }

    public void setAction(int i) {
        this.action = i;
    }

    public void setAttach_image(String str) {
        this.attach_image = str;
    }

    public void setBannerCloseStrategy(int i) {
        this.bannerCloseStrategy = i;
    }

    public void setBannerDuration(int i) {
        this.bannerDuration = i;
    }

    public void setBox(BoxEntity boxEntity) {
        this.box = boxEntity;
    }

    public void setBoxPopupData(JsonElement jsonElement) {
        this.boxPopupData = jsonElement;
    }

    public void setBox_image(String str) {
        this.box_image = str;
    }

    public void setChannelId(String str) {
        this.channelId = str;
    }

    public void setCid(String str) {
        this.cid = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setExpMsgStyle(int i) {
        this.expMsgStyle = i;
    }

    public void setExpire_time(long j) {
        this.expire_time = j;
    }

    public void setFirstSync(boolean z) {
        this.isFirstSyncMsg = z;
    }

    public void setForbid_msgbox(int i) {
        this.forbid_msgbox = i;
    }

    public void setForce_notify(int i) {
        this.force_notify = i;
    }

    public void setForeground_display(int i) {
        this.foreground_display = i;
    }

    public void setFront_icon_style(String str) {
        this.front_icon_style = str;
    }

    public void setGlobal(GlobalEntity globalEntity) {
        this.global = globalEntity;
    }

    public void setHideBigIconWhenExpand(boolean z) {
        this.isHideBigIconWhenExpand = z;
    }

    public void setHuaweiBanner(int i) {
        this.huaweiBanner = i;
    }

    public void setHw_real_message(String str) {
        this.hw_real_message = str;
    }

    public void setHw_real_title(String str) {
        this.hw_real_title = str;
    }

    public void setIcon_image(String str) {
        this.icon_image = str;
    }

    public void setIcon_text(String str) {
        this.icon_text = str;
    }

    public void setIs_msg_sync_first_send(boolean z) {
        this.is_msg_sync_first_send = z;
    }

    public void setIs_pdd_id_msg(boolean z) {
        this.is_pdd_id_msg = z;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setMsgFoldSign(String str) {
        this.msgFoldSign = str;
    }

    public void setMsg_group(int i) {
        this.msg_group = i;
    }

    public void setMsg_type(String str) {
        this.msg_type = str;
    }

    public void setNewNotificationData(NotificationEntity notificationEntity) {
        this.newNotificationData = notificationEntity;
    }

    public void setNotificationPriority(int i) {
        this.notificationPriority = i;
    }

    public void setNotify_sound(String str) {
        this.notify_sound = str;
    }

    public void setOppoBanner(int i) {
        this.oppoBanner = i;
    }

    public void setOrderSn(String str) {
        this.orderSn = str;
    }

    public void setProps(ForwardProps forwardProps) {
        this.props = forwardProps;
    }

    public void setRemindClosed(boolean z) {
        this.isRemindClosed = z;
    }

    public void setRenew(boolean z) {
        this.renew = z;
    }

    public void setScreenLightUp(int i) {
        this.screenLightUp = i;
    }

    public void setSend_time(long j) {
        this.send_time = j;
    }

    public void setSend_time_ms(long j) {
        this.send_time_ms = j;
    }

    public void setShowControl(JsonElement jsonElement) {
        this.showControl = jsonElement;
    }

    public void setShow_style(int i) {
        this.show_style = i;
    }

    public void setTemplate(JsonElement jsonElement) {
        this.template = jsonElement;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public void setVivoBanner(int i) {
        this.vivoBanner = i;
    }

    public void setVivo_unfold(int i) {
        this.vivo_unfold = i;
    }

    public void setWaitTiming(int i) {
        this.waitTiming = i;
    }

    public void setXiaomiBanner(int i) {
        this.xiaomiBanner = i;
    }

    public int getAction() {
        return this.action;
    }

    public int getAllowNewChannel() {
        return this.allowNewChannel;
    }

    public String getAttach_image() {
        return this.attach_image;
    }

    public int getBannerCloseStrategy() {
        return this.bannerCloseStrategy;
    }

    public int getBannerDuration() {
        return this.bannerDuration;
    }

    public BoxEntity getBox() {
        return this.box;
    }

    public JsonElement getBoxPopupData() {
        return this.boxPopupData;
    }

    public String getBox_image() {
        return this.box_image;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public String getCid() {
        return this.cid;
    }

    public String getContent() {
        return this.content;
    }

    public int getExpMsgStyle() {
        return this.expMsgStyle;
    }

    public long getExpire_time() {
        return this.expire_time;
    }

    public int getForbid_msgbox() {
        return this.forbid_msgbox;
    }

    public int getForce_notify() {
        return this.force_notify;
    }

    public int getForeground_display() {
        return this.foreground_display;
    }

    public String getFront_icon_style() {
        return this.front_icon_style;
    }

    public GlobalEntity getGlobal() {
        return this.global;
    }

    public int getHuaweiBanner() {
        return this.huaweiBanner;
    }

    public String getHw_real_message() {
        return this.hw_real_message;
    }

    public String getHw_real_title() {
        return this.hw_real_title;
    }

    public String getIcon_image() {
        return this.icon_image;
    }

    public String getIcon_text() {
        return this.icon_text;
    }

    public boolean getIs_msg_sync_first_send() {
        return this.is_msg_sync_first_send;
    }

    public JsonElement getLegoArea() {
        return this.legoArea;
    }

    public JsonElement getLegoTemplateData() {
        return this.legoTemplateData;
    }

    public String getLegoTemplateName() {
        return this.legoTemplateName;
    }

    public JsonElement getLockScreenData() {
        return this.lockScreenData;
    }

    public String getMessage() {
        return this.message;
    }

    public String getMsgFoldSign() {
        return this.msgFoldSign;
    }

    public int getMsg_group() {
        return this.msg_group;
    }

    public NotificationEntity getNewNotificationData() {
        return this.newNotificationData;
    }

    public JsonElement getNoticeData() {
        return this.noticeData;
    }

    public int getNoticeType() {
        return this.noticeType;
    }

    public int getNotificationPriority() {
        return this.notificationPriority;
    }

    public int getNotificationProtocolVersion() {
        return this.notificationProtocolVersion;
    }

    public String getNotify_sound() {
        return this.notify_sound;
    }

    public int getOppoBanner() {
        return this.oppoBanner;
    }

    public String getOrderSn() {
        return this.orderSn;
    }

    public ForwardProps getProps() {
        return this.props;
    }

    public int getScreenLightUp() {
        return this.screenLightUp;
    }

    public long getSend_time() {
        return this.send_time;
    }

    public long getSend_time_ms() {
        return this.send_time_ms;
    }

    public JsonElement getShowControl() {
        return this.showControl;
    }

    public int getShow_style() {
        return this.show_style;
    }

    public String getStatus_bar_icon() {
        return this.status_bar_icon;
    }

    public String getStatus_bar_image() {
        return this.status_bar_image;
    }

    public JsonElement getTemplate() {
        return this.template;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public String getUid() {
        return this.uid;
    }

    public int getVivoBanner() {
        return this.vivoBanner;
    }

    public int getVivo_unfold() {
        return this.vivo_unfold;
    }

    public int getWaitTiming() {
        return this.waitTiming;
    }

    public int getXiaomiBanner() {
        return this.xiaomiBanner;
    }

    public boolean isFirstSyncMsg() {
        return this.isFirstSyncMsg;
    }

    public boolean isHideBigIconWhenExpand() {
        return this.isHideBigIconWhenExpand;
    }

    public boolean isRemindClosed() {
        return this.isRemindClosed;
    }

    public boolean isRenew() {
        return this.renew;
    }

    public boolean is_pdd_id_msg() {
        return this.is_pdd_id_msg;
    }
}
