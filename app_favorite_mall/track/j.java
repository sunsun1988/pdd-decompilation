package com.xunmeng.pinduoduo.app_favorite_mall.track;

import android.content.Context;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class j extends Trackable<FavoriteMallInfo.MerchantVideoGallery> {
    private final int b;
    private final int c;
    private FavoriteMallInfo d;

    @Override // com.xunmeng.pinduoduo.util.impr.Trackable
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        j jVar = (j) obj;
        return this.b == jVar.b && this.c == jVar.c;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.Trackable
    public int hashCode() {
        return com.xunmeng.pinduoduo.basekit.util.q.c(Integer.valueOf(super.hashCode()), Integer.valueOf(this.b), Integer.valueOf(this.c));
    }

    public void a(Context context) {
        if (this.d == null) {
            return;
        }
        com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(context).pageElSn(this.c).appendSafely("mall_type", this.d.getMallShowType()).append("v_idx", String.valueOf(this.b)).appendSafely("is_unread", (Object) Integer.valueOf(this.d.getUnreadValue())).appendSafely("publisher_id", this.d.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(this.d.getPublisherType())).appendSafely("feeds_type", this.d.getFeedsType()).appendSafely("feeds_id", this.d.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(this.d.getFollowStatusInt())).appendSafely("feeds_idx", (Object) Integer.valueOf(this.d.getFeedsIdx())).appendSafely("p_rec", (Object) this.d.getPRec()).impr().track();
    }

    public j(FavoriteMallInfo.MerchantVideoGallery merchantVideoGallery, FavoriteMallInfo favoriteMallInfo, String str, int i, int i2) {
        super(merchantVideoGallery, str);
        this.b = i;
        this.c = i2;
        this.d = favoriteMallInfo;
    }
}
