package com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean;

import android.util.Pair;
import com.xunmeng.pdd_av_foundation.pddlivescene.model.GestureAction;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f10144a;
    public long b;
    public long c;
    public long d;
    public Map<String, a> e = new ConcurrentHashMap();
    public AtomicInteger f = new AtomicInteger();

    public Map<String, Long> g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f10144a, false, 21319);
        if (c.f1422a) {
            return (Map) c.b;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Pair[] pairArr = {Pair.create("create", Long.valueOf(this.b)), Pair.create(GestureAction.ACTION_START, Long.valueOf(this.c)), Pair.create(GestureAction.ACTION_END, Long.valueOf(this.d))};
        int i = 0;
        while (i < 2) {
            int i2 = i + 1;
            long j = 0;
            if (p.c((Long) pairArr[i2].second) > p.c((Long) pairArr[i].second) && p.c((Long) pairArr[i].second) > 0) {
                j = p.c((Long) pairArr[i2].second) - p.c((Long) pairArr[i].second);
            }
            l.I(linkedHashMap, com.xunmeng.pinduoduo.aop_defensor.h.h("%s-%s", pairArr[i].first, pairArr[i2].first), Long.valueOf(j));
            i = i2;
        }
        return linkedHashMap;
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f10145a;
        public final String b;
        public long c = 0;
        public long d = 0;
        public long e = 0;
        public long f = 0;
        public long g = 0;
        public long h = 0;

        public Map<String, Long> i(long j) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{new Long(j)}, this, f10145a, false, 21318);
            if (c.f1422a) {
                return (Map) c.b;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Pair[] pairArr = {Pair.create(GestureAction.ACTION_START, Long.valueOf(j)), Pair.create("load", Long.valueOf(this.c)), Pair.create("sqlEnd", Long.valueOf(this.d)), Pair.create("loadEnd", Long.valueOf(this.e)), Pair.create("ui", Long.valueOf(this.f)), Pair.create("uiEnd", Long.valueOf(this.g))};
            int i = 0;
            while (i < 5) {
                int i2 = i + 1;
                long j2 = 0;
                if (p.c((Long) pairArr[i2].second) > p.c((Long) pairArr[i].second) && p.c((Long) pairArr[i].second) > 0) {
                    j2 = p.c((Long) pairArr[i2].second) - p.c((Long) pairArr[i].second);
                }
                l.I(linkedHashMap, com.xunmeng.pinduoduo.aop_defensor.h.h("%s-%s", pairArr[i].first, pairArr[i2].first), Long.valueOf(j2));
                i = i2;
            }
            l.I(linkedHashMap, "sqlSize", Long.valueOf(this.h));
            return linkedHashMap;
        }

        public a(String str) {
            this.b = str;
        }
    }
}
