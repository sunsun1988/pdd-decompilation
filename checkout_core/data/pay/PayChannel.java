package com.xunmeng.pinduoduo.checkout_core.data.pay;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.checkout_core.data.CssVO;
import com.xunmeng.pinduoduo.checkout_core.data.pay.PayGroupStatus;
import com.xunmeng.pinduoduo.goods.entity.RulerTag;
import com.xunmeng.pinduoduo.pay_core.entity.heytap.HeyTapInstallmentExtraDataVo;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.sku_service.entity.PayButtonContent;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class PayChannel {
    @SerializedName("app_id")
    private String appId;
    @SerializedName("pay_button_content")
    private List<PayButtonContent> buttonContent;
    @SerializedName("channel")
    private String channel;
    @SerializedName("channel_group_type")
    private int channelGroupType;
    @SerializedName("credit_installment_extra_data_vo")
    private d creditInstallmentExtraDataVo;
    @SerializedName("default_selected")
    private boolean defSelected;
    @SerializedName("disable_append_content")
    private boolean disableAppendContent;
    @SerializedName("disable_content_vo")
    private a disableContent;
    @SerializedName("display")
    private boolean display;
    @SerializedName("duo_duo_available_bind_card_list")
    private List<b> duoDuoAvailableBindCardList;
    @SerializedName("duo_duo_bind_card_volist")
    private List<b> duoDuoBindCardVOList;
    @SerializedName("enable")
    private boolean enable;
    @SerializedName("expanding")
    private boolean expanding;
    @SerializedName("ext_info")
    private e extInfo;
    @SerializedName("hey_tap_installment_extra_data_vo")
    private HeyTapInstallmentExtraDataVo heyTapInstallmentExtraDataVo;
    @SerializedName("need_execute_prepay")
    private Boolean needExecutePrepay;
    @SerializedName("order_vo")
    private com.xunmeng.pinduoduo.checkout_core.data.h orderVO;
    @SerializedName("pay_button_content_vo")
    private c payButtonContentVo;
    @SerializedName("pay_content_vo")
    private a payContentVO;
    @SerializedName("pay_icon_content")
    private String payIconContent;
    @SerializedName("sub_pay_content_vo")
    private a paySubContentVO;
    @SerializedName("pre_show_sub_content_vo")
    private a preShowSubContentVo;
    @SerializedName(RulerTag.RANK)
    private int rank;
    @SerializedName("refresh")
    private boolean refresh;
    @SerializedName("selected")
    private boolean selected;
    @SerializedName("signed")
    private boolean sign;
    @SerializedName("sku_pay_description")
    private List<PayButtonContent> skuPayDescriptions;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class IconContentVO implements com.xunmeng.pinduoduo.sku_service.entity.i {
        private static final String ICON_TYPE = "icon";
        private static final String TEXT_TYPE = "text";
        @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)
        private String content;
        @SerializedName("css_vo")
        private CssVO cssVO;
        @SerializedName("icon_url")
        private String iconUrl;
        @SerializedName("style")
        private String style;
        @SerializedName("type")
        private String type;

        private boolean textType() {
            return l.R("text", this.type);
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public int getIconHeight() {
            CssVO cssVO = this.cssVO;
            if (cssVO != null) {
                return cssVO.getIconHeight();
            }
            return 0;
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public int getIconWidth() {
            CssVO cssVO = this.cssVO;
            if (cssVO != null) {
                return cssVO.getIconWidth();
            }
            return 0;
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public String getRichColor() {
            CssVO cssVO = this.cssVO;
            if (cssVO != null) {
                return cssVO.getFontColor();
            }
            return null;
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public int getRichTxtSize() {
            CssVO cssVO = this.cssVO;
            if (cssVO != null) {
                return cssVO.getFontSize();
            }
            return 0;
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public Boolean getBold() {
            return com.xunmeng.pinduoduo.sku_service.entity.j.g(this);
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public Boolean getImgRound() {
            return com.xunmeng.pinduoduo.sku_service.entity.j.h(this);
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public List getMargins() {
            return com.xunmeng.pinduoduo.sku_service.entity.j.i(this);
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public String getRichBgColor() {
            return com.xunmeng.pinduoduo.sku_service.entity.j.c(this);
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public String getRichTxt() {
            if (textType()) {
                return this.content;
            }
            return null;
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public int getRichType() {
            return com.xunmeng.pinduoduo.sku_service.entity.j.a(this);
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public int getRichVerticalOffset() {
            return com.xunmeng.pinduoduo.sku_service.entity.j.j(this);
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public String getIconString() {
            return this.iconUrl;
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public String getRichStyle() {
            return this.style;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)

        /* renamed from: a  reason: collision with root package name */
        public String f13188a;
        @SerializedName("css_vo")
        public CssVO b;
        @SerializedName(PayChannel.IconContentVO.TYPE_ICON)
        public String c;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b {
        @SerializedName("bank_code")

        /* renamed from: a  reason: collision with root package name */
        public String f13189a;
        @SerializedName("bank_content")
        public List<PayGroupStatus.GroupContent> b;
        @SerializedName("bank_sub_content")
        public List<PayGroupStatus.GroupContent> c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ PayButtonContent lambda$getButtonContent$1$PayChannel(List list) {
        return (PayButtonContent) l.y(list, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean lambda$getButtonContent$0$PayChannel(List list) {
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    public boolean isValidDuoDuoAvBindCard() {
        List<b> list = this.duoDuoAvailableBindCardList;
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    public boolean isValidDuoDuoBindCardVO() {
        List<b> list = this.duoDuoBindCardVOList;
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    public List<PayButtonContent> getButtonContent() {
        if (com.xunmeng.pinduoduo.checkout_core.a.b.n()) {
            return this.buttonContent;
        }
        PayButtonContent payButtonContent = (PayButtonContent) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.buttonContent).g(com.xunmeng.pinduoduo.checkout_core.data.pay.a.f13190a).h(com.xunmeng.pinduoduo.checkout_core.data.pay.b.f13191a).j(null);
        if (payButtonContent == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(payButtonContent);
        return arrayList;
    }

    public void setButtonContent(List<PayButtonContent> list) {
        this.buttonContent = list;
    }

    public void setChannelGroupType(int i) {
        this.channelGroupType = i;
    }

    public void setDuoDuoAvailableBindCardList(List<b> list) {
        this.duoDuoAvailableBindCardList = list;
    }

    public void setDuoDuoBindCardVOList(List<b> list) {
        this.duoDuoBindCardVOList = list;
    }

    public void setExtInfo(e eVar) {
        this.extInfo = eVar;
    }

    public void setOrderVO(com.xunmeng.pinduoduo.checkout_core.data.h hVar) {
        this.orderVO = hVar;
    }

    public void setPayIconContent(String str) {
        this.payIconContent = str;
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }

    public void setSkuContent(List<PayButtonContent> list) {
        this.skuPayDescriptions = list;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class c {
        @SerializedName("pay_button_main_content")
        private List<PayButtonContent> c;
        @SerializedName("pay_button_sub_content")
        private List<PayButtonContent> d;

        public List<PayButtonContent> a() {
            return this.c;
        }

        public List<PayButtonContent> b() {
            return this.d;
        }
    }

    public String getAppId() {
        return this.appId;
    }

    public String getChannel() {
        return this.channel;
    }

    public int getChannelGroupType() {
        return this.channelGroupType;
    }

    public d getCreditInstallmentExtraDataVo() {
        return this.creditInstallmentExtraDataVo;
    }

    public boolean getDisableAppendContent() {
        return this.disableAppendContent;
    }

    public a getDisableContent() {
        return this.disableContent;
    }

    public List<b> getDuoDuoAvailableBindCardList() {
        return this.duoDuoAvailableBindCardList;
    }

    public List<b> getDuoDuoBindCardVOList() {
        return this.duoDuoBindCardVOList;
    }

    public e getExtInfo() {
        return this.extInfo;
    }

    public HeyTapInstallmentExtraDataVo getHeyTapInstallmentExtraDataVo() {
        return this.heyTapInstallmentExtraDataVo;
    }

    public com.xunmeng.pinduoduo.checkout_core.data.h getOrderVO() {
        return this.orderVO;
    }

    public c getPayButtonContentVo() {
        return this.payButtonContentVo;
    }

    public a getPayContentVO() {
        return this.payContentVO;
    }

    public String getPayIconContent() {
        return this.payIconContent;
    }

    public a getPaySubContentVO() {
        return this.paySubContentVO;
    }

    public a getPreShowSubContentVo() {
        return this.preShowSubContentVo;
    }

    public int getRank() {
        return this.rank;
    }

    public List<PayButtonContent> getSkuContent() {
        return this.skuPayDescriptions;
    }

    public boolean isDefSelected() {
        return this.defSelected;
    }

    public boolean isDisplay() {
        return this.display;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public boolean isExpanding() {
        return this.expanding;
    }

    public Boolean isNeedExecutePrepay() {
        return this.needExecutePrepay;
    }

    public boolean isRefresh() {
        return this.refresh;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public boolean isSign() {
        return this.sign;
    }
}
