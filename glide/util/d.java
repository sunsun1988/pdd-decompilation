package com.xunmeng.pinduoduo.glide.util;

import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    public static String a(String str) {
        if (!l.R("internet", str) && !l.R("component", str)) {
            if (!l.R("result", str) && !l.R(Consts.PAGE_SOURCE, str)) {
                if (!l.R("active", str) && !l.R("extra_lru", str) && !l.R("lru", str)) {
                    if (l.R("local", str)) {
                        return "local";
                    }
                    if (l.R("illegality", str)) {
                        return "illegality";
                    }
                    return "empty";
                }
                return "memory";
            }
            return "disk";
        }
        return "network";
    }
}
