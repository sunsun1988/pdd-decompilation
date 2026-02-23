package com.xunmeng.pinduoduo.favbase.n;

import android.content.Context;
import com.aimi.android.common.stat.EventStat;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.favbase.n.n;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class aa {
    public static void a(Context context, String str, int i, int i2) {
        if (context != null) {
            EventTrackSafetyUtils.with(context).pageElSn(2517320).append("cant_select_msg", str).append("cant_select_msg_type", i).append("warning_message_sub_type", i2).click().track();
        }
    }

    public static void b(Context context, int i, String str, int i2) {
        if (context != null) {
            EventTrackSafetyUtils.with(context).pageElSn(i).append("goods_id", str).append("goods_state", i2).click().track();
        }
    }

    public static void c(Context context, n.c cVar, boolean z, int i) {
        EventStat.Op op;
        if (context != null) {
            EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(context).pageElSn(i).append("tag_desc", cVar.desc()).append("tag_type", cVar.getTagType()).append("display_type", cVar.getDisplayType());
            if (z) {
                op = EventStat.Op.CLICK;
            } else {
                op = EventStat.Op.IMPR;
            }
            append.op(op).track();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void e(Context context) {
        if (context == null) {
            return;
        }
        EventTrackSafetyUtils.with(context).pageElSn(7616586).op(EventStat.Op.IMPR).track();
    }

    public static void f(Context context) {
        if (context == null) {
            return;
        }
        EventTrackSafetyUtils.with(context).pageElSn(8637955).op(EventStat.Op.IMPR).track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(Context context, String str, String str2, boolean z) {
        EventStat.Op op;
        EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(context).append("page_el_sn", 2575217).append("link", str).append(PayChannel.IconContentVO.TYPE_TEXT, str2);
        if (z) {
            op = EventStat.Op.CLICK;
        } else {
            op = EventStat.Op.IMPR;
        }
        append.op(op).track();
    }
}
