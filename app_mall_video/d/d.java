package com.xunmeng.pinduoduo.app_mall_video.d;

import android.content.Context;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    public static void a(Context context, int i, String str, Map<String, String> map) {
        String str2;
        int i2 = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        i2 = -1;
                        str2 = com.pushsdk.a.d;
                    } else {
                        str2 = "video_end";
                        i2 = 2;
                    }
                } else {
                    str2 = "video_resume";
                }
            } else {
                str2 = "video_pause";
                i2 = 1;
            }
        } else {
            str2 = "video_start";
        }
        NewEventTrackerUtils.with(context).op(EventStat.Op.EVENT).append("scene_id", str).subOp(str2).pageElSn(4251116).append(map).append("play_event", i2).track();
    }

    public static Map<String, String> b(int i, int i2, Map<String, String> map) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "play_time", String.valueOf(i));
        l.I(hashMap, "video_time", String.valueOf(i2));
        if (map != null) {
            hashMap.putAll(map);
        }
        return hashMap;
    }
}
