package com.xunmeng.pinduoduo.app_favorite_mall.adapter;

import android.content.Context;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class l extends com.xunmeng.pinduoduo.app_favorite_mall.track.b {
    private int c;

    @Override // com.xunmeng.pinduoduo.util.impr.Trackable
    public void track() {
        Object obj;
        Object obj2;
        String o;
        String str;
        Object obj3;
        Object obj4;
        String o2;
        int i;
        super.track();
        if (this.t != 0) {
            com.xunmeng.pinduoduo.app_favorite_mall.entity.u redPacketData = ((FavoriteMallInfo) this.t).getRedPacketData();
            EventTrackSafetyUtils.Builder appendSafely = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.b).pageElSn(2283077).append("idx", this.c).appendSafely("is_unread", (Object) Integer.valueOf(((FavoriteMallInfo) this.t).getUnreadValue())).appendSafely("publisher_id", ((FavoriteMallInfo) this.t).getPublisherId()).appendSafely("publisher_subject_type", ((FavoriteMallInfo) this.t).getPublishSubjectType()).appendSafely("publisher_type", (Object) Integer.valueOf(((FavoriteMallInfo) this.t).getPublisherType())).appendSafely("view_element_type", ((FavoriteMallInfo) this.t).getViewElementType()).appendSafely("feeds_type", ((FavoriteMallInfo) this.t).getFeedsType()).appendSafely("feeds_id", ((FavoriteMallInfo) this.t).getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(((FavoriteMallInfo) this.t).getFollowStatusInt())).appendSafely("p_rec", (Object) ((FavoriteMallInfo) this.t).getPRec());
            if (redPacketData != null) {
                obj = Integer.valueOf(redPacketData.q() ? 1 : 0);
            } else {
                obj = redPacketData;
            }
            EventTrackSafetyUtils.Builder appendSafely2 = appendSafely.appendSafely("is_gray", obj);
            if (redPacketData != null) {
                obj2 = Integer.valueOf(redPacketData.s() ? 1 : 0);
            } else {
                obj2 = redPacketData;
            }
            EventTrackSafetyUtils.Builder appendSafely3 = appendSafely2.appendSafely("is_open_window", obj2).appendSafely("feeds_idx", (Object) Integer.valueOf(((FavoriteMallInfo) this.t).getFeedsIdx()));
            if (redPacketData == null) {
                str = "feeds_idx";
                o = null;
            } else {
                o = redPacketData.o();
                str = "feeds_idx";
            }
            appendSafely3.appendSafely("activity_sn", o).impr().track();
            EventTrackSafetyUtils.Builder appendSafely4 = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.b).pageElSn(2283078).append("idx", this.c).appendSafely("is_unread", (Object) Integer.valueOf(((FavoriteMallInfo) this.t).getUnreadValue())).appendSafely("publisher_id", ((FavoriteMallInfo) this.t).getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(((FavoriteMallInfo) this.t).getPublisherType())).appendSafely("publisher_subject_type", ((FavoriteMallInfo) this.t).getPublishSubjectType()).appendSafely("view_element_type", ((FavoriteMallInfo) this.t).getViewElementType()).appendSafely("feeds_type", ((FavoriteMallInfo) this.t).getFeedsType()).appendSafely("feeds_id", ((FavoriteMallInfo) this.t).getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(((FavoriteMallInfo) this.t).getFollowStatusInt())).appendSafely("p_rec", (Object) ((FavoriteMallInfo) this.t).getPRec());
            if (redPacketData != null) {
                obj3 = Integer.valueOf(redPacketData.q() ? 1 : 0);
            } else {
                obj3 = redPacketData;
            }
            EventTrackSafetyUtils.Builder appendSafely5 = appendSafely4.appendSafely("is_gray", obj3);
            if (redPacketData != null) {
                obj4 = Integer.valueOf(redPacketData.s() ? 1 : 0);
            } else {
                obj4 = redPacketData;
            }
            EventTrackSafetyUtils.Builder appendSafely6 = appendSafely5.appendSafely("is_open_window", obj4).appendSafely(str, (Object) Integer.valueOf(((FavoriteMallInfo) this.t).getFeedsIdx()));
            if (redPacketData == null) {
                o2 = null;
            } else {
                o2 = redPacketData.o();
            }
            appendSafely6.appendSafely("activity_sn", o2).impr().track();
            if (((FavoriteMallInfo) this.t).isNewRedType()) {
                EventTrackSafetyUtils.Builder b = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.b);
                if (((FavoriteMallInfo) this.t).getFollowStatus()) {
                    i = 6376506;
                } else {
                    i = 6376505;
                }
                b.pageElSn(i).append("idx", this.c).appendSafely("is_unread", (Object) Integer.valueOf(((FavoriteMallInfo) this.t).getUnreadValue())).appendSafely("publisher_id", ((FavoriteMallInfo) this.t).getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(((FavoriteMallInfo) this.t).getPublisherType())).appendSafely("publisher_subject_type", ((FavoriteMallInfo) this.t).getPublishSubjectType()).appendSafely("view_element_type", ((FavoriteMallInfo) this.t).getViewElementType()).appendSafely("feeds_type", ((FavoriteMallInfo) this.t).getFeedsType()).appendSafely("feeds_id", ((FavoriteMallInfo) this.t).getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(((FavoriteMallInfo) this.t).getFollowStatusInt())).appendSafely("like_from", "41858").impr().track();
            }
        }
    }

    public l(FavoriteMallInfo favoriteMallInfo, String str, Context context) {
        super(favoriteMallInfo, str, context);
    }

    public l a(int i) {
        this.c = i;
        return this;
    }
}
