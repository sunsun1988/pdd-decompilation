package com.xunmeng.pinduoduo.social.common.entity;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.util.ac;
import com.xunmeng.pinduoduo.social.common.util.bi;
import com.xunmeng.pinduoduo.social.common.util.ci;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class Moment {
    public static com.android.efix.a efixTag;
    private AddRecUserFriends addRecUserFriends;
    @SerializedName("ads_config")
    private AdsConfig adsConfig;
    @SerializedName("at_info")
    private AtInfo atInfo;
    @SerializedName("avatar_goods")
    private AvatarFooter avatarGoods;
    @SerializedName("birth_info")
    private BirthInfo birthInfo;
    private Brand brand;
    @SerializedName("broadcast_description")
    private UniversalDetailConDef broadcastDescription;
    @SerializedName("broadcast_sn")
    private String broadcastSn;
    @SerializedName("comment_cursor")
    private String commentCursor;
    @SerializedName("comments")
    private List<Comment> comments;
    @SerializedName("delete_confirm_window")
    private DeleteConfirmWindow deleteConfirmWindow;
    @Expose
    private boolean descriptionAdapted;
    @SerializedName("footer")
    private UniversalDetailConDef dynamicLinkText;
    @SerializedName("map")
    private Event event;
    @SerializedName("extra_info")
    private ExtraInfo extraInfo;
    @SerializedName("fold_limit_count")
    private int foldLimitCount;
    @SerializedName("follow_buy_friend")
    private List<User> followBuyFriend;
    @SerializedName("follow_buy_goods")
    private Goods followBuyGoods;
    @SerializedName("follow_buy_list")
    private List<User> followBuyList;
    @SerializedName("friend_assist_info")
    private FriendAssistInfo friendAssistInfo;
    private Goods goods;
    @SerializedName("goods_list")
    private List<Goods> goodsList;
    @SerializedName("group_role")
    private int groupRole;
    @Expose
    private boolean hasListDataMore;
    @Expose
    private boolean hideGap;
    @SerializedName(alternate = {"rec_track"}, value = "i_rec")
    private String iRec;
    @Expose
    private int idx;
    @Expose
    private int index;
    @Expose
    private boolean isShowHotTitle;
    @Expose
    private boolean is_comment_load;
    @SerializedName("order_live")
    private LiveOrder liveOrder;
    private Mall mall;
    @SerializedName("feed_video")
    private MallFeedVideo mallFeedVideo;
    @SerializedName("quoted_review_info")
    private MallForwardReview mallForwardReview;
    @SerializedName("live_info")
    private MallLiveInfo mallLiveInfo;
    @SerializedName("mall_lottery_info")
    private MallLotteryInfo mallLotteryInfo;
    @SerializedName("mall_update_info")
    private MallUpdateInfo mallUpdateInfo;
    private Medal medal;
    private transient int moduleType;
    private transient boolean needLocateTop;
    private Order order;
    @SerializedName("order_style")
    private int orderStyle;
    @SerializedName("quick_comment_config")
    private QuickCommentConfig quickCommentConfig;
    @SerializedName("quick_reply_info")
    private QuickReplyInfo quickReplyInfo;
    @SerializedName(alternate = {"liked"}, value = "quoted")
    private boolean quoted;
    @Expose
    private int quoter_status;
    @SerializedName(alternate = {"like_infos"}, value = "quoters")
    private List<User> quoters;
    @Expose
    private int recHistoryType;
    private Recommend recommend;
    @SerializedName("red_envelope_info")
    private RedEnvelopeInfo redEnvelopeInfo;
    @SerializedName("refer_friends")
    private UniversalDetailConDef referFriends;
    @SerializedName("remind_list")
    private List<User> remindList;
    @SerializedName("remind_text")
    private String remindText;
    private Review review;
    @SerializedName("route_type")
    private int routeType;
    @SerializedName("route_url")
    private String routeUrl;
    @SerializedName("share_info")
    private ShareInfo shareInfo;
    @SerializedName("share_order_list")
    private List<ShareOrder> shareOrderList;
    @SerializedName("show_follow_buy_red")
    private boolean showFollowBuyRed;
    private transient boolean showGuideAtFriendsTail;
    @SerializedName("show_limit_count")
    private int showLimitCount;
    private transient boolean showModuleMomentRecentIcon;
    @Expose
    private boolean showQuoter;
    private transient boolean showStarFriendAddGuideTip;
    @SerializedName("storage_type")
    private int storageType;
    @SerializedName("subscribe_friend_info")
    private SubscribeFriendInfo subscribeFriendInfo;
    @SerializedName("timeline_tags")
    private TagFactory tags;
    @SerializedName("template_detail")
    private List<UniversalDetailConDef> templateDetail;
    @SerializedName("template_share")
    private TemplateShare templateShare;
    @SerializedName("template_support_version")
    private String templateSupportVersion;
    @SerializedName("timeline_name")
    private String timelineName;
    private long timestamp;
    @SerializedName("tip_code")
    private int tipCode;
    @SerializedName("tip_content")
    private String tipContent;
    @SerializedName("tip_text")
    private String tipText;
    @SerializedName("tip_type")
    private int tipType;
    @SerializedName("title")
    private UniversalDetailConDef title;
    @SerializedName("top_text")
    private UniversalDetailConDef topText;
    private int type;
    private User user;
    @SerializedName("order_video")
    private VideoOrder videoOrder;
    @Expose
    private int trendSourceType = -1;
    @Expose
    private String defaultReviewId = ac.a();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class Brand {
        public static com.android.efix.a efixTag;
        @SerializedName("brand_id")
        private String brandId;
        @SerializedName("brand_name")
        private String brandName;
        @SerializedName("brand_icon")
        private IconTag brandTag;
        @SerializedName("goods_num")
        private long goodsNum;
        @SerializedName("icon_url")
        private String iconUrl;
        @SerializedName("is_valid")
        private boolean isValid;
        @SerializedName("jump_url")
        private String jumpUrl;
        @SerializedName("order_num")
        private long orderNum;
        @SerializedName("order_num_show")
        private String orderNumShow;

        public boolean equals(Object obj) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{obj}, this, efixTag, false, 13725);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            String str = this.brandId;
            String str2 = ((Brand) obj).brandId;
            if (str != null) {
                return com.xunmeng.pinduoduo.aop_defensor.l.R(str, str2);
            }
            return str2 == null;
        }

        public int hashCode() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13728);
            if (c.f1422a) {
                return ((Integer) c.b).intValue();
            }
            String str = this.brandId;
            if (str != null) {
                return com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            }
            return 0;
        }

        public String toString() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13731);
            if (c.f1422a) {
                return (String) c.b;
            }
            return "Brand{brandId='" + this.brandId + "', brandName='" + this.brandName + "', goodsNum=" + this.goodsNum + ", orderNum=" + this.orderNum + ", isValid=" + this.isValid + ", jumpUrl='" + this.jumpUrl + "', iconUrl='" + this.iconUrl + "', brandTag=" + this.brandTag + '}';
        }

        public String getIconUrl() {
            String str = this.iconUrl;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public String getJumpUrl() {
            String str = this.jumpUrl;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public void setBrandId(String str) {
            this.brandId = str;
        }

        public void setBrandName(String str) {
            this.brandName = str;
        }

        public void setBrandTag(IconTag iconTag) {
            this.brandTag = iconTag;
        }

        public void setGoodsNum(long j) {
            this.goodsNum = j;
        }

        public void setIconUrl(String str) {
            this.iconUrl = str;
        }

        public void setJumpUrl(String str) {
            this.jumpUrl = str;
        }

        public void setOrderNum(long j) {
            this.orderNum = j;
        }

        public void setOrderNumShow(String str) {
            this.orderNumShow = str;
        }

        public void setValid(boolean z) {
            this.isValid = z;
        }

        public String getBrandId() {
            return this.brandId;
        }

        public String getBrandName() {
            return this.brandName;
        }

        public IconTag getBrandTag() {
            return this.brandTag;
        }

        public long getGoodsNum() {
            return this.goodsNum;
        }

        public long getOrderNum() {
            return this.orderNum;
        }

        public String getOrderNumShow() {
            return this.orderNumShow;
        }

        public boolean isValid() {
            return this.isValid;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class Event {
        public static com.android.efix.a efixTag;
        private String addition;
        private String desc;
        @SerializedName("forward_url")
        private String forwardUrl;
        @SerializedName("pic_text")
        private String picText;
        @SerializedName("pic_url")
        private String picUrl;
        private String title;

        public String toString() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13717);
            if (c.f1422a) {
                return (String) c.b;
            }
            return "Event{title='" + this.title + "', desc='" + this.desc + "', picUrl='" + this.picUrl + "', addition='" + this.addition + "', forwardUrl='" + this.forwardUrl + "', picText='" + this.picText + "'}";
        }

        public String getForwardUrl() {
            String str = this.forwardUrl;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public String getPicUrl() {
            String str = this.picUrl;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public void setAddition(String str) {
            this.addition = str;
        }

        public void setDesc(String str) {
            this.desc = str;
        }

        public void setForwardUrl(String str) {
            this.forwardUrl = str;
        }

        public void setPicText(String str) {
            this.picText = str;
        }

        public void setPicUrl(String str) {
            this.picUrl = str;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public String getAddition() {
            return this.addition;
        }

        public String getDesc() {
            return this.desc;
        }

        public String getPicText() {
            return this.picText;
        }

        public String getTitle() {
            return this.title;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class Goods {
        public static com.android.efix.a efixTag;
        @SerializedName("append_tags")
        private List<TextTag> appendTags;
        @SerializedName("avatar_goods")
        private AvatarFooter avatarGoods;
        private transient CharSequence cacheGoodsPriceSpan;
        @SerializedName("coupon_promo_price")
        private Long couponPromoPrice;
        @SerializedName("discount_amount")
        private Long discountAmount;
        @SerializedName("gallery_list")
        private List<String> galleryList;
        @SerializedName("goods_id")
        private String goodsId;
        @SerializedName("goods_link_url")
        private String goodsLinkUrl;
        @SerializedName("goods_name")
        private String goodsName;
        @SerializedName("goods_reservation")
        private String goodsReservation;
        @SerializedName("goods_sold_out_page_link_url")
        private String goodsSoldOutPageLinkUrl;
        @SerializedName("goods_status")
        private int goodsStatus;
        @SerializedName("goods_sub_title")
        private UniversalDetailConDef goodsSubTitle;
        @SerializedName("hd_thumb_url")
        private String hdThumbUrl;
        @SerializedName("max_price")
        private long maxPrice;
        @SerializedName("min_price")
        private long minPrice;
        @SerializedName("oc_trace_mark")
        private String ocTraceMark;
        @SerializedName("oc_trace_mark_extra")
        private String ocTraceMarkExtra;
        @Expose
        private int position;
        @SerializedName("price_style")
        private int priceStyle;
        private transient m priceTextSizeEntity;
        @SerializedName("price_tip")
        private String priceTip;
        @SerializedName("sales_tip")
        private String salesTip;
        @SerializedName("share_review")
        private ShareReView shareReView;
        @SerializedName("show_follow_buy_red")
        private boolean showFollowBuyRed;
        @SerializedName("slide_picture_list")
        private List<String> slidePictureList;
        @SerializedName("sold_quantity")
        private long soldQuantity;
        private IconTag tag;
        @SerializedName("tag_list")
        private List<IconTag> tagList;
        @SerializedName("timeline_tags")
        private TagFactory tags;

        public List<TextTag> getAppendTags() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13753);
            if (c.f1422a) {
                return (List) c.b;
            }
            if (this.appendTags == null) {
                this.appendTags = new ArrayList(0);
            }
            return this.appendTags;
        }

        public List<String> getGalleryList() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13751);
            if (c.f1422a) {
                return (List) c.b;
            }
            if (this.galleryList == null) {
                this.galleryList = new ArrayList(0);
            }
            return this.galleryList;
        }

        public String getMostHdThumbUrl() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13738);
            if (c.f1422a) {
                return (String) c.b;
            }
            if (!ci.aZ()) {
                return getHdThumbUrl();
            }
            List<String> slidePictureList = getSlidePictureList();
            if (!slidePictureList.isEmpty() && !TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(slidePictureList, 0))) {
                return (String) com.xunmeng.pinduoduo.aop_defensor.l.y(slidePictureList, 0);
            }
            return getHdThumbUrl();
        }

        public List<String> getSlidePictureList() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13743);
            if (c.f1422a) {
                return (List) c.b;
            }
            if (this.slidePictureList == null) {
                this.slidePictureList = new ArrayList();
            }
            return this.slidePictureList;
        }

        public TagFactory getTags() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13755);
            if (c.f1422a) {
                return (TagFactory) c.b;
            }
            if (this.tags == null) {
                this.tags = new TagFactory();
            }
            return this.tags;
        }

        public boolean isSoldOut() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13745);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            if (bi.a()) {
                int i = this.goodsStatus;
                return i == 2 || i == 3 || i == 4;
            }
            return false;
        }

        public String toString() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13748);
            if (c.f1422a) {
                return (String) c.b;
            }
            return "Goods{goods_id='" + this.goodsId + "', goods_name='" + this.goodsName + "', min_price=" + this.minPrice + ", max_price=" + this.maxPrice + ", hd_thumb_url='" + this.hdThumbUrl + "', sold_quantity=" + this.soldQuantity + ", slide_picture_list=" + this.slidePictureList + ", goods_status=" + this.goodsStatus + ", sales_tip='" + this.salesTip + "', price_style=" + this.priceStyle + ", tag=" + this.tag + '}';
        }

        public String getGoodsId() {
            String str = this.goodsId;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public String getGoodsLinkUrl() {
            String str = this.goodsLinkUrl;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public String getGoodsName() {
            String str = this.goodsName;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public String getHdThumbUrl() {
            String str = this.hdThumbUrl;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public void setAppendTags(List<TextTag> list) {
            this.appendTags = list;
        }

        public void setAvatarGoods(AvatarFooter avatarFooter) {
            this.avatarGoods = avatarFooter;
        }

        public void setCacheGoodsPriceSpan(CharSequence charSequence) {
            this.cacheGoodsPriceSpan = charSequence;
        }

        public void setCouponPromoPrice(Long l) {
            this.couponPromoPrice = l;
        }

        public void setDiscountAmount(Long l) {
            this.discountAmount = l;
        }

        public void setGalleryList(List<String> list) {
            this.galleryList = list;
        }

        public void setGoodsId(String str) {
            this.goodsId = str;
        }

        public void setGoodsLinkUrl(String str) {
            this.goodsLinkUrl = str;
        }

        public void setGoodsName(String str) {
            this.goodsName = str;
        }

        public void setGoodsReservation(String str) {
            this.goodsReservation = str;
        }

        public void setGoodsSoldOutPageLinkUrl(String str) {
            this.goodsSoldOutPageLinkUrl = str;
        }

        public void setGoodsStatus(int i) {
            this.goodsStatus = i;
        }

        public void setGoodsSubTitle(UniversalDetailConDef universalDetailConDef) {
            this.goodsSubTitle = universalDetailConDef;
        }

        public void setHdThumbUrl(String str) {
            this.hdThumbUrl = str;
        }

        public void setMaxPrice(long j) {
            this.maxPrice = j;
        }

        public void setMinPrice(long j) {
            this.minPrice = j;
        }

        public void setOcTraceMark(String str) {
            this.ocTraceMark = str;
        }

        public void setOcTraceMarkExtra(String str) {
            this.ocTraceMarkExtra = str;
        }

        public void setPosition(int i) {
            this.position = i;
        }

        public void setPriceStyle(int i) {
            this.priceStyle = i;
        }

        public void setPriceTextSizeEntity(m mVar) {
            this.priceTextSizeEntity = mVar;
        }

        public void setPriceTip(String str) {
            this.priceTip = str;
        }

        public void setSalesTip(String str) {
            this.salesTip = str;
        }

        public void setShareReView(ShareReView shareReView) {
            this.shareReView = shareReView;
        }

        public void setShowFollowBuyRed(boolean z) {
            this.showFollowBuyRed = z;
        }

        public void setSlidePictureList(List<String> list) {
            this.slidePictureList = list;
        }

        public void setSoldQuantity(long j) {
            this.soldQuantity = j;
        }

        public void setTag(IconTag iconTag) {
            this.tag = iconTag;
        }

        public void setTagList(List<IconTag> list) {
            this.tagList = list;
        }

        public void setTags(TagFactory tagFactory) {
            this.tags = tagFactory;
        }

        public AvatarFooter getAvatarGoods() {
            return this.avatarGoods;
        }

        public CharSequence getCacheGoodsPriceSpan() {
            return this.cacheGoodsPriceSpan;
        }

        public Long getCouponPromoPrice() {
            return this.couponPromoPrice;
        }

        public Long getDiscountAmount() {
            return this.discountAmount;
        }

        public String getGoodsReservation() {
            return this.goodsReservation;
        }

        public String getGoodsSoldOutPageLinkUrl() {
            return this.goodsSoldOutPageLinkUrl;
        }

        public int getGoodsStatus() {
            return this.goodsStatus;
        }

        public UniversalDetailConDef getGoodsSubTitle() {
            return this.goodsSubTitle;
        }

        public long getMaxPrice() {
            return this.maxPrice;
        }

        public long getMinPrice() {
            return this.minPrice;
        }

        public String getOcTraceMark() {
            return this.ocTraceMark;
        }

        public String getOcTraceMarkExtra() {
            return this.ocTraceMarkExtra;
        }

        public int getPosition() {
            return this.position;
        }

        public int getPriceStyle() {
            return this.priceStyle;
        }

        public m getPriceTextSizeEntity() {
            return this.priceTextSizeEntity;
        }

        public String getPriceTip() {
            return this.priceTip;
        }

        public String getSalesTip() {
            return this.salesTip;
        }

        public ShareReView getShareReView() {
            return this.shareReView;
        }

        public long getSoldQuantity() {
            return this.soldQuantity;
        }

        public IconTag getTag() {
            return this.tag;
        }

        public List<IconTag> getTagList() {
            return this.tagList;
        }

        public boolean isShowFollowBuyRed() {
            return this.showFollowBuyRed;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class Mall {
        public static com.android.efix.a efixTag;
        @SerializedName("authorize_tag")
        private IconTag authorizeTag;
        @SerializedName("brand_tag")
        private IconTag brandTag;
        @SerializedName("is_brand")
        private boolean isBrand;
        @SerializedName("is_open")
        private boolean isOpen;
        @SerializedName("live_tag")
        private IconTag liveTag;
        @SerializedName("mall_fav_info")
        private String mallFavInfo;
        @SerializedName("mall_id")
        private String mallId;
        @SerializedName("mall_logo")
        private String mallLogo;
        @SerializedName("mall_name")
        private String mallName;
        @SerializedName("mall_sales")
        private String mallSales;
        @SerializedName("route_url")
        private String routeUrl;
        @SerializedName("tag_map")
        private TagFactory tagFactory;

        public boolean equals(Object obj) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{obj}, this, efixTag, false, 13729);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            String str = this.mallId;
            String str2 = ((Mall) obj).mallId;
            if (str != null) {
                return com.xunmeng.pinduoduo.aop_defensor.l.R(str, str2);
            }
            return str2 == null;
        }

        public TagFactory getTagFactory() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13740);
            if (c.f1422a) {
                return (TagFactory) c.b;
            }
            if (this.tagFactory == null) {
                this.tagFactory = new TagFactory();
            }
            return this.tagFactory;
        }

        public int hashCode() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13734);
            if (c.f1422a) {
                return ((Integer) c.b).intValue();
            }
            String str = this.mallId;
            if (str != null) {
                return com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            }
            return 0;
        }

        public String toString() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13737);
            if (c.f1422a) {
                return (String) c.b;
            }
            return "Mall{mallId='" + this.mallId + "', mallName='" + this.mallName + "', mallLogo='" + this.mallLogo + "', brandTag=" + this.brandTag + ", authorizeTag=" + this.authorizeTag + ", isOpen=" + this.isOpen + ", mallSales='" + this.mallSales + "', mallFavInfo='" + this.mallFavInfo + "'}";
        }

        public String getMallName() {
            String str = this.mallName;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public String getRouteUrl() {
            String str = this.routeUrl;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public void setAuthorizeTag(IconTag iconTag) {
            this.authorizeTag = iconTag;
        }

        public void setBrand(boolean z) {
            this.isBrand = z;
        }

        public void setBrandTag(IconTag iconTag) {
            this.brandTag = iconTag;
        }

        public void setLiveTag(IconTag iconTag) {
            this.liveTag = iconTag;
        }

        public void setMallId(String str) {
            this.mallId = str;
        }

        public void setMallLogo(String str) {
            this.mallLogo = str;
        }

        public void setMallName(String str) {
            this.mallName = str;
        }

        public void setOpen(boolean z) {
            this.isOpen = z;
        }

        public void setRouteUrl(String str) {
            this.routeUrl = str;
        }

        public void setTagFactory(TagFactory tagFactory) {
            this.tagFactory = tagFactory;
        }

        public IconTag getAuthorizeTag() {
            return this.authorizeTag;
        }

        public IconTag getBrandTag() {
            return this.brandTag;
        }

        public IconTag getLiveTag() {
            return this.liveTag;
        }

        public String getMallFavInfo() {
            return this.mallFavInfo;
        }

        public String getMallId() {
            return this.mallId;
        }

        public String getMallLogo() {
            return this.mallLogo;
        }

        public String getMallSales() {
            return this.mallSales;
        }

        public boolean isBrand() {
            return this.isBrand;
        }

        public boolean isOpen() {
            return this.isOpen;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class Order {
        public static com.android.efix.a efixTag;
        private User captain;
        private int customer_num;
        private long expire_time;
        @SerializedName("group_page_url")
        private String groupPageUrl;
        private String group_order_id;
        private int missing_num;
        private long pay_time;
        private int status = -1;

        public boolean equals(Object obj) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{obj}, this, efixTag, false, 13736);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            String str = this.group_order_id;
            String str2 = ((Order) obj).group_order_id;
            if (str != null) {
                return com.xunmeng.pinduoduo.aop_defensor.l.R(str, str2);
            }
            return str2 == null;
        }

        public int hashCode() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13739);
            if (c.f1422a) {
                return ((Integer) c.b).intValue();
            }
            String str = this.group_order_id;
            if (str != null) {
                return com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            }
            return 0;
        }

        public String toString() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13733);
            if (c.f1422a) {
                return (String) c.b;
            }
            return "Order{group_order_id='" + this.group_order_id + "', status=" + this.status + ", customer_num=" + this.customer_num + ", missing_num=" + this.missing_num + ", pay_time=" + this.pay_time + ", expire_time=" + this.expire_time + ", captain=" + this.captain + '}';
        }

        public String getGroupPageUrl() {
            String str = this.groupPageUrl;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public void setCaptain(User user) {
            this.captain = user;
        }

        public void setCustomer_num(int i) {
            this.customer_num = i;
        }

        public void setExpire_time(long j) {
            this.expire_time = j;
        }

        public void setGroupPageUrl(String str) {
            this.groupPageUrl = str;
        }

        public void setGroup_order_id(String str) {
            this.group_order_id = str;
        }

        public void setMissing_num(int i) {
            this.missing_num = i;
        }

        public void setPay_time(long j) {
            this.pay_time = j;
        }

        public void setStatus(int i) {
            this.status = i;
        }

        public User getCaptain() {
            return this.captain;
        }

        public int getCustomer_num() {
            return this.customer_num;
        }

        public long getExpire_time() {
            return this.expire_time;
        }

        public String getGroup_order_id() {
            return this.group_order_id;
        }

        public int getMissing_num() {
            return this.missing_num;
        }

        public long getPay_time() {
            return this.pay_time;
        }

        public int getStatus() {
            return this.status;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class Recommend {
        public static com.android.efix.a efixTag;
        private int audio_duration;
        private String audio_path;
        private String audio_url;
        private boolean isPlaying;
        private int offline_state;
        private String word;

        public String toString() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13723);
            if (c.f1422a) {
                return (String) c.b;
            }
            return "Recommend{audio_url='" + this.audio_url + "', audio_duration=" + this.audio_duration + ", isPlaying=" + this.isPlaying + ", offline_state=" + this.offline_state + ", audio_path='" + this.audio_path + "', word='" + this.word + "'}";
        }

        public String getAudio_url() {
            String str = this.audio_url;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public void setAudio_duration(int i) {
            this.audio_duration = i;
        }

        public void setAudio_path(String str) {
            this.audio_path = str;
        }

        public void setAudio_url(String str) {
            this.audio_url = str;
        }

        public void setOffline_state(int i) {
            this.offline_state = i;
        }

        public void setPlaying(boolean z) {
            this.isPlaying = z;
        }

        public void setWord(String str) {
            this.word = str;
        }

        public int getAudio_duration() {
            return this.audio_duration;
        }

        public String getAudio_path() {
            return this.audio_path;
        }

        public int getOffline_state() {
            return this.offline_state;
        }

        public String getWord() {
            return this.word;
        }

        public boolean isPlaying() {
            return this.isPlaying;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class RedEnvelopeInfo {
        public static final int STATUS_NEVER_START = 0;
        public static com.android.efix.a efixTag;
        private int animation;
        @SerializedName("bg_color")
        private String bgColor;
        private String desc;
        @SerializedName("inactive_bg_color")
        private String inactiveBgColor;
        @SerializedName("inactive_desc")
        private String inactiveDesc;
        @SerializedName("inactive_pic_url")
        private String inactivePicUrl;
        @SerializedName("out_red_envelope_type")
        private int outRedEnvelopeType;
        @SerializedName("pic_url")
        private String picUrl;
        @SerializedName("red_envelope_id")
        private String redEnvelopeId;
        @SerializedName("red_envelope_type")
        private int redEnvelopeType;
        private int status;
        @SerializedName("tag_template")
        private TagTemplate tagTemplate;
        @SerializedName("transfer_data")
        private JsonElement transferData;
        @SerializedName("use_pdd_wallet_text")
        private Boolean useWalletText;

        public String getInactivePicUrl() {
            String str = this.inactivePicUrl;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public String getPicUrl() {
            String str = this.picUrl;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        /* compiled from: Pdd */
        /* loaded from: classes5.dex */
        public static class TagTemplate {
            public static com.android.efix.a efixTag;
            @SerializedName("inactive_tag_bg_color")
            private String inactiveTagBgColor;
            @SerializedName("tag_bg_color")
            private String tagBgColor;
            @SerializedName("tag_color")
            private String tagColor;
            @SerializedName("tag_font_size")
            private int tagFontSize;
            @SerializedName("tag_text")
            private String tagText;

            public void setInactiveTagBgColor(String str) {
                this.inactiveTagBgColor = str;
            }

            public void setTagBgColor(String str) {
                this.tagBgColor = str;
            }

            public void setTagColor(String str) {
                this.tagColor = str;
            }

            public void setTagFontSize(int i) {
                this.tagFontSize = i;
            }

            public void setTagText(String str) {
                this.tagText = str;
            }

            public String getInactiveTagBgColor() {
                return this.inactiveTagBgColor;
            }

            public String getTagBgColor() {
                return this.tagBgColor;
            }

            public String getTagColor() {
                return this.tagColor;
            }

            public int getTagFontSize() {
                return this.tagFontSize;
            }

            public String getTagText() {
                return this.tagText;
            }
        }

        public void setAnimation(int i) {
            this.animation = i;
        }

        public void setBgColor(String str) {
            this.bgColor = str;
        }

        public void setDesc(String str) {
            this.desc = str;
        }

        public void setInactiveBgColor(String str) {
            this.inactiveBgColor = str;
        }

        public void setInactiveDesc(String str) {
            this.inactiveDesc = str;
        }

        public void setInactivePicUrl(String str) {
            this.inactivePicUrl = str;
        }

        public void setOutRedEnvelopeType(int i) {
            this.outRedEnvelopeType = i;
        }

        public void setPicUrl(String str) {
            this.picUrl = str;
        }

        public void setRedEnvelopeId(String str) {
            this.redEnvelopeId = str;
        }

        public void setRedEnvelopeType(int i) {
            this.redEnvelopeType = i;
        }

        public void setStatus(int i) {
            this.status = i;
        }

        public void setTagTemplate(TagTemplate tagTemplate) {
            this.tagTemplate = tagTemplate;
        }

        public void setTransferData(JsonElement jsonElement) {
            this.transferData = jsonElement;
        }

        public void setUseWalletText(Boolean bool) {
            this.useWalletText = bool;
        }

        public int getAnimation() {
            return this.animation;
        }

        public String getBgColor() {
            return this.bgColor;
        }

        public String getDesc() {
            return this.desc;
        }

        public String getInactiveBgColor() {
            return this.inactiveBgColor;
        }

        public String getInactiveDesc() {
            return this.inactiveDesc;
        }

        public int getOutRedEnvelopeType() {
            return this.outRedEnvelopeType;
        }

        public String getRedEnvelopeId() {
            return this.redEnvelopeId;
        }

        public int getRedEnvelopeType() {
            return this.redEnvelopeType;
        }

        public int getStatus() {
            return this.status;
        }

        public TagTemplate getTagTemplate() {
            return this.tagTemplate;
        }

        public JsonElement getTransferData() {
            return this.transferData;
        }

        public Boolean isUseWalletText() {
            return this.useWalletText;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class TemplateShare {
        public static com.android.efix.a efixTag;
        @SerializedName("link_url")
        private String linkUrl;
        @SerializedName("sub_title")
        TextStyle subTitle;
        @SerializedName("thumb_url")
        private String thumbUrl;
        @SerializedName("timeline_name")
        private String timelineName;
        TextStyle title;

        public String getLinkUrl() {
            String str = this.linkUrl;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public String getThumbUrl() {
            String str = this.thumbUrl;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public void setLinkUrl(String str) {
            this.linkUrl = str;
        }

        public void setSubTitle(TextStyle textStyle) {
            this.subTitle = textStyle;
        }

        public void setThumbUrl(String str) {
            this.thumbUrl = str;
        }

        public void setTimelineName(String str) {
            this.timelineName = str;
        }

        public void setTitle(TextStyle textStyle) {
            this.title = textStyle;
        }

        public TextStyle getSubTitle() {
            return this.subTitle;
        }

        public String getTimelineName() {
            return this.timelineName;
        }

        public TextStyle getTitle() {
            return this.title;
        }
    }

    public boolean equals(Object obj) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{obj}, this, efixTag, false, 13775);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return q.a(this.broadcastSn, ((Moment) obj).broadcastSn);
    }

    public List<Comment> getComments() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13778);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.comments == null) {
            this.comments = new ArrayList(0);
        }
        return this.comments;
    }

    public List<User> getFollowBuyFriend() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13780);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.followBuyFriend == null) {
            this.followBuyFriend = new ArrayList(0);
        }
        return this.followBuyFriend;
    }

    public List<User> getFollowBuyList() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13787);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.followBuyList == null) {
            this.followBuyList = new ArrayList(0);
        }
        return this.followBuyList;
    }

    public List<Goods> getGoodsList() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13789);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.goodsList == null) {
            this.goodsList = new ArrayList(0);
        }
        return this.goodsList;
    }

    public String getMomentGoodsId() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13771);
        if (c.f1422a) {
            return (String) c.b;
        }
        Goods goods = this.goods;
        if (goods != null) {
            return goods.getGoodsId();
        }
        return com.pushsdk.a.d;
    }

    public String getMomentScid() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13768);
        if (c.f1422a) {
            return (String) c.b;
        }
        User user = this.user;
        if (user != null) {
            return user.getScid();
        }
        return com.pushsdk.a.d;
    }

    public List<User> getQuoters() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13773);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.quoters == null) {
            this.quoters = new ArrayList();
        }
        return this.quoters;
    }

    public List<User> getRemindList() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13785);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.remindList == null) {
            this.remindList = new ArrayList();
        }
        return this.remindList;
    }

    public List<ShareOrder> getShareOrderList() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13792);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.shareOrderList == null) {
            this.shareOrderList = new ArrayList(0);
        }
        return this.shareOrderList;
    }

    public TagFactory getTags() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13782);
        if (c.f1422a) {
            return (TagFactory) c.b;
        }
        if (this.tags == null) {
            this.tags = new TagFactory();
        }
        return this.tags;
    }

    public List<UniversalDetailConDef> getTemplateDetail() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13783);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.templateDetail == null) {
            this.templateDetail = new ArrayList(0);
        }
        return this.templateDetail;
    }

    public int hashCode() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13776);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        long j = this.timestamp;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        User user = this.user;
        return i + (user != null ? user.hashCode() : 0);
    }

    public String toString() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13794);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "Moment{type=" + this.type + ", timestamp=" + this.timestamp + ", broadcast_sn=" + this.broadcastSn + ", user=" + this.user + ", goods=" + this.goods + ", order=" + this.order + ", review=" + this.review + ", recommend=" + this.recommend + ", comments=" + this.comments + ", tags=" + this.tags + ", event=" + this.event + ", quoted=" + this.quoted + ", quoters=" + this.quoters + ", mall=" + this.mall + ", followBuyFriend=" + this.followBuyFriend + ", groupRole=" + this.groupRole + ", timelineName='" + this.timelineName + "', brand=" + this.brand + ", shareInfo=" + this.shareInfo + ", templateShare=" + this.templateShare + ", is_comment_load=" + this.is_comment_load + ", showQuoter=" + this.showQuoter + ", quoter_status=" + this.quoter_status + ", idx=" + this.idx + '}';
    }

    public String getBroadcastSn() {
        String str = this.broadcastSn;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String getRouteUrl() {
        String str = this.routeUrl;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class LiveOrder {
        public static com.android.efix.a efixTag;
        private String avatar;
        @SerializedName("click_cover_link_url")
        private String clickCoverLinkUrl;
        @SerializedName("click_goods_link_url")
        private String clickGoodsLinkUrl;
        @SerializedName("cover_image_url")
        private String coverImageUrl;
        @SerializedName("link_url")
        private String linkUrl;
        @SerializedName("live_status")
        private int liveStatus;
        @SerializedName("live_tag")
        private LiveTag liveTag;
        private String name;
        @SerializedName("room_id")
        private String roomId;
        @SerializedName("room_reward_type")
        int roomRewardType;
        private int style;
        private String tips;

        /* compiled from: Pdd */
        /* loaded from: classes5.dex */
        public static class LiveTag {
            public static com.android.efix.a efixTag;
            private int height;
            private String url;
            private int width;

            public void setHeight(int i) {
                this.height = i;
            }

            public void setUrl(String str) {
                this.url = str;
            }

            public void setWidth(int i) {
                this.width = i;
            }

            public int getHeight() {
                return this.height;
            }

            public String getUrl() {
                return this.url;
            }

            public int getWidth() {
                return this.width;
            }
        }

        public void setAvatar(String str) {
            this.avatar = str;
        }

        public void setClickCoverLinkUrl(String str) {
            this.clickCoverLinkUrl = str;
        }

        public void setClickGoodsLinkUrl(String str) {
            this.clickGoodsLinkUrl = str;
        }

        public void setCoverImageUrl(String str) {
            this.coverImageUrl = str;
        }

        public void setLinkUrl(String str) {
            this.linkUrl = str;
        }

        public void setLiveStatus(int i) {
            this.liveStatus = i;
        }

        public void setLiveTag(LiveTag liveTag) {
            this.liveTag = liveTag;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setRoomId(String str) {
            this.roomId = str;
        }

        public void setRoomRewardType(int i) {
            this.roomRewardType = i;
        }

        public void setStyle(int i) {
            this.style = i;
        }

        public void setTips(String str) {
            this.tips = str;
        }

        public String getAvatar() {
            return this.avatar;
        }

        public String getClickCoverLinkUrl() {
            return this.clickCoverLinkUrl;
        }

        public String getClickGoodsLinkUrl() {
            return this.clickGoodsLinkUrl;
        }

        public String getCoverImageUrl() {
            return this.coverImageUrl;
        }

        public String getLinkUrl() {
            return this.linkUrl;
        }

        public int getLiveStatus() {
            return this.liveStatus;
        }

        public LiveTag getLiveTag() {
            return this.liveTag;
        }

        public String getName() {
            return this.name;
        }

        public String getRoomId() {
            return this.roomId;
        }

        public int getRoomRewardType() {
            return this.roomRewardType;
        }

        public int getStyle() {
            return this.style;
        }

        public String getTips() {
            return this.tips;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class AtGuide {
        public static com.android.efix.a efixTag;
        @SerializedName("guide_text")
        private String guideText;
        @SerializedName("invite_footer")
        private UniversalDetailConDef inviteFooter;
        @SerializedName("can_get_red_envelope")
        private boolean inviteFriendsCanGetRedEnvelope;
        @SerializedName("invite_friend_title")
        private String inviteFriendsTitle;
        @SerializedName("invited_friends")
        private List<String> invitedFriends;

        public List<String> getInvitedFriends() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13711);
            if (c.f1422a) {
                return (List) c.b;
            }
            if (this.invitedFriends == null) {
                this.invitedFriends = new ArrayList();
            }
            return this.invitedFriends;
        }

        public String toString() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13715);
            if (c.f1422a) {
                return (String) c.b;
            }
            return "AtGuide{guideText='" + this.guideText + "', invitedFriends=" + this.invitedFriends + '}';
        }

        public void setGuideText(String str) {
            this.guideText = str;
        }

        public void setInviteFooter(UniversalDetailConDef universalDetailConDef) {
            this.inviteFooter = universalDetailConDef;
        }

        public void setInviteFriendsCanGetRedEnvelope(boolean z) {
            this.inviteFriendsCanGetRedEnvelope = z;
        }

        public void setInviteFriendsTitle(String str) {
            this.inviteFriendsTitle = str;
        }

        public void setInvitedFriends(List<String> list) {
            this.invitedFriends = list;
        }

        public String getGuideText() {
            return this.guideText;
        }

        public UniversalDetailConDef getInviteFooter() {
            return this.inviteFooter;
        }

        public String getInviteFriendsTitle() {
            return this.inviteFriendsTitle;
        }

        public boolean isInviteFriendsCanGetRedEnvelope() {
            return this.inviteFriendsCanGetRedEnvelope;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class AtInfo {
        public static com.android.efix.a efixTag;
        @SerializedName("at_guide")
        private AtGuide atGuide;
        @SerializedName("at_text")
        private UniversalDetailConDef atText;
        @SerializedName("guide_at_friend_info")
        private GuideAtFriendsInfo guideAtFriendsInfo;

        public String toString() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13713);
            if (c.f1422a) {
                return (String) c.b;
            }
            return "AtInfo{atText=" + this.atText + ", atGuide=" + this.atGuide + ", guideAtFriendsInfo=" + this.guideAtFriendsInfo + '}';
        }

        public void setAtGuide(AtGuide atGuide) {
            this.atGuide = atGuide;
        }

        public void setAtText(UniversalDetailConDef universalDetailConDef) {
            this.atText = universalDetailConDef;
        }

        public void setGuideAtFriendsInfo(GuideAtFriendsInfo guideAtFriendsInfo) {
            this.guideAtFriendsInfo = guideAtFriendsInfo;
        }

        public AtGuide getAtGuide() {
            return this.atGuide;
        }

        public UniversalDetailConDef getAtText() {
            return this.atText;
        }

        public GuideAtFriendsInfo getGuideAtFriendsInfo() {
            return this.guideAtFriendsInfo;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class DeleteConfirmWindow {
        public static com.android.efix.a efixTag;
        @SerializedName("associated_delete_post_sn")
        private String associatedDeletePostSn;
        @SerializedName("delete_sub_hint")
        private String deleteSubHint;

        public void setAssociatedDeletePostSn(String str) {
            this.associatedDeletePostSn = str;
        }

        public void setDeleteSubHint(String str) {
            this.deleteSubHint = str;
        }

        public String getAssociatedDeletePostSn() {
            return this.associatedDeletePostSn;
        }

        public String getDeleteSubHint() {
            return this.deleteSubHint;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class ExtraInfo {
        public static com.android.efix.a efixTag;
        @SerializedName("module_type")
        private int moduleType;
        @SerializedName("number_follow_buy")
        private int numberFollowBuy;
        @SerializedName("number_friend_comment")
        private int numberFriendComment;
        @SerializedName("number_friend_ever_buy")
        private int numberFriendEverBuy;

        public void setModuleType(int i) {
            this.moduleType = i;
        }

        public void setNumberFollowBuy(int i) {
            this.numberFollowBuy = i;
        }

        public void setNumberFriendComment(int i) {
            this.numberFriendComment = i;
        }

        public void setNumberFriendEverBuy(int i) {
            this.numberFriendEverBuy = i;
        }

        public int getModuleType() {
            return this.moduleType;
        }

        public int getNumberFollowBuy() {
            return this.numberFollowBuy;
        }

        public int getNumberFriendComment() {
            return this.numberFriendComment;
        }

        public int getNumberFriendEverBuy() {
            return this.numberFriendEverBuy;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class ShareInfo {
        public static com.android.efix.a efixTag;
        @SerializedName("remind_list")
        private List<User> remindList;
        @SerializedName("remind_text")
        private String remindText;
        @SerializedName("share_word")
        private String shareWord;

        public List<User> getRemindList() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13727);
            if (c.f1422a) {
                return (List) c.b;
            }
            if (this.remindList == null) {
                this.remindList = new ArrayList(0);
            }
            return this.remindList;
        }

        public void setRemindList(List<User> list) {
            this.remindList = list;
        }

        public void setRemindText(String str) {
            this.remindText = str;
        }

        public void setShareWord(String str) {
            this.shareWord = str;
        }

        public String getRemindText() {
            return this.remindText;
        }

        public String getShareWord() {
            return this.shareWord;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class ShareReView {
        public static com.android.efix.a efixTag;
        @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)
        private String content;

        public void setContent(String str) {
            this.content = str;
        }

        public String getContent() {
            return this.content;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class TagFactory {
        public static com.android.efix.a efixTag;
        private List<IconTag> left;
        private List<IconTag> right;

        public List<IconTag> getLeft() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13732);
            if (c.f1422a) {
                return (List) c.b;
            }
            if (this.left == null) {
                this.left = new ArrayList(0);
            }
            return this.left;
        }

        public List<IconTag> getRight() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13735);
            if (c.f1422a) {
                return (List) c.b;
            }
            if (this.right == null) {
                this.right = new ArrayList(0);
            }
            return this.right;
        }

        public void setLeft(List<IconTag> list) {
            this.left = list;
        }

        public void setRight(List<IconTag> list) {
            this.right = list;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class TextStyle {
        public static com.android.efix.a efixTag;
        private String color;
        @SerializedName("font_size")
        private int fontSize;
        private String text;

        public void setColor(String str) {
            this.color = str;
        }

        public void setFontSize(int i) {
            this.fontSize = i;
        }

        public void setText(String str) {
            this.text = str;
        }

        public String getColor() {
            return this.color;
        }

        public int getFontSize() {
            return this.fontSize;
        }

        public String getText() {
            return this.text;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class VideoOrder {
        public static com.android.efix.a efixTag;
        @SerializedName("blur_cover_image_url")
        private String blurCoverImageUrl;
        @SerializedName("click_cover_link_url")
        private String clickCoverLinkUrl;
        @SerializedName("click_goods_link_url")
        private String clickGoodsLinkUrl;
        @SerializedName("cover_image_url")
        private String coverImageUrl;
        @SerializedName("height")
        private int height;
        @SerializedName("native_auto_play_url")
        private String nativeAutoPlayUrl;
        @SerializedName("width")
        private int width;

        public boolean equals(Object obj) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{obj}, this, efixTag, false, 13742);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return TextUtils.equals(this.nativeAutoPlayUrl, ((VideoOrder) obj).nativeAutoPlayUrl);
        }

        public int hashCode() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 13746);
            if (c.f1422a) {
                return ((Integer) c.b).intValue();
            }
            String str = this.nativeAutoPlayUrl;
            if (str != null) {
                return com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            }
            return 0;
        }

        public void setBlurCoverImageUrl(String str) {
            this.blurCoverImageUrl = str;
        }

        public void setClickCoverLinkUrl(String str) {
            this.clickCoverLinkUrl = str;
        }

        public void setClickGoodsLinkUrl(String str) {
            this.clickGoodsLinkUrl = str;
        }

        public void setCoverImageUrl(String str) {
            this.coverImageUrl = str;
        }

        public void setHeight(int i) {
            this.height = i;
        }

        public void setNativeAutoPlayUrl(String str) {
            this.nativeAutoPlayUrl = str;
        }

        public void setWidth(int i) {
            this.width = i;
        }

        public String getBlurCoverImageUrl() {
            return this.blurCoverImageUrl;
        }

        public String getClickCoverLinkUrl() {
            return this.clickCoverLinkUrl;
        }

        public String getClickGoodsLinkUrl() {
            return this.clickGoodsLinkUrl;
        }

        public String getCoverImageUrl() {
            return this.coverImageUrl;
        }

        public int getHeight() {
            return this.height;
        }

        public String getNativeAutoPlayUrl() {
            return this.nativeAutoPlayUrl;
        }

        public int getWidth() {
            return this.width;
        }
    }

    public void setAddRecUserFriends(AddRecUserFriends addRecUserFriends) {
        this.addRecUserFriends = addRecUserFriends;
    }

    public void setAdsConfig(AdsConfig adsConfig) {
        this.adsConfig = adsConfig;
    }

    public void setAtInfo(AtInfo atInfo) {
        this.atInfo = atInfo;
    }

    public void setAvatarGoods(AvatarFooter avatarFooter) {
        this.avatarGoods = avatarFooter;
    }

    public void setBirthInfo(BirthInfo birthInfo) {
        this.birthInfo = birthInfo;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }

    public void setBroadcastDescription(UniversalDetailConDef universalDetailConDef) {
        this.broadcastDescription = universalDetailConDef;
    }

    public void setBroadcastSn(String str) {
        this.broadcastSn = str;
    }

    public void setCommentCursor(String str) {
        this.commentCursor = str;
    }

    public void setComments(List<Comment> list) {
        this.comments = list;
    }

    public void setDeleteConfirmWindow(DeleteConfirmWindow deleteConfirmWindow) {
        this.deleteConfirmWindow = deleteConfirmWindow;
    }

    public void setDescriptionAdapted(boolean z) {
        this.descriptionAdapted = z;
    }

    public void setDynamicLinkText(UniversalDetailConDef universalDetailConDef) {
        this.dynamicLinkText = universalDetailConDef;
    }

    public void setEvent(Event event) {
        this.event = event;
    }

    public void setExtraInfo(ExtraInfo extraInfo) {
        this.extraInfo = extraInfo;
    }

    public void setFoldLimitCount(int i) {
        this.foldLimitCount = i;
    }

    public void setFollowBuyFriend(List<User> list) {
        this.followBuyFriend = list;
    }

    public void setFollowBuyGoods(Goods goods) {
        this.followBuyGoods = goods;
    }

    public void setFollowBuyList(List<User> list) {
        this.followBuyList = list;
    }

    public void setFriendAssistInfo(FriendAssistInfo friendAssistInfo) {
        this.friendAssistInfo = friendAssistInfo;
    }

    public void setGoods(Goods goods) {
        this.goods = goods;
    }

    public void setGoodsList(List<Goods> list) {
        this.goodsList = list;
    }

    public void setGroupRole(int i) {
        this.groupRole = i;
    }

    public void setHasListDataMore(boolean z) {
        this.hasListDataMore = z;
    }

    public void setHideGap(boolean z) {
        this.hideGap = z;
    }

    public void setIRec(String str) {
        this.iRec = str;
    }

    public void setIdx(int i) {
        this.idx = i;
    }

    public void setIndex(int i) {
        this.index = i;
    }

    public void setIs_comment_load(boolean z) {
        this.is_comment_load = z;
    }

    public void setLiveOrder(LiveOrder liveOrder) {
        this.liveOrder = liveOrder;
    }

    public void setMall(Mall mall) {
        this.mall = mall;
    }

    public void setMallFeedVideo(MallFeedVideo mallFeedVideo) {
        this.mallFeedVideo = mallFeedVideo;
    }

    public void setMallForwardReview(MallForwardReview mallForwardReview) {
        this.mallForwardReview = mallForwardReview;
    }

    public void setMallLiveInfo(MallLiveInfo mallLiveInfo) {
        this.mallLiveInfo = mallLiveInfo;
    }

    public void setMallLotteryInfo(MallLotteryInfo mallLotteryInfo) {
        this.mallLotteryInfo = mallLotteryInfo;
    }

    public void setMallUpdateInfo(MallUpdateInfo mallUpdateInfo) {
        this.mallUpdateInfo = mallUpdateInfo;
    }

    public void setMedal(Medal medal) {
        this.medal = medal;
    }

    public void setModuleType(int i) {
        this.moduleType = i;
    }

    public void setNeedLocateTop(boolean z) {
        this.needLocateTop = z;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public void setOrderStyle(int i) {
        this.orderStyle = i;
    }

    public void setQuickCommentConfig(QuickCommentConfig quickCommentConfig) {
        this.quickCommentConfig = quickCommentConfig;
    }

    public void setQuickReplyInfo(QuickReplyInfo quickReplyInfo) {
        this.quickReplyInfo = quickReplyInfo;
    }

    public void setQuoted(boolean z) {
        this.quoted = z;
    }

    public void setQuoter_status(int i) {
        this.quoter_status = i;
    }

    public void setQuoters(List<User> list) {
        this.quoters = list;
    }

    public void setRecHistoryType(int i) {
        this.recHistoryType = i;
    }

    public void setRecommend(Recommend recommend) {
        this.recommend = recommend;
    }

    public void setRedEnvelopeInfo(RedEnvelopeInfo redEnvelopeInfo) {
        this.redEnvelopeInfo = redEnvelopeInfo;
    }

    public void setReferFriends(UniversalDetailConDef universalDetailConDef) {
        this.referFriends = universalDetailConDef;
    }

    public void setRemindList(List<User> list) {
        this.remindList = list;
    }

    public void setRemindText(String str) {
        this.remindText = str;
    }

    public void setReview(Review review) {
        this.review = review;
    }

    public void setRouteType(int i) {
        this.routeType = i;
    }

    public void setRouteUrl(String str) {
        this.routeUrl = str;
    }

    public void setShareInfo(ShareInfo shareInfo) {
        this.shareInfo = shareInfo;
    }

    public void setShareOrderList(List<ShareOrder> list) {
        this.shareOrderList = list;
    }

    public void setShowFollowBuyRed(boolean z) {
        this.showFollowBuyRed = z;
    }

    public void setShowGuideAtFriendsTail(boolean z) {
        this.showGuideAtFriendsTail = z;
    }

    public void setShowHotTitle(boolean z) {
        this.isShowHotTitle = z;
    }

    public void setShowLimitCount(int i) {
        this.showLimitCount = i;
    }

    public void setShowModuleMomentRecentIcon(boolean z) {
        this.showModuleMomentRecentIcon = z;
    }

    public void setShowQuoter(boolean z) {
        this.showQuoter = z;
    }

    public void setShowStarFriendAddGuideTip(boolean z) {
        this.showStarFriendAddGuideTip = z;
    }

    public void setStorageType(int i) {
        this.storageType = i;
    }

    public void setSubscribeFriendInfo(SubscribeFriendInfo subscribeFriendInfo) {
        this.subscribeFriendInfo = subscribeFriendInfo;
    }

    public void setTags(TagFactory tagFactory) {
        this.tags = tagFactory;
    }

    public void setTemplateDetail(List<UniversalDetailConDef> list) {
        this.templateDetail = list;
    }

    public void setTemplateShare(TemplateShare templateShare) {
        this.templateShare = templateShare;
    }

    public void setTemplateSupportVersion(String str) {
        this.templateSupportVersion = str;
    }

    public void setTimelineName(String str) {
        this.timelineName = str;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public void setTipCode(int i) {
        this.tipCode = i;
    }

    public void setTipContent(String str) {
        this.tipContent = str;
    }

    public void setTipText(String str) {
        this.tipText = str;
    }

    public void setTipType(int i) {
        this.tipType = i;
    }

    public void setTitle(UniversalDetailConDef universalDetailConDef) {
        this.title = universalDetailConDef;
    }

    public void setTopText(UniversalDetailConDef universalDetailConDef) {
        this.topText = universalDetailConDef;
    }

    public void setTrendSourceType(int i) {
        this.trendSourceType = i;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setVideoOrder(VideoOrder videoOrder) {
        this.videoOrder = videoOrder;
    }

    public AddRecUserFriends getAddRecUserFriends() {
        return this.addRecUserFriends;
    }

    public AdsConfig getAdsConfig() {
        return this.adsConfig;
    }

    public AtInfo getAtInfo() {
        return this.atInfo;
    }

    public AvatarFooter getAvatarGoods() {
        return this.avatarGoods;
    }

    public BirthInfo getBirthInfo() {
        return this.birthInfo;
    }

    public Brand getBrand() {
        return this.brand;
    }

    public UniversalDetailConDef getBroadcastDescription() {
        return this.broadcastDescription;
    }

    public String getCommentCursor() {
        return this.commentCursor;
    }

    public String getDefaultReviewId() {
        return this.defaultReviewId;
    }

    public DeleteConfirmWindow getDeleteConfirmWindow() {
        return this.deleteConfirmWindow;
    }

    public UniversalDetailConDef getDynamicLinkText() {
        return this.dynamicLinkText;
    }

    public Event getEvent() {
        return this.event;
    }

    public ExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public int getFoldLimitCount() {
        return this.foldLimitCount;
    }

    public Goods getFollowBuyGoods() {
        return this.followBuyGoods;
    }

    public FriendAssistInfo getFriendAssistInfo() {
        return this.friendAssistInfo;
    }

    public Goods getGoods() {
        return this.goods;
    }

    public int getGroupRole() {
        return this.groupRole;
    }

    public String getIRec() {
        return this.iRec;
    }

    public int getIdx() {
        return this.idx;
    }

    public int getIndex() {
        return this.index;
    }

    public LiveOrder getLiveOrder() {
        return this.liveOrder;
    }

    public Mall getMall() {
        return this.mall;
    }

    public MallFeedVideo getMallFeedVideo() {
        return this.mallFeedVideo;
    }

    public MallForwardReview getMallForwardReview() {
        return this.mallForwardReview;
    }

    public MallLiveInfo getMallLiveInfo() {
        return this.mallLiveInfo;
    }

    public MallLotteryInfo getMallLotteryInfo() {
        return this.mallLotteryInfo;
    }

    public MallUpdateInfo getMallUpdateInfo() {
        return this.mallUpdateInfo;
    }

    public Medal getMedal() {
        return this.medal;
    }

    public int getModuleType() {
        return this.moduleType;
    }

    public Order getOrder() {
        return this.order;
    }

    public int getOrderStyle() {
        return this.orderStyle;
    }

    public QuickCommentConfig getQuickCommentConfig() {
        return this.quickCommentConfig;
    }

    public QuickReplyInfo getQuickReplyInfo() {
        return this.quickReplyInfo;
    }

    public int getQuoter_status() {
        return this.quoter_status;
    }

    public int getRecHistoryType() {
        return this.recHistoryType;
    }

    public Recommend getRecommend() {
        return this.recommend;
    }

    public RedEnvelopeInfo getRedEnvelopeInfo() {
        return this.redEnvelopeInfo;
    }

    public UniversalDetailConDef getReferFriends() {
        return this.referFriends;
    }

    public String getRemindText() {
        return this.remindText;
    }

    public Review getReview() {
        return this.review;
    }

    public int getRouteType() {
        return this.routeType;
    }

    public ShareInfo getShareInfo() {
        return this.shareInfo;
    }

    public int getShowLimitCount() {
        return this.showLimitCount;
    }

    public int getStorageType() {
        return this.storageType;
    }

    public SubscribeFriendInfo getSubscribeFriendInfo() {
        return this.subscribeFriendInfo;
    }

    public TemplateShare getTemplateShare() {
        return this.templateShare;
    }

    public String getTemplateSupportVersion() {
        return this.templateSupportVersion;
    }

    public String getTimelineName() {
        return this.timelineName;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public int getTipCode() {
        return this.tipCode;
    }

    public String getTipContent() {
        return this.tipContent;
    }

    public String getTipText() {
        return this.tipText;
    }

    public int getTipType() {
        return this.tipType;
    }

    public UniversalDetailConDef getTitle() {
        return this.title;
    }

    public UniversalDetailConDef getTopText() {
        return this.topText;
    }

    public int getTrendSourceType() {
        return this.trendSourceType;
    }

    public int getType() {
        return this.type;
    }

    public User getUser() {
        return this.user;
    }

    public VideoOrder getVideoOrder() {
        return this.videoOrder;
    }

    public boolean isDescriptionAdapted() {
        return this.descriptionAdapted;
    }

    public boolean isHasListDataMore() {
        return this.hasListDataMore;
    }

    public boolean isHideGap() {
        return this.hideGap;
    }

    public boolean isIs_comment_load() {
        return this.is_comment_load;
    }

    public boolean isNeedLocateTop() {
        return this.needLocateTop;
    }

    public boolean isQuoted() {
        return this.quoted;
    }

    public boolean isShowFollowBuyRed() {
        return this.showFollowBuyRed;
    }

    public boolean isShowGuideAtFriendsTail() {
        return this.showGuideAtFriendsTail;
    }

    public boolean isShowHotTitle() {
        return this.isShowHotTitle;
    }

    public boolean isShowModuleMomentRecentIcon() {
        return this.showModuleMomentRecentIcon;
    }

    public boolean isShowQuoter() {
        return this.showQuoter;
    }

    public boolean isShowStarFriendAddGuideTip() {
        return this.showStarFriendAddGuideTip;
    }
}
