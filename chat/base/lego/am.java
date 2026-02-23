package com.xunmeng.pinduoduo.chat.base.lego;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class am {
    private final a b;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public LegoView f8997a;
        public Fragment b;
        public Context c;
        public String d;
        public b e;
        public ao f;
        public HashMap<String, Object> g = new HashMap<>();

        public a n(HashMap<String, Object> hashMap) {
            if (hashMap != null) {
                this.g = hashMap;
            }
            return this;
        }

        public am o() {
            return new am(this);
        }

        public a h(LegoView legoView) {
            this.f8997a = legoView;
            return this;
        }

        public a i(Fragment fragment) {
            this.b = fragment;
            return this;
        }

        public a j(Context context) {
            this.c = context;
            return this;
        }

        public a k(String str) {
            this.d = str;
            return this;
        }

        public a l(b bVar) {
            this.e = bVar;
            return this;
        }

        public a m(ao aoVar) {
            this.f = aoVar;
            return this;
        }
    }

    public void a() {
        com.xunmeng.pinduoduo.chat.base.lego.a apply;
        try {
            HashSet hashSet = new HashSet();
            this.b.g.put("registered_functions", hashSet);
            au auVar = new au(this.b.f8997a, this.b.b, this.b.c, this.b.f, this.b.g);
            HashMap<Integer, Integer> c = c(this.b.d);
            if (c == null || c.isEmpty()) {
                c = (HashMap) m.b.a(this.b.e).g(an.f8998a).b();
            }
            if (c != null && !c.isEmpty()) {
                for (Map.Entry<Integer, Integer> entry : c.entrySet()) {
                    com.xunmeng.pinduoduo.arch.foundation.a.c<au, com.xunmeng.pinduoduo.chat.base.lego.a> cVar = this.b.e.m().get(entry.getValue());
                    if (cVar != null && (apply = cVar.apply(auVar)) != null) {
                        if (apply.f8991a != null) {
                            this.b.f8997a.k(entry.getKey().intValue(), apply.f8991a);
                            hashSet.add(entry.getKey());
                        } else if (apply.b != null) {
                            this.b.f8997a.y(entry.getKey().intValue(), apply.b);
                            hashSet.add(entry.getKey());
                        }
                    }
                }
            }
        } catch (Exception e) {
            PLog.logE("CommonLegoWrapper", "function map: " + this.b.d + " register error, " + Log.getStackTraceString(e), "0");
        }
    }

    private am(a aVar) {
        this.b = aVar;
    }

    private HashMap<Integer, Integer> c(String str) {
        if (!TextUtils.isEmpty(str)) {
            String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(str, ",");
            if (k.length > 0) {
                HashMap<Integer, Integer> hashMap = new HashMap<>();
                for (String str2 : k) {
                    String[] k2 = com.xunmeng.pinduoduo.aop_defensor.l.k(str2, "_");
                    com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, Integer.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.a(k2[0])), Integer.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.a(k2[1])));
                }
                return hashMap;
            }
            return null;
        }
        return null;
    }
}
