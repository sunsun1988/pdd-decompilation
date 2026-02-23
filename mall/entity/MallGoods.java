package com.xunmeng.pinduoduo.mall.entity;

import android.support.v4.util.j$$ExternalSynthetic0;
import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.mall.entity.ai;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallGoods extends com.xunmeng.pinduoduo.mall.i.a {
    private List<String> bigThumbUrlList;
    private int bigTypePosition;
    @SerializedName("cycle_pic_list")
    public List<String> cyclePicList;
    private String discount;
    @SerializedName("extend_map")
    public a extendMap;
    @SerializedName("goods_icon_list")
    private List<IconTag> goodsIconList;
    @SerializedName("goods_video")
    public b goodsVideo;
    public ac hdThumbWm;
    private boolean isFirstPage;
    @SerializedName("is_use_promotion")
    public int isUsePromotion;
    public boolean nextHasPromotion;
    @SerializedName("pair_info")
    private PairInfo pairInfo;
    @SerializedName("price_discount")
    private String priceDiscount;
    @SerializedName("promotion_price")
    public long promotionPrice;
    @SerializedName("prop_tag_list")
    private List<PropTag> propTags;
    @SerializedName("shopping_merge_type")
    private int shoppingMergeType;
    @SerializedName("sku_overlay_vo")
    public d skuOverlayVo;
    @SerializedName("source_type")
    public int sourceType;
    private List<String> videos;
    private boolean hasVideoView = false;
    private boolean needInitVideo = false;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class a {
        @SerializedName("_oc_mkt_domain")

        /* renamed from: a  reason: collision with root package name */
        public String f17552a;
        @SerializedName("_oc_mkt_tr_sc")
        public String b;
        @SerializedName("_oc_mkt_tr_token")
        public String c;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {
        @SerializedName("cover_url")

        /* renamed from: a  reason: collision with root package name */
        public String f17553a;
        @SerializedName("video_url")
        public String b;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class c {
        @SerializedName("sku_id")

        /* renamed from: a  reason: collision with root package name */
        public long f17554a;
        @SerializedName("fav_count")
        public long b;
        @SerializedName("selected_time")
        public long c;

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (!j$$ExternalSynthetic0.m0(Long.valueOf(this.f17554a), Long.valueOf(cVar.f17554a)) || !j$$ExternalSynthetic0.m0(Long.valueOf(this.b), Long.valueOf(cVar.b)) || !j$$ExternalSynthetic0.m0(Long.valueOf(this.c), Long.valueOf(cVar.c))) {
                return false;
            }
            return true;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class d {
        @SerializedName("sku_tips")

        /* renamed from: a  reason: collision with root package name */
        public String f17555a;
        @SerializedName("sku_url_list")
        public List<String> b;
    }

    @Override // com.xunmeng.pinduoduo.entity.Goods
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ai.c) && getClass() == obj.getClass()) {
            return com.xunmeng.pinduoduo.aop_defensor.l.q(obj) == hashCode();
        } else if (!(obj instanceof MallGoods) || getClass() != obj.getClass()) {
            return false;
        } else {
            return TextUtils.equals(this.goods_id, ((Goods) obj).goods_id);
        }
    }

    public static String getTagTrackList(List<Goods.TagEntity> list) {
        StringBuilder sb = new StringBuilder("[");
        new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Goods.TagEntity tagEntity = (Goods.TagEntity) V.next();
            if (tagEntity != null) {
                String tagTrackInfo = tagEntity.getTagTrackInfo();
                if (!TextUtils.isEmpty(tagTrackInfo)) {
                    if (sb.length() > 1) {
                        sb.append(',');
                    }
                    sb.append(tagTrackInfo);
                }
            }
        }
        if (sb.length() == 1) {
            return com.pushsdk.a.d;
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // com.xunmeng.pinduoduo.entity.Goods
    public int hashCode() {
        if (this instanceof ai.c) {
            JsonElement jsonElement = ((ai.c) this).b;
            if (jsonElement == null) {
                return 0;
            }
            return com.xunmeng.pinduoduo.aop_defensor.l.q(jsonElement);
        } else if (this.goods_id == null) {
            return 0;
        } else {
            return com.xunmeng.pinduoduo.aop_defensor.l.i(this.goods_id);
        }
    }

    public boolean isCyclePicGoods() {
        List<String> list = this.cyclePicList;
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    public boolean isVideoGoods() {
        b bVar = this.goodsVideo;
        if (bVar != null && !TextUtils.isEmpty(bVar.b) && !TextUtils.isEmpty(this.goodsVideo.f17553a)) {
            return true;
        }
        return false;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class PropTag {
        @SerializedName("text_color")
        private String color;
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
        private String text;

        public void setColor(String str) {
            this.color = str;
        }

        public void setText(String str) {
            this.text = str;
        }

        public String getColor() {
            return this.color;
        }

        public String getText() {
            return this.text;
        }
    }

    public void setBigThumbUrlList(List<String> list) {
        this.bigThumbUrlList = list;
    }

    public void setBigTypePosition(int i) {
        this.bigTypePosition = i;
    }

    public void setDiscount(String str) {
        this.discount = str;
    }

    public void setFirstPage(boolean z) {
        this.isFirstPage = z;
    }

    public void setGoodsIconList(List<IconTag> list) {
        this.goodsIconList = list;
    }

    public void setHasVideoView(boolean z) {
        this.hasVideoView = z;
    }

    public void setNeedInitVideo(boolean z) {
        this.needInitVideo = z;
    }

    public void setPropTags(List<PropTag> list) {
        this.propTags = list;
    }

    public void setVideos(List<String> list) {
        this.videos = list;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class PairInfo {
        @SerializedName("goods_id")
        private String goodsId;
        @SerializedName("image_url")
        private String imageUrl;
        @SerializedName("link")
        private String link;
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
        private String subTitle;
        @SerializedName("title")
        private String title;

        public String getGoodsId() {
            return this.goodsId;
        }

        public String getImageUrl() {
            return this.imageUrl;
        }

        public String getLink() {
            return this.link;
        }

        public String getSubTitle() {
            return this.subTitle;
        }

        public String getTitle() {
            return this.title;
        }
    }

    public List<String> getBigThumbUrlList() {
        return this.bigThumbUrlList;
    }

    public int getBigTypePosition() {
        return this.bigTypePosition;
    }

    public String getDiscount() {
        return this.discount;
    }

    public List<IconTag> getGoodsIconList() {
        return this.goodsIconList;
    }

    public PairInfo getPairInfo() {
        return this.pairInfo;
    }

    public String getPriceDiscount() {
        return this.priceDiscount;
    }

    public List<PropTag> getPropTags() {
        return this.propTags;
    }

    public List<String> getVideos() {
        return this.videos;
    }

    public boolean isFirstPage() {
        return this.isFirstPage;
    }

    public boolean isHasVideoView() {
        return this.hasVideoView;
    }

    public boolean isNeedInitVideo() {
        return this.needInitVideo;
    }
}
