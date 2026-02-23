package com.xunmeng.pinduoduo.chat.chatBiz.conversation.d;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i extends Trackable<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e> {
    private com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e o;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject e(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject g(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject j(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject m(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String n(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    private Map<String, String> p(String str) {
        try {
            final HashMap hashMap = new HashMap();
            m.a.a(str).g(q.f10315a).g(r.f10316a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(hashMap) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.d.s

                /* renamed from: a  reason: collision with root package name */
                private final Map f10317a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    i.b(this.f10317a, (Set) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10317a = hashMap;
                }
            });
            return hashMap;
        } catch (Exception e) {
            PLog.e("LegoHeadBannerTrackable", "getStringAsMap error: ", e);
            return null;
        }
    }

    public void a(BaseFragment baseFragment) {
        Map<String, String> p;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072VT", "0");
        if (baseFragment == null) {
            return;
        }
        String str = (String) m.a.a(this.o).g(j.f10308a).g(k.f10309a).c(com.pushsdk.a.d);
        if (!TextUtils.isEmpty(str)) {
            JsonObject jsonObject = (JsonObject) m.a.a(str).g(ac.f10301a).g(ad.f10302a).g(ae.f10303a).b();
            if (!TextUtils.isEmpty((String) m.a.a(str).g(v.f10320a).g(y.f10323a).g(z.f10324a).g(aa.f10299a).g(ab.f10300a).b()) && (p = p((String) m.a.a(jsonObject).g(l.f10310a).g(m.f10311a).b())) != null && p.containsKey("page_el_sn")) {
                EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(baseFragment);
                with.append("banner_key", (String) m.a.a(str).g(n.f10312a).g(o.f10313a).g(p.f10314a).c(com.pushsdk.a.d));
                with.append(p);
                with.impr().track();
                com.xunmeng.pinduoduo.chat.api.foundation.t.c(1);
            }
        }
    }

    public i(com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e eVar) {
        super(eVar);
        this.o = eVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b(final Map map, Set set) {
        if (!com.xunmeng.pinduoduo.chat.base.c.b.b(set)) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                final Map.Entry entry = (Map.Entry) it.next();
                m.a.a(entry).g(t.f10318a).g(u.f10319a).g(w.f10321a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(map, entry) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.d.x

                    /* renamed from: a  reason: collision with root package name */
                    private final Map f10322a;
                    private final Map.Entry b;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(this.f10322a, (String) this.b.getKey(), (String) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10322a = map;
                        this.b = entry;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonElement d(JsonElement jsonElement) {
        if (jsonElement.isJsonPrimitive()) {
            return jsonElement;
        }
        return null;
    }
}
