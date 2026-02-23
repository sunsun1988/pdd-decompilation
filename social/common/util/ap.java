package com.xunmeng.pinduoduo.social.common.util;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.ImgsVideoTrackEntity;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.TemplateRelatedGoodsEntity;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ap {
    public static boolean b(Moment moment) {
        if (moment != null && 502 == moment.getStorageType()) {
            return true;
        }
        return false;
    }

    private static boolean c(Context context) {
        if (context != null && !com.xunmeng.pinduoduo.util.a.c(context)) {
            return true;
        }
        return false;
    }

    public static void a(Context context, Moment moment) {
        if (c(context) && moment != null) {
            if (moment.getUser() != null) {
                if (!TextUtils.isEmpty(moment.getUser().getAvatar())) {
                    h.e(context, moment).pageElSn(3715994).impr().track();
                }
                if (!TextUtils.isEmpty(moment.getUser().getDisplayName())) {
                    h.e(context, moment).pageElSn(3715995).impr().track();
                }
            }
            if (ag.c(moment)) {
                h.e(context, moment).pageElSn(3723750).impr().track();
            }
            if (!TextUtils.isEmpty(ag.a(moment))) {
                h.e(context, moment).pageElSn(3715996).impr().track();
            }
            if (moment.getAdsConfig() != null) {
                if (moment.getAdsConfig().isShowComments()) {
                    h.e(context, moment).pageElSn(3717199).impr().track();
                }
                if (moment.getAdsConfig().isShowLikes()) {
                    h.e(context, moment).pageElSn(3717198).impr().track();
                }
                int adsType = moment.getAdsConfig().getAdsType();
                String str = com.pushsdk.a.d;
                if (1 == adsType) {
                    String d = ag.d(moment);
                    String e = ag.e(moment);
                    EventTrackSafetyUtils.Builder impr = h.e(context, moment).pageElSn(3716074).impr();
                    if (TextUtils.isEmpty(d)) {
                        d = com.pushsdk.a.d;
                    }
                    impr.append("mall_id", d);
                    if (!TextUtils.isEmpty(e)) {
                        str = e;
                    }
                    impr.append("brand_id", str);
                    impr.track();
                } else if (3 == moment.getAdsConfig().getAdsType()) {
                    TemplateRelatedGoodsEntity b = ag.b(moment);
                    if (b != null) {
                        String goodsId = b.getGoodsId();
                        String mallId = b.getMallId();
                        EventTrackSafetyUtils.Builder pageElSn = h.e(context, moment).pageElSn(3716076);
                        if (TextUtils.isEmpty(goodsId)) {
                            goodsId = com.pushsdk.a.d;
                        }
                        EventTrackSafetyUtils.Builder append = pageElSn.append("goods_id", goodsId);
                        if (!TextUtils.isEmpty(mallId)) {
                            str = mallId;
                        }
                        append.append("mall_id", str).impr().track();
                    }
                } else if (2 == moment.getAdsConfig().getAdsType()) {
                    h.e(context, moment).pageElSn(3716077).impr().track();
                }
            }
            List<ImgsVideoTrackEntity> f = ag.f(moment);
            if (f != null && !f.isEmpty()) {
                int i = 0;
                while (i < com.xunmeng.pinduoduo.aop_defensor.l.u(f)) {
                    i++;
                    h.e(context, moment).pageElSn(3715997).append("goods_id", ((ImgsVideoTrackEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(f, i)).getGoodsId()).append("mall_id", ((ImgsVideoTrackEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(f, i)).getMallId()).append("pic_position", i).impr().track();
                }
            }
        }
    }
}
