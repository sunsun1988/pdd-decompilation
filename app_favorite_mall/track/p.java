package com.xunmeng.pinduoduo.app_favorite_mall.track;

import android.content.Context;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class p extends Trackable<FavoriteMallInfo.Goods> {

    /* renamed from: a  reason: collision with root package name */
    public int f7461a;
    private Context e;
    private int f;
    private FavoriteMallInfo g;
    private com.xunmeng.pinduoduo.app_favorite_mall.entity.t h;

    @Override // com.xunmeng.pinduoduo.util.impr.Trackable
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        p pVar = (p) obj;
        FavoriteMallInfo favoriteMallInfo = this.g;
        if (favoriteMallInfo == null ? pVar.g != null : !favoriteMallInfo.equals(pVar.g)) {
            return false;
        }
        com.xunmeng.pinduoduo.app_favorite_mall.entity.t tVar = this.h;
        com.xunmeng.pinduoduo.app_favorite_mall.entity.t tVar2 = pVar.h;
        if (tVar != null) {
            return tVar.equals(tVar2);
        }
        return tVar2 == null;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.Trackable
    public void track() {
        if (this.t != 0 && this.h != null && this.g != null) {
            com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.e).idx(this.f7461a).pageElSn(this.f).appendSafely("is_unread", (Object) Integer.valueOf(this.g.getUnreadValue())).appendSafely("publisher_id", this.g.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(this.g.getPublisherType())).appendSafely("mall_type", this.g.getMallShowType()).appendSafely("activity_id", this.h.a()).appendSafely("activity_type", (Object) Integer.valueOf(this.h.b())).appendSafely("goods_id", ((FavoriteMallInfo.Goods) this.t).getGoodsId()).appendSafely("feeds_type", this.g.getFeedsType()).appendSafely("feeds_id", this.g.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(this.g.getFollowStatusInt())).appendSafely("feeds_idx", (Object) Integer.valueOf(this.g.getFeedsIdx())).appendSafely("p_rec", (Object) this.g.getPRec()).impr().track();
        }
    }

    public p(FavoriteMallInfo.Goods goods, int i, String str) {
        super(goods, str);
        this.f7461a = i;
        if (goods != null) {
            this.h = goods.getPromotionInfo();
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.Trackable
    public int hashCode() {
        int i;
        int hashCode = super.hashCode() * 31;
        FavoriteMallInfo favoriteMallInfo = this.g;
        int i2 = 0;
        if (favoriteMallInfo != null) {
            i = favoriteMallInfo.hashCode();
        } else {
            i = 0;
        }
        int i3 = (hashCode + i) * 31;
        com.xunmeng.pinduoduo.app_favorite_mall.entity.t tVar = this.h;
        if (tVar != null) {
            i2 = tVar.hashCode();
        }
        return i3 + i2;
    }

    public p b(int i) {
        this.f = i;
        return this;
    }

    public p c(Context context) {
        this.e = context;
        return this;
    }

    public p d(FavoriteMallInfo favoriteMallInfo) {
        this.g = favoriteMallInfo;
        return this;
    }
}
