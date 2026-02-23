package com.xunmeng.pinduoduo.search.entity.header;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.search.common_mall.ui_tag.g;
import com.xunmeng.pinduoduo.search.entity.q;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchStarMallAds {
    private List<MallEntity> malls;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class MallEntity {
        public static final int THRESHOLD_GOODS_ITEMS = 4;
        @SerializedName("slide_imgs")
        private List<a> bannerItems;
        @SerializedName("items")
        private List<q> goodsList;
        @SerializedName("hint")
        private String hint;
        private boolean isLongTxt;
        private transient boolean isNewData = true;
        @SerializedName("log_map")
        private JsonElement logMap;
        @SerializedName("height")
        private int mainImageHeight;
        @SerializedName("image_url")
        private String mainImageUrl;
        @SerializedName("width")
        private int mainImageWidth;
        @SerializedName("mall_brand_site")
        private String mallBrandSite;
        @SerializedName("mall_id")
        private String mallId;
        @SerializedName("mall_logo")
        private String mallLogo;
        @SerializedName("mall_summary_list")
        private List<g> mallSummaryList;
        private transient boolean needForceRefresh;
        @SerializedName("pdd_route")
        private String pddRoute;
        @SerializedName("style")
        private int style;
        @SerializedName("base_image_url")
        private String superStarMallBg;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            MallEntity mallEntity = (MallEntity) obj;
            return com.xunmeng.pinduoduo.basekit.util.q.a(this.mallId, mallEntity.mallId) && com.xunmeng.pinduoduo.basekit.util.q.a(this.mallLogo, mallEntity.mallLogo) && com.xunmeng.pinduoduo.basekit.util.q.a(this.mainImageUrl, mallEntity.mainImageUrl) && com.xunmeng.pinduoduo.basekit.util.q.a(this.pddRoute, mallEntity.pddRoute) && com.xunmeng.pinduoduo.basekit.util.q.a(this.goodsList, mallEntity.goodsList) && com.xunmeng.pinduoduo.basekit.util.q.a(Integer.valueOf(this.style), Integer.valueOf(mallEntity.style));
        }

        public int hashCode() {
            return com.xunmeng.pinduoduo.basekit.util.q.c(this.mallId, this.mallLogo, this.mainImageUrl, this.pddRoute, this.goodsList, Integer.valueOf(this.style));
        }

        public boolean isLongTxt() {
            g gVar;
            if (this.isLongTxt) {
                return true;
            }
            List<g> list = this.mallSummaryList;
            boolean z = false;
            if (list != null && l.u(list) != 0) {
                Iterator V = l.V(this.mallSummaryList);
                while (V.hasNext() && ((gVar = (g) V.next()) == null || !gVar.s() || !(z = gVar.t()))) {
                }
                this.isLongTxt = z;
            }
            return z;
        }

        public boolean isNewStyle() {
            int i = this.style;
            if (i == 1 || i == 2) {
                return true;
            }
            return false;
        }

        public boolean isSuperStyle() {
            return !TextUtils.isEmpty(this.superStarMallBg);
        }

        public void refreshBannerItemTrackStatus() {
            List<a> list = this.bannerItems;
            if (list == null) {
                return;
            }
            Iterator V = l.V(list);
            while (V.hasNext()) {
                ((a) V.next()).f(false);
            }
        }

        public void setIsNewData(boolean z) {
            this.isNewData = z;
        }

        public void setLongTxt(boolean z) {
            this.isLongTxt = z;
        }

        public void setNeedForceRefresh(boolean z) {
            this.needForceRefresh = z;
        }

        public void setStyle(int i) {
            this.style = i;
        }

        public List<a> getBannerItems() {
            return this.bannerItems;
        }

        public List<q> getGoodsList() {
            return this.goodsList;
        }

        public String getHint() {
            return this.hint;
        }

        public boolean getIsNewData() {
            return this.isNewData;
        }

        public JsonElement getLogMap() {
            return this.logMap;
        }

        public int getMainImageHeight() {
            return this.mainImageHeight;
        }

        public String getMainImageUrl() {
            return this.mainImageUrl;
        }

        public int getMainImageWidth() {
            return this.mainImageWidth;
        }

        public String getMallBrandSite() {
            return this.mallBrandSite;
        }

        public String getMallId() {
            return this.mallId;
        }

        public String getMallLogo() {
            return this.mallLogo;
        }

        public List<g> getMallSummaryList() {
            return this.mallSummaryList;
        }

        public String getPddRoute() {
            return this.pddRoute;
        }

        public int getStyle() {
            return this.style;
        }

        public boolean isNeedForceRefresh() {
            return this.needForceRefresh;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
        private String g;
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
        private String h;
        @SerializedName("image")
        private String i;
        @SerializedName("ad")
        private JsonElement j;
        private transient boolean k;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            String str = this.g;
            if (str == null ? aVar.g != null : !l.R(str, aVar.g)) {
                return false;
            }
            String str2 = this.h;
            if (str2 == null ? aVar.h != null : !l.R(str2, aVar.h)) {
                return false;
            }
            String str3 = this.i;
            String str4 = aVar.i;
            if (str3 != null) {
                return l.R(str3, str4);
            }
            return str4 == null;
        }

        public int hashCode() {
            int i;
            int i2;
            String str = this.g;
            int i3 = 0;
            if (str != null) {
                i = l.i(str);
            } else {
                i = 0;
            }
            int i4 = i * 31;
            String str2 = this.h;
            if (str2 != null) {
                i2 = l.i(str2);
            } else {
                i2 = 0;
            }
            int i5 = (i4 + i2) * 31;
            String str3 = this.i;
            if (str3 != null) {
                i3 = l.i(str3);
            }
            return i5 + i3;
        }

        public void f(boolean z) {
            this.k = z;
        }

        public String a() {
            return this.g;
        }

        public String b() {
            return this.h;
        }

        public String c() {
            return this.i;
        }

        public JsonElement d() {
            return this.j;
        }

        public boolean e() {
            return this.k;
        }
    }

    public List<MallEntity> getMalls() {
        return this.malls;
    }
}
