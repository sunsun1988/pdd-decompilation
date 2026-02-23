package com.xunmeng.pinduoduo.goods.entity.mall;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.entity.IBrandMall;
import com.xunmeng.pinduoduo.entity.MallInfo;
import com.xunmeng.pinduoduo.goods.entity.comment.MallReviewEntranceInfo;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsMallEntity implements IBrandMall {
    public static final int TYPE_BRAND = 1;
    public static final int TYPE_NORMAL = 0;
    private Boolean abMallNewStyle = null;
    @SerializedName("background_image")
    private String backgroundImage;
    @SerializedName("brand_goods_source_desc")
    private String brandGoodsSourceDesc;
    @SerializedName("chat_mid")
    private String chatMid;
    @SerializedName("dsr")
    private MallInfo.Dsr dsr;
    @SerializedName("extras")
    private JsonObject extras;
    @SerializedName("mall_sn")
    private String globalMallSn;
    @SerializedName("goods_num")
    private long goodsNum;
    @SerializedName("goods_num_desc")
    private String goodsNumDesc;
    @SerializedName("is_flag_ship")
    private boolean isFlagShip;
    @SerializedName("mall_brand_tag_vo")
    private MallBrandTag mallBrandTag;
    @SerializedName("goods_detail_endorse_vo")
    public a mallEndorseVo;
    @SerializedName("mall_fav_vo")
    private b mallFavVo;
    @SerializedName("mall_head_tag_vo")
    private c mallHeadPromiseCell;
    @SerializedName("mall_id")
    private String mallId;
    @SerializedName("mall_logo")
    private String mallLogo;
    @SerializedName("mall_logo_list")
    private List<MallLogo> mallLogoList;
    @SerializedName("mall_name")
    private String mallName;
    @SerializedName("mall_official_qualification")
    private GoodsMallOfficialQualification mallOfficialQualification;
    private transient GoodsMallOnlineStatus mallOnlineStatus;
    @SerializedName("mall_service_tag")
    private String mallServiceTag;
    @SerializedName("mall_show_type")
    private int mallShowType;
    @SerializedName("msn")
    private String mallSn;
    @SerializedName("pdd_route")
    private String pddRoute;
    @SerializedName("pdd_route_name")
    private String pddRouteName;
    @SerializedName("sales_tip")
    private String salesTip;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class Logo {
        @SerializedName("logo_height")
        private int height;
        @SerializedName("logo_type")
        private int logoType;
        @SerializedName("logo_url")
        private String logoUrl;
        @SerializedName("logo_width")
        private int width;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Logo)) {
                return false;
            }
            Logo logo = (Logo) obj;
            if (this.height != logo.height || this.width != logo.width || this.logoType != logo.logoType) {
                return false;
            }
            String str = this.logoUrl;
            String str2 = logo.logoUrl;
            if (str != null) {
                return l.R(str, str2);
            }
            return str2 == null;
        }

        public int hashCode() {
            int i;
            String str = this.logoUrl;
            if (str != null) {
                i = l.i(str);
            } else {
                i = 0;
            }
            return (((((i * 31) + this.height) * 31) + this.width) * 31) + this.logoType;
        }

        public void setHeight(int i) {
            this.height = i;
        }

        public void setLogoType(int i) {
            this.logoType = i;
        }

        public void setLogoUrl(String str) {
            this.logoUrl = str;
        }

        public void setWidth(int i) {
            this.width = i;
        }

        public int getHeight() {
            return this.height;
        }

        public int getLogoType() {
            return this.logoType;
        }

        public String getLogoUrl() {
            return this.logoUrl;
        }

        public int getWidth() {
            return this.width;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class MallBrandTag {
        @SerializedName("brand_tag_height")
        private int brandTagHeight;
        @SerializedName("brand_tag_link")
        private String brandTagLink;
        @SerializedName("brand_tag_width")
        private int brandTagWidth;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MallBrandTag)) {
                return false;
            }
            MallBrandTag mallBrandTag = (MallBrandTag) obj;
            if (this.brandTagWidth != mallBrandTag.brandTagWidth || this.brandTagHeight != mallBrandTag.brandTagHeight) {
                return false;
            }
            String str = this.brandTagLink;
            String str2 = mallBrandTag.brandTagLink;
            if (str != null) {
                return l.R(str, str2);
            }
            return str2 == null;
        }

        public int hashCode() {
            int i;
            String str = this.brandTagLink;
            if (str != null) {
                i = l.i(str);
            } else {
                i = 0;
            }
            return (((i * 31) + this.brandTagWidth) * 31) + this.brandTagHeight;
        }

        public void setBrandTagHeight(int i) {
            this.brandTagHeight = i;
        }

        public void setBrandTagLink(String str) {
            this.brandTagLink = str;
        }

        public void setBrandTagWidth(int i) {
            this.brandTagWidth = i;
        }

        public int getBrandTagHeight() {
            return this.brandTagHeight;
        }

        public String getBrandTagLink() {
            return this.brandTagLink;
        }

        public int getBrandTagWidth() {
            return this.brandTagWidth;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("old_mall_tag")

        /* renamed from: a  reason: collision with root package name */
        public String f15814a;
        @SerializedName("mall_operate_data_list")
        public List<c> b;
        @SerializedName("brand_authorize_cell")
        public C0666a c;
        @SerializedName("industry_qualification_cell")
        public b d;
        @SerializedName("service_assurance_cell")
        public e e;
        @SerializedName("promotion_cell")
        public d f;

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.goods.entity.mall.GoodsMallEntity$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static class C0666a {
            @SerializedName(PayChannel.IconContentVO.TYPE_ICON)

            /* renamed from: a  reason: collision with root package name */
            public String f15815a;
            @SerializedName("bg_image")
            public String b;
            @SerializedName("brand_name")
            public String c;
            @SerializedName("authoriz_type")
            public String d;
            @SerializedName("service_tag_list")
            public List<String> e;
            @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION)
            public String f;
            @SerializedName("action_params")
            public d g;
        }

        /* compiled from: Pdd */
        /* loaded from: classes4.dex */
        public static class b {
            @SerializedName(PayChannel.IconContentVO.TYPE_ICON)

            /* renamed from: a  reason: collision with root package name */
            public String f15816a;
            @SerializedName("title")
            public String b;
        }

        /* compiled from: Pdd */
        /* loaded from: classes4.dex */
        public static class c {
            @SerializedName("tag_type")

            /* renamed from: a  reason: collision with root package name */
            public int f15817a;
            @SerializedName("tag_value")
            public String b;
        }

        /* compiled from: Pdd */
        /* loaded from: classes4.dex */
        public static class d {
            @SerializedName("coupon_list")

            /* renamed from: a  reason: collision with root package name */
            public List<String> f15818a;
        }

        /* compiled from: Pdd */
        /* loaded from: classes4.dex */
        public static class e {
            @SerializedName("title")

            /* renamed from: a  reason: collision with root package name */
            public String f15819a;
            @SerializedName("service_tag_list")
            public List<String> b;
            @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION)
            public String c;
            @SerializedName("action_params")
            public d d;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b {
        @SerializedName("action_info")

        /* renamed from: a  reason: collision with root package name */
        public MallReviewEntranceInfo.a f15820a;
        @SerializedName("show_button")
        public boolean b;
        @SerializedName("is_fav")
        public boolean c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GoodsMallEntity)) {
            return false;
        }
        GoodsMallEntity goodsMallEntity = (GoodsMallEntity) obj;
        if (this.mallShowType != goodsMallEntity.mallShowType || this.goodsNum != goodsMallEntity.goodsNum || this.isFlagShip != goodsMallEntity.isFlagShip) {
            return false;
        }
        String str = this.mallId;
        if (str == null ? goodsMallEntity.mallId != null : !l.R(str, goodsMallEntity.mallId)) {
            return false;
        }
        String str2 = this.mallName;
        if (str2 == null ? goodsMallEntity.mallName != null : !l.R(str2, goodsMallEntity.mallName)) {
            return false;
        }
        String str3 = this.mallLogo;
        if (str3 == null ? goodsMallEntity.mallLogo != null : !l.R(str3, goodsMallEntity.mallLogo)) {
            return false;
        }
        String str4 = this.pddRoute;
        if (str4 == null ? goodsMallEntity.pddRoute != null : !l.R(str4, goodsMallEntity.pddRoute)) {
            return false;
        }
        String str5 = this.pddRouteName;
        if (str5 == null ? goodsMallEntity.pddRouteName != null : !l.R(str5, goodsMallEntity.pddRouteName)) {
            return false;
        }
        MallInfo.Dsr dsr = this.dsr;
        if (dsr == null ? goodsMallEntity.dsr != null : !dsr.equals(goodsMallEntity.dsr)) {
            return false;
        }
        String str6 = this.mallServiceTag;
        if (str6 == null ? goodsMallEntity.mallServiceTag != null : !l.R(str6, goodsMallEntity.mallServiceTag)) {
            return false;
        }
        String str7 = this.salesTip;
        if (str7 == null ? goodsMallEntity.salesTip != null : !l.R(str7, goodsMallEntity.salesTip)) {
            return false;
        }
        String str8 = this.goodsNumDesc;
        if (str8 == null ? goodsMallEntity.goodsNumDesc != null : !l.R(str8, goodsMallEntity.goodsNumDesc)) {
            return false;
        }
        MallBrandTag mallBrandTag = this.mallBrandTag;
        MallBrandTag mallBrandTag2 = goodsMallEntity.mallBrandTag;
        if (mallBrandTag != null) {
            return mallBrandTag.equals(mallBrandTag2);
        }
        return mallBrandTag2 == null;
    }

    private boolean abMallNewStyle() {
        if (this.abMallNewStyle == null) {
            this.abMallNewStyle = Boolean.valueOf(com.xunmeng.pinduoduo.goods.a.b.h());
        }
        return p.g(this.abMallNewStyle);
    }

    public static GoodsMallEntity fromMallInfo(MallInfo mallInfo, String str, String str2, String str3) {
        if (mallInfo == null) {
            return null;
        }
        GoodsMallEntity goodsMallEntity = new GoodsMallEntity();
        goodsMallEntity.setMallId(mallInfo.mall_id);
        goodsMallEntity.setMallName(mallInfo.mall_name);
        goodsMallEntity.setMallLogo(mallInfo.logo);
        goodsMallEntity.setGoodsNum(mallInfo.goods_num);
        goodsMallEntity.setPddRoute(str);
        goodsMallEntity.setPddRouteName(str2);
        goodsMallEntity.setDsr(mallInfo.getDsr());
        goodsMallEntity.setMallServiceTag(str3);
        goodsMallEntity.setSalesTip(mallInfo.salesTip);
        goodsMallEntity.setGoodsNumDesc(mallInfo.goodsNumDesc);
        return goodsMallEntity;
    }

    public String getBrandTagLink() {
        MallBrandTag mallBrandTag = this.mallBrandTag;
        if (mallBrandTag == null) {
            return null;
        }
        return mallBrandTag.getBrandTagLink();
    }

    public int getTagHeight() {
        MallBrandTag mallBrandTag = this.mallBrandTag;
        if (mallBrandTag == null) {
            return 0;
        }
        return mallBrandTag.getBrandTagHeight();
    }

    public int getTagWidth() {
        MallBrandTag mallBrandTag = this.mallBrandTag;
        if (mallBrandTag == null) {
            return 0;
        }
        return mallBrandTag.getBrandTagWidth();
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
        String str = this.mallId;
        int i10 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i11 = i * 31;
        String str2 = this.mallName;
        if (str2 != null) {
            i2 = l.i(str2);
        } else {
            i2 = 0;
        }
        int i12 = (((i11 + i2) * 31) + this.mallShowType) * 31;
        String str3 = this.mallLogo;
        if (str3 != null) {
            i3 = l.i(str3);
        } else {
            i3 = 0;
        }
        long j = this.goodsNum;
        int i13 = (((i12 + i3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str4 = this.pddRoute;
        if (str4 != null) {
            i4 = l.i(str4);
        } else {
            i4 = 0;
        }
        int i14 = (i13 + i4) * 31;
        String str5 = this.pddRouteName;
        if (str5 != null) {
            i5 = l.i(str5);
        } else {
            i5 = 0;
        }
        int i15 = (i14 + i5) * 31;
        MallInfo.Dsr dsr = this.dsr;
        if (dsr != null) {
            i6 = l.q(dsr);
        } else {
            i6 = 0;
        }
        int i16 = (i15 + i6) * 31;
        String str6 = this.mallServiceTag;
        if (str6 != null) {
            i7 = l.i(str6);
        } else {
            i7 = 0;
        }
        int i17 = (i16 + i7) * 31;
        String str7 = this.salesTip;
        if (str7 != null) {
            i8 = l.i(str7);
        } else {
            i8 = 0;
        }
        int i18 = (i17 + i8) * 31;
        String str8 = this.goodsNumDesc;
        if (str8 != null) {
            i9 = l.i(str8);
        } else {
            i9 = 0;
        }
        int i19 = (i18 + i9) * 31;
        MallBrandTag mallBrandTag = this.mallBrandTag;
        if (mallBrandTag != null) {
            i10 = mallBrandTag.hashCode();
        }
        return ((i19 + i10) * 31) + (this.isFlagShip ? 1 : 0);
    }

    public boolean isNewMallStyle() {
        JsonElement jsonElement;
        JsonObject jsonObject = this.extras;
        if (jsonObject == null || (jsonElement = jsonObject.get("13")) == null || !jsonElement.isJsonPrimitive() || !abMallNewStyle() || !Boolean.TRUE.equals(Boolean.valueOf(jsonElement.getAsBoolean()))) {
            return false;
        }
        return true;
    }

    public MallInfo toMallInfo() {
        MallInfo mallInfo = new MallInfo();
        mallInfo.mall_id = this.mallId;
        mallInfo.goods_num = this.goodsNum;
        mallInfo.logo = this.mallLogo;
        mallInfo.mall_name = this.mallName;
        return mallInfo;
    }

    @Override // com.xunmeng.pinduoduo.entity.IBrandMall
    public String getImageUrl() {
        return getBrandTagLink();
    }

    @Override // com.xunmeng.pinduoduo.entity.IBrandMall
    public String getRouteUrl() {
        return getPddRoute();
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class MallLogo {
        @SerializedName("logo_height")
        private int height;
        @SerializedName("logo_type")
        private int logoType;
        @SerializedName("logo_url")
        private String logoUrl;
        @SerializedName("logo_width")
        private int width;

        public void setHeight(int i) {
            this.height = i;
        }

        public void setLogoType(int i) {
            this.logoType = i;
        }

        public void setLogoUrl(String str) {
            this.logoUrl = str;
        }

        public void setWidth(int i) {
            this.width = i;
        }

        public int getHeight() {
            return this.height;
        }

        public int getLogoType() {
            return this.logoType;
        }

        public String getLogoUrl() {
            return this.logoUrl;
        }

        public int getWidth() {
            return this.width;
        }
    }

    public void setBackgroundImage(String str) {
        this.backgroundImage = str;
    }

    public void setBrandGoodsSourceDesc(String str) {
        this.brandGoodsSourceDesc = str;
    }

    public void setChatMid(String str) {
        this.chatMid = str;
    }

    public void setDsr(MallInfo.Dsr dsr) {
        this.dsr = dsr;
    }

    public void setFlagShip(boolean z) {
        this.isFlagShip = z;
    }

    public void setGoodsNum(long j) {
        this.goodsNum = j;
    }

    public void setGoodsNumDesc(String str) {
        this.goodsNumDesc = str;
    }

    public void setMallBrandTag(MallBrandTag mallBrandTag) {
        this.mallBrandTag = mallBrandTag;
    }

    public void setMallId(String str) {
        this.mallId = str;
    }

    public void setMallLogo(String str) {
        this.mallLogo = str;
    }

    public void setMallLogoList(List<MallLogo> list) {
        this.mallLogoList = list;
    }

    public void setMallName(String str) {
        this.mallName = str;
    }

    public void setMallOnlineStatus(GoodsMallOnlineStatus goodsMallOnlineStatus) {
        this.mallOnlineStatus = goodsMallOnlineStatus;
    }

    public void setMallServiceTag(String str) {
        this.mallServiceTag = str;
    }

    public void setMallShowType(int i) {
        this.mallShowType = i;
    }

    public void setMallSn(String str) {
        this.mallSn = str;
    }

    public void setPddRoute(String str) {
        this.pddRoute = str;
    }

    public void setPddRouteName(String str) {
        this.pddRouteName = str;
    }

    public void setSalesTip(String str) {
        this.salesTip = str;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class c {
        @SerializedName("icon_url")

        /* renamed from: a  reason: collision with root package name */
        public String f15821a;
        @SerializedName("icon_width")
        public int b;
        @SerializedName("icon_height")
        public int c;
        @SerializedName("title")
        public String d;
        @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION)
        public String e;
        @SerializedName("action_params")
        public d f;
        @SerializedName("bg_img_url")
        public String g;
        @SerializedName("mall_page_head_show_tag_volist")
        public List<e> h;

        public String i() {
            return this.e;
        }

        public d j() {
            return this.f;
        }

        public String k() {
            return this.f15821a;
        }

        public int l() {
            return this.c;
        }

        public int m() {
            return this.b;
        }

        public String n() {
            return this.d;
        }

        public String o() {
            return this.g;
        }

        public List<e> p() {
            return this.h;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class d {
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
        private String b;

        public String a() {
            return this.b;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class e {
        @SerializedName("desc")

        /* renamed from: a  reason: collision with root package name */
        public String f15822a;

        public String b() {
            return this.f15822a;
        }
    }

    public String getBackgroundImage() {
        return this.backgroundImage;
    }

    public String getBrandGoodsSourceDesc() {
        return this.brandGoodsSourceDesc;
    }

    public String getChatMid() {
        return this.chatMid;
    }

    public MallInfo.Dsr getDsr() {
        return this.dsr;
    }

    public JsonObject getExtras() {
        return this.extras;
    }

    public String getGlobalMallSn() {
        return this.globalMallSn;
    }

    public long getGoodsNum() {
        return this.goodsNum;
    }

    public String getGoodsNumDesc() {
        return this.goodsNumDesc;
    }

    public MallBrandTag getMallBrandTag() {
        return this.mallBrandTag;
    }

    public b getMallFavVo() {
        return this.mallFavVo;
    }

    public c getMallHeadPromiseCell() {
        return this.mallHeadPromiseCell;
    }

    public String getMallId() {
        return this.mallId;
    }

    public String getMallLogo() {
        return this.mallLogo;
    }

    public List<MallLogo> getMallLogoList() {
        return this.mallLogoList;
    }

    @Override // com.xunmeng.pinduoduo.entity.IBrandMall
    public String getMallName() {
        return this.mallName;
    }

    public GoodsMallOfficialQualification getMallOfficialQualification() {
        return this.mallOfficialQualification;
    }

    public GoodsMallOnlineStatus getMallOnlineStatus() {
        return this.mallOnlineStatus;
    }

    public String getMallServiceTag() {
        return this.mallServiceTag;
    }

    public int getMallShowType() {
        return this.mallShowType;
    }

    public String getMallSn() {
        return this.mallSn;
    }

    public String getPddRoute() {
        return this.pddRoute;
    }

    public String getPddRouteName() {
        return this.pddRouteName;
    }

    public String getSalesTip() {
        return this.salesTip;
    }

    public boolean isFlagShip() {
        return this.isFlagShip;
    }
}
