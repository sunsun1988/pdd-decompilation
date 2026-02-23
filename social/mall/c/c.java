package com.xunmeng.pinduoduo.social.mall.c;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.MallFeedVideo;
import com.xunmeng.pinduoduo.social.common.entity.MallForwardReview;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.mall.entity.CommentInfo;
import com.xunmeng.pinduoduo.social.mall.entity.LikeInfo;
import com.xunmeng.pinduoduo.social.mall.entity.MallInfo;
import com.xunmeng.pinduoduo.social.mall.entity.MallMoment;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    private static EventTrackSafetyUtils.Builder c(Context context, MallMoment mallMoment, com.xunmeng.pinduoduo.social.mall.a.e.c cVar) {
        EventTrackSafetyUtils.Builder with;
        String str;
        int i;
        int i2;
        if (cVar != null && cVar.c() != null) {
            with = EventTrackSafetyUtils.with(cVar.c(), EventTrackSafetyUtils.FragmentType.CURRENT);
        } else {
            with = EventTrackSafetyUtils.with(context);
        }
        if (mallMoment != null) {
            with.append("storage_type", mallMoment.getStorageType());
            with.append("publish_time", (Object) Long.valueOf(mallMoment.getTimestamp()));
            MallInfo mallInfo = mallMoment.getMallInfo();
            String str2 = com.pushsdk.a.d;
            if (mallInfo != null) {
                str = mallInfo.getMallId();
            } else {
                str = com.pushsdk.a.d;
            }
            with.append("mall_id", str);
            String broadcastSn = mallMoment.getBroadcastSn();
            if (!TextUtils.isEmpty(broadcastSn)) {
                str2 = broadcastSn;
            }
            with.append("broadcast_sn", str2);
            CommentInfo commentInfo = mallMoment.getCommentInfo();
            if (commentInfo != null) {
                i = commentInfo.getCommentCount();
            } else {
                i = 0;
            }
            with.append("comment_count", i);
            LikeInfo likeInfo = mallMoment.getLikeInfo();
            if (likeInfo != null) {
                i2 = likeInfo.getLikeCount();
            } else {
                i2 = 0;
            }
            with.append("like_count", i2);
            List<Moment.Goods> goodsList = mallMoment.getGoodsList();
            if (l.u(goodsList) > 0) {
                StringBuilder sb = new StringBuilder();
                for (int i3 = 0; i3 < l.u(goodsList); i3++) {
                    Moment.Goods goods = (Moment.Goods) l.y(goodsList, i3);
                    if (i3 != 0) {
                        sb.append(",");
                    }
                    sb.append(goods.getGoodsId());
                }
                with.append("goods_list", sb.toString());
            }
            with.append("index", mallMoment.getIndex());
            MallFeedVideo feedVideo = mallMoment.getFeedVideo();
            if (feedVideo != null && !TextUtils.isEmpty(feedVideo.getFeedId())) {
                with.append("feed_id", feedVideo.getFeedId());
            }
            MallForwardReview mallForwardReview = mallMoment.getMallForwardReview();
            if (mallForwardReview != null && !TextUtils.isEmpty(mallForwardReview.getReviewId())) {
                with.append("review_id", mallForwardReview.getReviewId());
            }
        }
        with.append("pxq", 1);
        return with;
    }

    public static EventTrackSafetyUtils.Builder a(Context context, MallMoment mallMoment, com.xunmeng.pinduoduo.social.mall.a.e.c cVar) {
        return c(context, mallMoment, cVar);
    }

    public static EventTrackSafetyUtils.Builder b(Context context, MallMoment mallMoment, com.xunmeng.pinduoduo.social.mall.a.e.c cVar) {
        EventTrackSafetyUtils.Builder c = c(context, mallMoment, cVar);
        if (mallMoment != null && !TextUtils.isEmpty(mallMoment.getIRec())) {
            c.append("i_rec", mallMoment.getIRec());
        }
        return c;
    }
}
