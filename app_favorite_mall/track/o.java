package com.xunmeng.pinduoduo.app_favorite_mall.track;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class o extends b {
    @Override // com.xunmeng.pinduoduo.util.impr.Trackable
    public void track() {
        List<FavoriteMallInfo.Goods> list;
        int i;
        Integer num;
        String str;
        Integer num2;
        super.track();
        if (this.t == 0) {
            return;
        }
        List<FavoriteMallInfo.Goods> goodsList = ((FavoriteMallInfo) this.t).getGoodsList();
        String str2 = "is_unread";
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(goodsList) > 0) {
            int min = Math.min(com.xunmeng.pinduoduo.aop_defensor.l.u(goodsList), 2);
            int i2 = 0;
            while (i2 < min) {
                FavoriteMallInfo.Goods goods = (FavoriteMallInfo.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(goodsList, i2);
                if (goods == null) {
                    list = goodsList;
                    i = min;
                    str = str2;
                } else {
                    com.xunmeng.pinduoduo.app_favorite_mall.entity.t promotionInfo = goods.getPromotionInfo();
                    list = goodsList;
                    i = min;
                    EventTrackSafetyUtils.Builder appendSafely = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.b).idx(i2).pageElSn(2283078).appendSafely(str2, (Object) Integer.valueOf(((FavoriteMallInfo) this.t).getUnreadValue())).appendSafely("publisher_id", ((FavoriteMallInfo) this.t).getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(((FavoriteMallInfo) this.t).getPublisherType())).appendSafely("view_element_type", ((FavoriteMallInfo) this.t).getViewElementType()).appendSafely("publisher_subject_type", ((FavoriteMallInfo) this.t).getPublishSubjectType()).appendSafely("mall_type", ((FavoriteMallInfo) this.t).getMallShowType()).appendSafely("feeds_type", ((FavoriteMallInfo) this.t).getFeedsType());
                    String str3 = com.pushsdk.a.d;
                    if (promotionInfo != null) {
                        String a2 = promotionInfo.a();
                        str = str2;
                        num = com.pushsdk.a.d;
                        str3 = a2;
                    } else {
                        num = com.pushsdk.a.d;
                        str = str2;
                    }
                    EventTrackSafetyUtils.Builder appendSafely2 = appendSafely.appendSafely("activity_id", str3);
                    if (promotionInfo != null) {
                        num2 = Integer.valueOf(promotionInfo.b());
                    } else {
                        num2 = num;
                    }
                    appendSafely2.appendSafely("activity_type", (Object) num2).appendSafely("goods_id", goods.getGoodsId()).appendSafely("goods_type", goods.getGoodsType()).appendSafely("feeds_id", ((FavoriteMallInfo) this.t).getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(((FavoriteMallInfo) this.t).getFollowStatusInt())).appendSafely("feeds_idx", (Object) Integer.valueOf(((FavoriteMallInfo) this.t).getFeedsIdx())).appendSafely("p_rec", (Object) ((FavoriteMallInfo) this.t).getPRec()).impr().track();
                }
                i2++;
                goodsList = list;
                min = i;
                str2 = str;
            }
        }
        String str4 = str2;
        if (!TextUtils.isEmpty(((FavoriteMallInfo) this.t).getSectionNavText()) && !TextUtils.isEmpty(((FavoriteMallInfo) this.t).getSectionNavUrl())) {
            com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.b).pageElSn(2623556).appendSafely("publisher_id", ((FavoriteMallInfo) this.t).getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(((FavoriteMallInfo) this.t).getPublisherType())).appendSafely("publisher_subject_type", ((FavoriteMallInfo) this.t).getPublishSubjectType()).appendSafely("view_element_type", ((FavoriteMallInfo) this.t).getViewElementType()).appendSafely("mall_type", ((FavoriteMallInfo) this.t).getMallShowType()).appendSafely("feeds_type", ((FavoriteMallInfo) this.t).getFeedsType()).appendSafely("feeds_id", ((FavoriteMallInfo) this.t).getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(((FavoriteMallInfo) this.t).getFollowStatusInt())).appendSafely("feeds_idx", (Object) Integer.valueOf(((FavoriteMallInfo) this.t).getFeedsIdx())).appendSafely("date", (Object) Long.valueOf(((FavoriteMallInfo) this.t).datePt)).appendSafely("p_rec", (Object) ((FavoriteMallInfo) this.t).getPRec()).impr().track();
        }
        if (!TextUtils.isEmpty(((FavoriteMallInfo) this.t).getPublisherName()) && !TextUtils.isEmpty(((FavoriteMallInfo) this.t).getPublisherLink())) {
            com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.b).pageElSn(2283077).appendSafely(str4, (Object) Integer.valueOf(((FavoriteMallInfo) this.t).getUnreadValue())).appendSafely("publisher_id", ((FavoriteMallInfo) this.t).getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(((FavoriteMallInfo) this.t).getPublisherType())).appendSafely("publisher_subject_type", ((FavoriteMallInfo) this.t).getPublishSubjectType()).appendSafely("view_element_type", ((FavoriteMallInfo) this.t).getViewElementType()).appendSafely("mall_type", ((FavoriteMallInfo) this.t).getMallShowType()).appendSafely("feeds_type", ((FavoriteMallInfo) this.t).getFeedsType()).appendSafely("feeds_id", ((FavoriteMallInfo) this.t).getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(((FavoriteMallInfo) this.t).getFollowStatusInt())).appendSafely("feeds_idx", (Object) Integer.valueOf(((FavoriteMallInfo) this.t).getFeedsIdx())).appendSafely("date", (Object) Long.valueOf(((FavoriteMallInfo) this.t).datePt)).appendSafely("p_rec", (Object) ((FavoriteMallInfo) this.t).getPRec()).impr().track();
        }
    }

    public o(FavoriteMallInfo favoriteMallInfo, String str, Context context) {
        super(favoriteMallInfo, str, context);
    }
}
