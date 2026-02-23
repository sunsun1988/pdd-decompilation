package com.xunmeng.pinduoduo.social.common.util;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.MallUpdateInfo;
import com.xunmeng.pinduoduo.social.common.entity.Medal;
import com.xunmeng.pinduoduo.social.common.entity.Moment;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h {
    public static EventTrackSafetyUtils.Builder a(Context context, Moment moment) {
        return b(context, moment, false);
    }

    public static EventTrackSafetyUtils.Builder c(Context context, Moment moment) {
        return d(context, moment, false);
    }

    public static EventTrackSafetyUtils.Builder e(Context context, Moment moment) {
        return f(context, moment, false);
    }

    public static EventTrackSafetyUtils.Builder g(Context context, Moment moment) {
        return h(context, moment, false);
    }

    public static EventTrackSafetyUtils.Builder b(Context context, Moment moment, boolean z) {
        return i(context, moment, z);
    }

    public static EventTrackSafetyUtils.Builder d(Context context, Moment moment, boolean z) {
        EventTrackSafetyUtils.Builder i = i(context, moment, z);
        if (moment != null && !TextUtils.isEmpty(moment.getIRec())) {
            i.append("i_rec", moment.getIRec());
        }
        return i;
    }

    public static EventTrackSafetyUtils.Builder f(Context context, Moment moment, boolean z) {
        return j(context, moment, z);
    }

    public static EventTrackSafetyUtils.Builder h(Context context, Moment moment, boolean z) {
        EventTrackSafetyUtils.Builder j = j(context, moment, z);
        if (moment != null && !TextUtils.isEmpty(moment.getIRec())) {
            j.append("i_rec", moment.getIRec());
        }
        return j;
    }

    private static EventTrackSafetyUtils.Builder i(Context context, Moment moment, boolean z) {
        int i;
        EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(context);
        if (moment != null) {
            String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment.getUser()).h(i.f22148a).j(com.pushsdk.a.d);
            int trendSourceType = moment.getTrendSourceType();
            if (-1 == trendSourceType) {
                String a2 = bn.a(context);
                if (!TextUtils.isEmpty(a2)) {
                    trendSourceType = ai.c(a2);
                }
            }
            Moment.Goods goods = moment.getGoods();
            if (goods != null) {
                with.append("goods_id", goods.getGoodsId());
            }
            Moment.RedEnvelopeInfo redEnvelopeInfo = moment.getRedEnvelopeInfo();
            if (redEnvelopeInfo != null) {
                with.append("red_envelope_status", redEnvelopeInfo.getStatus());
                with.append("out_envelope_type", redEnvelopeInfo.getOutRedEnvelopeType());
                with.append("red_envelope_type", redEnvelopeInfo.getRedEnvelopeType());
            }
            with.append("broadcast_sn", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(j.f22149a).j(com.pushsdk.a.d));
            Medal medal = moment.getMedal();
            if (medal != null) {
                if (medal.getMedalTicket() != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                with.append("is_show_medal_coupon", i);
            }
            MallUpdateInfo mallUpdateInfo = moment.getMallUpdateInfo();
            if (mallUpdateInfo != null) {
                with.append("mall_id", (Object) Long.valueOf(mallUpdateInfo.getMallId()));
            }
            if (moment.getIndex() >= 0 && ci.aP()) {
                with.append("index", moment.getIndex());
            }
            with.append("scid", str).append("storage_type", moment.getStorageType()).append("tl_timestamp", (Object) Long.valueOf(moment.getTimestamp())).append("idx", moment.getIdx()).append("tl_type", moment.getType()).append("tl_scene", trendSourceType);
        }
        if (z) {
            with.append("pxq", 1);
        }
        return with;
    }

    private static EventTrackSafetyUtils.Builder j(Context context, Moment moment, boolean z) {
        String str;
        EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(context);
        if (moment != null) {
            int trendSourceType = moment.getTrendSourceType();
            if (-1 == trendSourceType) {
                String a2 = bn.a(context);
                if (!TextUtils.isEmpty(a2)) {
                    trendSourceType = ai.c(a2);
                }
            }
            EventTrackSafetyUtils.Builder append = with.append("ad_type", com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment.getAdsConfig()).h(k.f22150a).j(0));
            if (!TextUtils.isEmpty(moment.getBroadcastSn())) {
                str = moment.getBroadcastSn();
            } else {
                str = com.pushsdk.a.d;
            }
            append.append("broadcast_sn", str).append("storage_type", moment.getStorageType()).append("tl_timestamp", (Object) Long.valueOf(moment.getTimestamp())).append("tl_type", moment.getType()).append("tl_scene", trendSourceType);
        }
        if (z) {
            with.append("pxq", 1);
        }
        return with;
    }
}
