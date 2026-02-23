package com.xunmeng.pinduoduo.image_search.g;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    public static void b(Context context, String str, String str2) {
        a(context, false, str, str2);
    }

    public static void a(Context context, boolean z, String str, String str2) {
        String str3;
        String str4;
        if (context == null) {
            return;
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            IEventTrack.Builder subOp = ITracker.event().with(context).op(IEventTrack.Op.EVENT).subOp("qr_scan_result");
            String str5 = null;
            if (str != null) {
                str3 = com.xunmeng.pinduoduo.basekit.commonutil.a.a(str.getBytes());
            } else {
                str3 = null;
            }
            IEventTrack.Builder appendSafely = subOp.appendSafely("qr_raw_content", str3);
            if (str2 != null) {
                str5 = com.xunmeng.pinduoduo.basekit.commonutil.a.a(str2.getBytes());
            }
            IEventTrack.Builder appendSafely2 = appendSafely.appendSafely("qr_parsed_content", str5);
            if (!z) {
                str4 = "0";
            } else {
                str4 = "1";
            }
            appendSafely2.appendSafely("scan_mode", str4).appendSafely("scan_scene", "0").track();
        } catch (Exception e) {
            Logger.e("QrResultEventUtils", e);
        }
    }
}
