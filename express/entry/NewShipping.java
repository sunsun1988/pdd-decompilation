package com.xunmeng.pinduoduo.express.entry;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.BottomRecHeadTitleInfo;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.map.express.GisTrace;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class NewShipping {
    public static com.android.efix.a efixTag;
    @SerializedName("address")
    public String address;
    @SerializedName("head_title_info")
    private BottomRecHeadTitleInfo bottomRecHeadTitleInfo;
    @SerializedName("cabinet_info")
    public CabinetSendInfo cabinetInfo;
    @SerializedName("comment_entry")
    private com.xunmeng.pinduoduo.express.entry.a commentEntry;
    @SerializedName("customer_service_entry")
    public CustomerServiceEntry customerServiceButtons;
    @SerializedName("delivery_appointment_entry")
    public a deliveryAppointmentEntry;
    @SerializedName("display_ship_track_no")
    private Boolean displayShipNo;
    @SerializedName("event_above_trace")
    private b eventAboveTrace;
    @SerializedName("gis_trace")
    public GisTrace gisTrace;
    @SerializedName("goods_image_jump_url")
    private String goodsImgJumpUrl;
    @SerializedName("id")
    public String id;
    @SerializedName("image_url")
    public String imageUrl;
    @SerializedName("is_cngg_support")
    public boolean isCnggSupport;
    @SerializedName("is_display_postman_cell")
    public boolean isShowPostmanInfo;
    @SerializedName("logistics_user_feedback_url")
    public String logisticsUserFeedbackUrl;
    @SerializedName("no_trace_timeout")
    public boolean noTraceTimeout;
    @SerializedName("order_buttons")
    public List<OrderButton> orderButtons;
    @SerializedName("package_info")
    private String packageInfo;
    @SerializedName("package_info_jump_url")
    private String packageInfoJumpUrl;
    @SerializedName("phone")
    public String phone;
    @SerializedName("postman_tags")
    private List<d> postManTagList;
    @SerializedName("postman_contact")
    public String postmanContact;
    @SerializedName("postman_info")
    public String postmanInfo;
    @SerializedName("postman_reward")
    public PostmanReward postmanReward;
    @SerializedName("query_again")
    public boolean queryAgain;
    @SerializedName("express_image_url")
    private String shippingCompanyUrl;
    @SerializedName("shipping_id")
    public String shippingId;
    @SerializedName("shipping_name")
    public String shippingName;
    @SerializedName("shipping_status")
    public int shippingStatus;
    @SerializedName("shipping_title")
    public String shippingTitle;
    @SerializedName("show_logistics_user_feedback_entry")
    public boolean showLogisticsUserFeedbackEntry;
    @SerializedName("sign_code_info")
    private g signCodeInfo;
    @SerializedName("subscribe_display")
    public boolean subscribeDisplay;
    @SerializedName("subscribe_status")
    public boolean subscribeStatus;
    @SerializedName("subscribe_title")
    public String subscribeTitle;
    @SerializedName("thumb_url")
    public String thumbUrl;
    @SerializedName("time_forecast")
    public TimeForecast timeForecast;
    @SerializedName("title")
    public String title;
    @SerializedName("title_count_down_end_time")
    public Long titleCountDownEndTime;
    @SerializedName("title_expire_time")
    public Long titleExpireTime;
    @SerializedName("title_jump_text")
    public List<e> titleJumpText;
    @SerializedName("title_rich_text")
    public List<e> titleRichText;
    @SerializedName("title_track_log")
    public String titleTrackLog;
    @SerializedName("title_type")
    public int titleType;
    @SerializedName("title_url")
    public String titleUrl;
    @SerializedName("traces")
    public List<NewTrace> traces;
    @SerializedName("track_box_entry")
    private TrackBoxEntry trackBoxEntry;
    @SerializedName("tracking_number")
    public String trackingNumber;
    @SerializedName("update_timeout")
    public boolean updateTimeout;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class PostmanReward {
        public static com.android.efix.a efixTag;
        @SerializedName("postman_reward_title")
        public String postmanRewardTitle;
        @SerializedName("postman_reward_url")
        public String postmanRewardUrl;

        public String toString() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 21802);
            if (c.f1422a) {
                return (String) c.b;
            }
            return "PostmanReward{postmanRewardTitle='" + this.postmanRewardTitle + "', postmanRewardUrl='" + this.postmanRewardUrl + "'}";
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("entry_status")

        /* renamed from: a  reason: collision with root package name */
        public int f14794a;
        @SerializedName("entry_desc")
        public String b;
        @SerializedName("setting_page_url")
        public String c;
        @SerializedName("setting_info_popup")
        public f d;
        @SerializedName(PayChannel.IconContentVO.TYPE_ICON)
        public c e;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class c {
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)

        /* renamed from: a  reason: collision with root package name */
        public String f14796a;
        @SerializedName("width")
        public int b;
        @SerializedName("height")
        public int c;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class d {
        @SerializedName("type")

        /* renamed from: a  reason: collision with root package name */
        public String f14797a;
        @SerializedName("desc")
        public String b;
        @SerializedName("color")
        public String c;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class e {
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)

        /* renamed from: a  reason: collision with root package name */
        public String f14798a;
        @SerializedName("text_url")
        public String b;
        @SerializedName("color")
        public String c;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class f {
        @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)

        /* renamed from: a  reason: collision with root package name */
        public String f14799a;
        @SerializedName("can_update")
        public boolean b;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class g {
        @SerializedName("sign_code")

        /* renamed from: a  reason: collision with root package name */
        public String f14800a;
        @SerializedName("prompt")
        public String b;
        @SerializedName("pic_url")
        public String c;
    }

    public void displayShipNo(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 21807).f1422a) {
            return;
        }
        this.displayShipNo = Boolean.valueOf(z);
    }

    public boolean displayShipNo() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, efixTag, false, 21806);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        Boolean bool = this.displayShipNo;
        if (bool == null) {
            return true;
        }
        return p.g(bool);
    }

    public String getAddress() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, efixTag, false, 21817);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return StringUtil.getNonNullString(this.address);
    }

    public String getExternalJumpUrl() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, efixTag, false, 21818);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        TrackBoxEntry trackBoxEntry = this.trackBoxEntry;
        if (trackBoxEntry != null) {
            return trackBoxEntry.getExternalTrackUrl();
        }
        return null;
    }

    public g getSignCodeInfo() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, efixTag, false, 21808);
        if (c2.f1422a) {
            return (g) c2.b;
        }
        if (com.xunmeng.pinduoduo.express.util.a.j()) {
            return this.signCodeInfo;
        }
        return null;
    }

    public String toString() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, efixTag, false, 21819);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return "NewShipping{shippingName='" + this.shippingName + "', shippingId='" + this.shippingId + "', trackingNumber='" + this.trackingNumber + "', shippingCompanyUrl='" + this.shippingCompanyUrl + "', phone='" + this.phone + "', isCnggSupport=" + this.isCnggSupport + ", queryAgain=" + this.queryAgain + ", traces=" + this.traces + ", subscribeDisplay=" + this.subscribeDisplay + ", subscribeStatus=" + this.subscribeStatus + ", subscribeTitle='" + this.subscribeTitle + "', address='" + this.address + "', title='" + this.title + "', titleType=" + this.titleType + ", titleUrl='" + this.titleUrl + "', imageUrl='" + this.imageUrl + "', shippingTitle='" + this.shippingTitle + "', updateTimeout=" + this.updateTimeout + ", noTraceTimeout=" + this.noTraceTimeout + ", id='" + this.id + "', orderButtons=" + this.orderButtons + ", timeForecast=" + this.timeForecast + ", customerServiceButtons=" + this.customerServiceButtons + ", isShowPostmanInfo=" + this.isShowPostmanInfo + ", postmanInfo='" + this.postmanInfo + "', postmanContact='" + this.postmanContact + "', postmanReward=" + this.postmanReward + ", cabinetInfo=" + this.cabinetInfo + ", shippingStatus=" + this.shippingStatus + ", gisTrace=" + this.gisTrace + '}';
    }

    public List<d> getPostManTagList() {
        List<d> list = this.postManTagList;
        if (list == null) {
            return Collections.EMPTY_LIST;
        }
        return list;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class CabinetSendInfo {
        public static com.android.efix.a efixTag;
        @SerializedName("cabinet_address")
        public String address;
        @SerializedName("verify_code")
        public String code;
        @SerializedName("high_light_content")
        public String highLightContent;
        @SerializedName("phone_protect_infos")
        private List<com.xunmeng.pinduoduo.express.entry.b> phoneProtectInfos;
        @SerializedName("phone_protect_content")
        public String phone_protect_content;
        @SerializedName("virtual_number")
        public String virtualNumber;
        @SerializedName("vn_cabinet_address")
        public String vnCabinetAddress;
        @SerializedName("vn_protect_content")
        public String vnProtectContent;

        public List<com.xunmeng.pinduoduo.express.entry.b> getPhoneProtectInfos() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 21801);
            if (c.f1422a) {
                return (List) c.b;
            }
            if (this.phoneProtectInfos == null) {
                this.phoneProtectInfos = Collections.emptyList();
            }
            return this.phoneProtectInfos;
        }

        public String toString() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 21805);
            if (c.f1422a) {
                return (String) c.b;
            }
            return "CabinetSendInfo{address='" + this.address + "', code='" + this.code + "', phone_protect_content='" + this.phone_protect_content + "', highLightContent='" + this.highLightContent + "', virtualNumber='" + this.virtualNumber + "', vnCabinetAddress='" + this.vnCabinetAddress + "', vnProtectContent='" + this.vnProtectContent + "'}";
        }

        public void setPhoneProtectInfos(List<com.xunmeng.pinduoduo.express.entry.b> list) {
            this.phoneProtectInfos = list;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class CustomerServiceEntry {
        public static com.android.efix.a efixTag;
        @SerializedName("customer_service_buttons")
        public List<ExpressServiceButton> buttonList;
        @SerializedName("customer_service_url")
        private String customerServiceUrl;

        public String toString() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 21799);
            if (c.f1422a) {
                return (String) c.b;
            }
            return "CustomerServiceEntry{buttonList=" + this.buttonList + '}';
        }

        public void setCustomerServiceUrl(String str) {
            this.customerServiceUrl = str;
        }

        public String getCustomerServiceUrl() {
            return this.customerServiceUrl;
        }
    }

    public void setBottomRecHeadTitleInfo(BottomRecHeadTitleInfo bottomRecHeadTitleInfo) {
        this.bottomRecHeadTitleInfo = bottomRecHeadTitleInfo;
    }

    public void setEventAboveTrace(b bVar) {
        this.eventAboveTrace = bVar;
    }

    public void setExpressImgUrl(String str) {
        this.shippingCompanyUrl = str;
    }

    public void setGoodsImgJumpUrl(String str) {
        this.goodsImgJumpUrl = str;
    }

    public void setPackageInfo(String str) {
        this.packageInfo = str;
    }

    public void setPackageInfoJumpUrl(String str) {
        this.packageInfoJumpUrl = str;
    }

    public void setPostManTagList(List<d> list) {
        this.postManTagList = list;
    }

    public void setSignCodeInfo(g gVar) {
        this.signCodeInfo = gVar;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f14795a;
        @SerializedName("msg_type")
        public int b;
        @SerializedName("sub_type")
        public int c;
        @SerializedName("event_desc")
        public String d;
        @SerializedName("jump_desc")
        public String e;
        @SerializedName("phone")
        public String f;
        @SerializedName("jump_type")
        public int g;
        @SerializedName("jump_url")
        public String h;
        @SerializedName("button_text")
        public String i;
        @SerializedName("text_url")
        public String j;
        @SerializedName("rich_text_list")
        private List<e> n;

        public String l() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f14795a, false, 21800);
            if (c.f1422a) {
                return (String) c.b;
            }
            if (TextUtils.isEmpty(this.d)) {
                this.d = com.pushsdk.a.d;
            }
            return this.d;
        }

        public String m() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f14795a, false, 21804);
            if (c.f1422a) {
                return (String) c.b;
            }
            if (TextUtils.isEmpty(this.e)) {
                this.e = com.pushsdk.a.d;
            }
            return this.e;
        }

        public List<e> k() {
            return this.n;
        }
    }

    public BottomRecHeadTitleInfo getBottomRecHeadTitleInfo() {
        return this.bottomRecHeadTitleInfo;
    }

    public com.xunmeng.pinduoduo.express.entry.a getCommentEntry() {
        return this.commentEntry;
    }

    public b getEventAboveTrace() {
        return this.eventAboveTrace;
    }

    public String getGoodsImgJumpUrl() {
        return this.goodsImgJumpUrl;
    }

    public String getPackageInfo() {
        return this.packageInfo;
    }

    public String getPackageInfoJumpUrl() {
        return this.packageInfoJumpUrl;
    }

    public String getShippingCompanyImgUrl() {
        return this.shippingCompanyUrl;
    }
}
