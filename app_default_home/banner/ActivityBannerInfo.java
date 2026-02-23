package com.xunmeng.pinduoduo.app_default_home.banner;

import com.google.gson.JsonElement;
import com.pushsdk.a;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_default_home.util.k;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ActivityBannerInfo implements Serializable {
    public static final int BANNER_FLIPPER = 1;
    public static final int BANNER_SIDE_FLIPPER = 2;
    public static final int CHANNEL_DOUBLE_FLIP = 121;
    public static final int REGULAR_BANNER = 0;
    private static final long serialVersionUID = -8151172803143057896L;
    public ActivityBannerAttribute attribute;
    public int channel;
    public long end_time;
    public JsonElement exp_track;
    private Map<String, String> exp_track_map;
    public BannerGoodsInfo goods_info;
    public String id;
    public String img_url;
    public String link_url;
    public long start_time;
    public JsonElement stat_track;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class ActivityBannerAttribute implements Serializable {
        public static final int BANNER_BELOW = 2;
        public static final int BANNER_UP = 1;
        private static final long serialVersionUID = -7264162991261386863L;
        public int height;
        public int inner_img_height;
        public int inner_img_width;
        public SideElementInfo left_entrance;
        public int margin;
        public int padding_left;
        public int padding_top;
        public int position = 2;
        public SideElementInfo right_entrance;
        public int width;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActivityBannerAttribute activityBannerAttribute = (ActivityBannerAttribute) obj;
            if (this.position != activityBannerAttribute.position || this.margin != activityBannerAttribute.margin) {
                return false;
            }
            SideElementInfo sideElementInfo = this.left_entrance;
            if (sideElementInfo == null ? activityBannerAttribute.left_entrance != null : !sideElementInfo.equals(activityBannerAttribute.left_entrance)) {
                return false;
            }
            SideElementInfo sideElementInfo2 = this.right_entrance;
            SideElementInfo sideElementInfo3 = activityBannerAttribute.right_entrance;
            if (sideElementInfo2 != null) {
                return sideElementInfo2.equals(sideElementInfo3);
            }
            return sideElementInfo3 == null;
        }

        public int hashCode() {
            int i;
            int i2 = ((this.position * 31) + this.margin) * 31;
            SideElementInfo sideElementInfo = this.left_entrance;
            int i3 = 0;
            if (sideElementInfo != null) {
                i = sideElementInfo.hashCode();
            } else {
                i = 0;
            }
            int i4 = (i2 + i) * 31;
            SideElementInfo sideElementInfo2 = this.right_entrance;
            if (sideElementInfo2 != null) {
                i3 = sideElementInfo2.hashCode();
            }
            return i4 + i3;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class BannerGoodsDetail implements Serializable {
        private static final long serialVersionUID = 7163705395874625149L;
        public String goods_id;
        public String image_url;
        public JsonElement p_rec;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            String str = this.goods_id;
            String str2 = ((BannerGoodsDetail) obj).goods_id;
            if (str != null) {
                return l.R(str, str2);
            }
            return str2 == null;
        }

        public int hashCode() {
            String str = this.goods_id;
            if (str != null) {
                return l.i(str);
            }
            return 0;
        }

        public String toString() {
            return "BannerGoodsDetail{goods_id='" + this.goods_id + "', image_url='" + this.image_url + "', p_rec=" + this.p_rec + '}';
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class BannerGoodsInfo implements Serializable {
        private static final long serialVersionUID = 7163705395874625149L;
        public List<BannerGoodsDetail> goods;
        public String list_token;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            List<BannerGoodsDetail> list = this.goods;
            List<BannerGoodsDetail> list2 = ((BannerGoodsInfo) obj).goods;
            if (list != null) {
                return list.equals(list2);
            }
            return list2 == null;
        }

        public int hashCode() {
            List<BannerGoodsDetail> list = this.goods;
            if (list != null) {
                return list.hashCode();
            }
            return 0;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class SideElementInfo implements Serializable {
        public int height;
        public String image_url;
        public String link_url;
        public int padding_left;
        public int padding_top;
        public String title;
        public String title_color;
        public int title_padding_left;
        public int title_padding_top;
        public int title_size;
        public int width;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            SideElementInfo sideElementInfo = (SideElementInfo) obj;
            String str = this.image_url;
            if (str == null ? sideElementInfo.image_url != null : !l.R(str, sideElementInfo.image_url)) {
                return false;
            }
            String str2 = this.link_url;
            String str3 = sideElementInfo.link_url;
            if (str2 != null) {
                return l.R(str2, str3);
            }
            return str3 == null;
        }

        public int hashCode() {
            int i;
            String str = this.image_url;
            int i2 = 0;
            if (str != null) {
                i = l.i(str);
            } else {
                i = 0;
            }
            int i3 = i * 31;
            String str2 = this.link_url;
            if (str2 != null) {
                i2 = l.i(str2);
            }
            return i3 + i2;
        }

        public String toString() {
            return "SideElementInfo{padding_top=" + this.padding_top + ", padding_left=" + this.padding_left + ", width=" + this.width + ", height=" + this.height + ", image_url='" + this.image_url + "', link_url='" + this.link_url + "', title='" + this.title + "', title_color='" + this.title_color + "', title_size=" + this.title_size + ", title_padding_top=" + this.title_padding_top + ", title_padding_left=" + this.title_padding_left + '}';
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ActivityBannerInfo activityBannerInfo = (ActivityBannerInfo) obj;
        String str = this.id;
        if (str == null ? activityBannerInfo.id != null : !l.R(str, activityBannerInfo.id)) {
            return false;
        }
        String str2 = this.link_url;
        if (str2 == null ? activityBannerInfo.link_url != null : !l.R(str2, activityBannerInfo.link_url)) {
            return false;
        }
        String str3 = this.img_url;
        if (str3 == null ? activityBannerInfo.img_url != null : !l.R(str3, activityBannerInfo.img_url)) {
            return false;
        }
        ActivityBannerAttribute activityBannerAttribute = this.attribute;
        if (activityBannerAttribute == null ? activityBannerInfo.attribute != null : !activityBannerAttribute.equals(activityBannerInfo.attribute)) {
            return false;
        }
        BannerGoodsInfo bannerGoodsInfo = this.goods_info;
        BannerGoodsInfo bannerGoodsInfo2 = activityBannerInfo.goods_info;
        if (bannerGoodsInfo != null) {
            return bannerGoodsInfo.equals(bannerGoodsInfo2);
        }
        return bannerGoodsInfo2 == null;
    }

    public int getBannerStyle() {
        if (this.channel == 121) {
            return 2;
        }
        if (hasGoodsInfo()) {
            return 1;
        }
        return 0;
    }

    public Map<String, String> getExpTrackMap() {
        Map<String, String> a2 = k.a(this.exp_track_map, this.exp_track);
        this.exp_track_map = a2;
        return a2;
    }

    public String getFlipperTag() {
        return hashCode() + a.d;
    }

    public List<BannerGoodsDetail> getGoodsList() {
        BannerGoodsInfo bannerGoodsInfo = this.goods_info;
        if (bannerGoodsInfo == null) {
            return null;
        }
        List<BannerGoodsDetail> list = bannerGoodsInfo.goods;
        if (getBannerStyle() == 1 && list != null && l.u(list) > 3) {
            return list.subList(0, 3);
        }
        return list;
    }

    public SideElementInfo getLeftElement() {
        ActivityBannerAttribute activityBannerAttribute = this.attribute;
        if (activityBannerAttribute != null) {
            return activityBannerAttribute.left_entrance;
        }
        return null;
    }

    public String getListToken() {
        BannerGoodsInfo bannerGoodsInfo = this.goods_info;
        if (bannerGoodsInfo == null) {
            return null;
        }
        return bannerGoodsInfo.list_token;
    }

    public SideElementInfo getRightElement() {
        ActivityBannerAttribute activityBannerAttribute = this.attribute;
        if (activityBannerAttribute != null) {
            return activityBannerAttribute.right_entrance;
        }
        return null;
    }

    public boolean hasGoodsInfo() {
        BannerGoodsInfo bannerGoodsInfo = this.goods_info;
        if (bannerGoodsInfo != null && bannerGoodsInfo.goods != null && l.u(this.goods_info.goods) > 0) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        String str = this.id;
        int i5 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i6 = i * 31;
        String str2 = this.link_url;
        if (str2 != null) {
            i2 = l.i(str2);
        } else {
            i2 = 0;
        }
        int i7 = (i6 + i2) * 31;
        String str3 = this.img_url;
        if (str3 != null) {
            i3 = l.i(str3);
        } else {
            i3 = 0;
        }
        int i8 = (i7 + i3) * 31;
        ActivityBannerAttribute activityBannerAttribute = this.attribute;
        if (activityBannerAttribute != null) {
            i4 = activityBannerAttribute.hashCode();
        } else {
            i4 = 0;
        }
        int i9 = (i8 + i4) * 31;
        BannerGoodsInfo bannerGoodsInfo = this.goods_info;
        if (bannerGoodsInfo != null) {
            i5 = bannerGoodsInfo.hashCode();
        }
        return i9 + i5;
    }

    public boolean isActivityTime() {
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        if (currentTimeMillis >= this.start_time && currentTimeMillis < this.end_time) {
            return true;
        }
        return false;
    }
}
