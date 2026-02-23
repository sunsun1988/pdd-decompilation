package com.xunmeng.pinduoduo.timeline.b;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class av {
    public static void a(List<MomentModuleData> list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            MomentModuleData momentModuleData = (MomentModuleData) V.next();
            boolean al = ap.al();
            Object obj = com.pushsdk.a.d;
            if (al) {
                if (momentModuleData == null || !com.xunmeng.pinduoduo.timeline.d.c.a(momentModuleData.getType())) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("removeInvalidModules iterator = ");
                    if (momentModuleData != null) {
                        obj = Integer.valueOf(momentModuleData.getType());
                    }
                    sb.append(obj);
                    PLog.logI("MomentsValidUtils", sb.toString(), "0");
                    V.remove();
                }
            } else if (momentModuleData == null || momentModuleData.getType() <= 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("removeInvalidModules iterator = ");
                if (momentModuleData != null) {
                    obj = Integer.valueOf(momentModuleData.getType());
                }
                sb2.append(obj);
                PLog.logI("MomentsValidUtils", sb2.toString(), "0");
                V.remove();
            }
        }
    }

    public static void b(List<Moment> list) {
        Object obj;
        if (!ap.al()) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Moment moment = (Moment) V.next();
            if (moment == null || !com.xunmeng.pinduoduo.timeline.d.a.a(moment.getType())) {
                StringBuilder sb = new StringBuilder();
                sb.append("removeUnknownMoments iterator = ");
                if (moment != null) {
                    obj = Integer.valueOf(moment.getType());
                } else {
                    obj = com.pushsdk.a.d;
                }
                sb.append(obj);
                PLog.logI("MomentsValidUtils", sb.toString(), "0");
                V.remove();
            }
        }
    }

    public static void c(List<Moment> list) {
        Object obj;
        if (!ap.al()) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Moment moment = (Moment) V.next();
            if (moment == null || com.xunmeng.pinduoduo.timeline.d.a.c(moment.getType())) {
                StringBuilder sb = new StringBuilder();
                sb.append("removeInValidMoments iterator = ");
                if (moment != null) {
                    obj = Integer.valueOf(moment.getType());
                } else {
                    obj = com.pushsdk.a.d;
                }
                sb.append(obj);
                PLog.logI("MomentsValidUtils", sb.toString(), "0");
                V.remove();
            }
        }
    }
}
