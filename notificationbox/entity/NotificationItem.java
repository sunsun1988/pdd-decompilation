package com.xunmeng.pinduoduo.notificationbox.entity;

import android.text.TextUtils;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.push.PushEntity;
import java.util.Comparator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class NotificationItem implements Comparable<NotificationItem> {
    public static final int STATUS_ORDER_EXPRESS_SHOWING_COLLAPSED = 0;
    public static final int STATUS_ORDER_EXPRESS_SHOWING_EXPAND = 2;
    public static com.android.efix.a efixTag;
    private AgreeRefundInfo agreeRefundHotArea;
    private BrandInfo brandInfo;
    public CellActionInfo cellActionInfo;
    public CouponRevision coupon;
    private DynamicLegoInfo dynamicLegoInfo;
    public String expressMessageSource;
    private ExtensionInfo extensionInfo;
    private transient a foldBean;
    public String format;
    public final boolean hasBoxImage;
    public transient boolean hasClickedSpread;
    private HotAreaInfo hotAreaInfo;
    private boolean isLegoV1Template;
    private TemplateInfo legoTemplateInfo;
    private MainArticle mainArticle;
    public transient long mallId;
    private b msgTag;
    public final String notificationId;
    public transient String orderSn;
    public String originMsgData;
    private PaymentInfo paymentInfo;
    public final PushEntity pushEntity;
    private List<SubArticle> subArticles;
    public NotificationTemplate template;
    public long timeStamp;
    public final boolean useTemplate;
    private WalletNoticeInfo walletNoticeInfo;
    private WalletRedPackage walletRedPackage;
    public int legoAreaHeight = -1;
    public transient int subOrderExpressShowingStatus = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ int lambda$getComparator$0$NotificationItem(NotificationItem notificationItem, NotificationItem notificationItem2) {
        if (notificationItem == null && notificationItem2 == null) {
            return 0;
        }
        if (notificationItem == null) {
            return 1;
        }
        if (notificationItem2 == null) {
            return -1;
        }
        long j = notificationItem2.timeStamp;
        long j2 = notificationItem.timeStamp;
        if (j > j2) {
            return 1;
        }
        if (j < j2) {
            return -1;
        }
        PushEntity pushEntity = notificationItem.pushEntity;
        if (pushEntity == null && notificationItem2.pushEntity == null) {
            return 0;
        }
        if (pushEntity == null) {
            return 1;
        }
        PushEntity pushEntity2 = notificationItem2.pushEntity;
        if (pushEntity2 == null) {
            return -1;
        }
        if (pushEntity2.getSend_time_ms() > notificationItem.pushEntity.getSend_time_ms()) {
            return 1;
        }
        return notificationItem2.pushEntity.getSend_time_ms() < notificationItem.pushEntity.getSend_time_ms() ? -1 : 0;
    }

    public boolean equals(Object obj) {
        e c = d.c(new Object[]{obj}, this, efixTag, false, 10054);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationItem)) {
            return false;
        }
        NotificationItem notificationItem = (NotificationItem) obj;
        if (this.timeStamp != notificationItem.timeStamp || this.useTemplate != notificationItem.useTemplate) {
            return false;
        }
        PushEntity pushEntity = this.pushEntity;
        if (pushEntity == null ? notificationItem.pushEntity != null : !pushEntity.equals(notificationItem.pushEntity)) {
            return false;
        }
        String str = this.notificationId;
        if (str == null ? notificationItem.notificationId != null : !l.R(str, notificationItem.notificationId)) {
            return false;
        }
        if (this.isLegoV1Template != notificationItem.isLegoV1Template) {
            return false;
        }
        NotificationTemplate notificationTemplate = this.template;
        NotificationTemplate notificationTemplate2 = notificationItem.template;
        if (notificationTemplate != null) {
            return notificationTemplate.equals(notificationTemplate2);
        }
        return notificationTemplate2 == null;
    }

    public a getFoldBean() {
        e c = d.c(new Object[0], this, efixTag, false, 10060);
        if (c.f1422a) {
            return (a) c.b;
        }
        if (this.foldBean == null) {
            this.foldBean = new a();
        }
        return this.foldBean;
    }

    public b getMsgTag() {
        e c = d.c(new Object[0], this, efixTag, false, 10059);
        if (c.f1422a) {
            return (b) c.b;
        }
        if (this.msgTag == null) {
            this.msgTag = new b();
        }
        return this.msgTag;
    }

    public boolean hasSubArticles() {
        e c = d.c(new Object[0], this, efixTag, false, 10048);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        List<SubArticle> list = this.subArticles;
        return list != null && l.u(list) > 0;
    }

    public int hashCode() {
        int i;
        int i2;
        e c = d.c(new Object[0], this, efixTag, false, 10057);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        PushEntity pushEntity = this.pushEntity;
        if (pushEntity != null) {
            i = pushEntity.hashCode();
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str = this.notificationId;
        if (str != null) {
            i2 = l.i(str);
        } else {
            i2 = 0;
        }
        long j = this.timeStamp;
        int i4 = (((((((i3 + i2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.useTemplate ? 1 : 0)) * 31) + (this.isLegoV1Template ? 1 : 0)) * 31;
        NotificationTemplate notificationTemplate = this.template;
        return i4 + (notificationTemplate != null ? notificationTemplate.hashCode() : 0);
    }

    public boolean isDynamicLegoCard() {
        e c = d.c(new Object[0], this, efixTag, false, 10052);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        DynamicLegoInfo dynamicLegoInfo = this.dynamicLegoInfo;
        return dynamicLegoInfo != null && dynamicLegoInfo.isValid();
    }

    public boolean isLegoV8Template() {
        e c = d.c(new Object[0], this, efixTag, false, 10051);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        TemplateInfo templateInfo = this.legoTemplateInfo;
        if (templateInfo == null || !templateInfo.isValid()) {
            return false;
        }
        return !TextUtils.isEmpty(this.legoTemplateInfo.getLegoV8Template());
    }

    @Override // java.lang.Comparable
    public int compareTo(NotificationItem notificationItem) {
        if (this.timeStamp - notificationItem.timeStamp > 0) {
            return -1;
        }
        return 1;
    }

    public boolean hasMainArticle() {
        if (this.mainArticle != null) {
            return true;
        }
        return false;
    }

    public NotificationItem(PushEntity pushEntity, String str, long j) {
        boolean z;
        boolean z2 = false;
        this.pushEntity = pushEntity;
        this.notificationId = str;
        this.timeStamp = j;
        if (pushEntity != null && pushEntity.getTemplate() != null && !pushEntity.getTemplate().isJsonNull()) {
            z = true;
        } else {
            z = false;
        }
        this.useTemplate = z;
        if (!z && pushEntity != null && !TextUtils.isEmpty(pushEntity.getBox_image())) {
            z2 = true;
        }
        this.hasBoxImage = z2;
    }

    public void setAgreeRefundHotArea(AgreeRefundInfo agreeRefundInfo) {
        this.agreeRefundHotArea = agreeRefundInfo;
    }

    public void setBrandInfo(BrandInfo brandInfo) {
        this.brandInfo = brandInfo;
    }

    public void setCoupon(CouponRevision couponRevision) {
        this.coupon = couponRevision;
    }

    public void setDynamicLegoInfo(DynamicLegoInfo dynamicLegoInfo) {
        this.dynamicLegoInfo = dynamicLegoInfo;
    }

    public void setExtensionInfo(ExtensionInfo extensionInfo) {
        this.extensionInfo = extensionInfo;
    }

    public void setFoldBean(a aVar) {
        this.foldBean = aVar;
    }

    public void setHotAreaInfo(HotAreaInfo hotAreaInfo) {
        this.hotAreaInfo = hotAreaInfo;
    }

    public void setLegoTemplateInfo(TemplateInfo templateInfo) {
        this.legoTemplateInfo = templateInfo;
    }

    public void setLegoV1Template(boolean z) {
        this.isLegoV1Template = z;
    }

    public void setMainArticle(MainArticle mainArticle) {
        this.mainArticle = mainArticle;
    }

    public void setMsgTag(b bVar) {
        this.msgTag = bVar;
    }

    public void setPaymentInfo(PaymentInfo paymentInfo) {
        this.paymentInfo = paymentInfo;
    }

    public void setSubArticles(List<SubArticle> list) {
        this.subArticles = list;
    }

    public void setTemplate(NotificationTemplate notificationTemplate) {
        this.template = notificationTemplate;
    }

    public void setWalletNoticeInfo(WalletNoticeInfo walletNoticeInfo) {
        this.walletNoticeInfo = walletNoticeInfo;
    }

    public void setWalletRedPackage(WalletRedPackage walletRedPackage) {
        this.walletRedPackage = walletRedPackage;
    }

    public static Comparator<NotificationItem> getComparator() {
        return c.f18468a;
    }

    public AgreeRefundInfo getAgreeRefundHotArea() {
        return this.agreeRefundHotArea;
    }

    public BrandInfo getBrandInfo() {
        return this.brandInfo;
    }

    public DynamicLegoInfo getDynamicLegoInfo() {
        return this.dynamicLegoInfo;
    }

    public ExtensionInfo getExtensionInfo() {
        return this.extensionInfo;
    }

    public HotAreaInfo getHotAreaInfo() {
        return this.hotAreaInfo;
    }

    public TemplateInfo getLegoTemplateInfo() {
        return this.legoTemplateInfo;
    }

    public MainArticle getMainArticle() {
        return this.mainArticle;
    }

    public PaymentInfo getPaymentInfo() {
        return this.paymentInfo;
    }

    public List<SubArticle> getSubArticles() {
        return this.subArticles;
    }

    public NotificationTemplate getTemplate() {
        return this.template;
    }

    public WalletNoticeInfo getWalletNoticeInfo() {
        return this.walletNoticeInfo;
    }

    public WalletRedPackage getWalletRedPackage() {
        return this.walletRedPackage;
    }

    public boolean isLegoV1Template() {
        return false;
    }
}
