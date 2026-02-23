package com.xunmeng.pinduoduo.personal_center.f;

import android.content.Context;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.personal_center.entity.IconConfig;
import com.xunmeng.pinduoduo.personal_center.entity.g;
import com.xunmeng.pinduoduo.personal_center.util.p;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends Trackable<g> {

    /* renamed from: a  reason: collision with root package name */
    private Map<String, JSONObject> f19194a;
    private Context b;

    @Override // com.xunmeng.pinduoduo.util.impr.Trackable
    public void track() {
        g gVar;
        String str;
        if (this.b != null && (gVar = (g) this.t) != null) {
            Iterator V = l.V(gVar.m());
            while (V.hasNext()) {
                IconConfig iconConfig = (IconConfig) V.next();
                HashMap hashMap = new HashMap();
                l.I(hashMap, "page_el_sn", iconConfig.page_el_sn);
                if (gVar.f) {
                    str = "1";
                } else {
                    str = "0";
                }
                l.I(hashMap, "from_cache", str);
                p.a(hashMap, iconConfig.trackInfo);
                Map<String, JSONObject> map = this.f19194a;
                if (map != null) {
                    p.b(hashMap, (JSONObject) l.h(map, iconConfig.name));
                }
                EventTrackSafetyUtils.trackEvent(this.b, new EventWrapper(EventStat.Op.IMPR), hashMap);
            }
            List<g.a> h = gVar.h();
            if (h != null) {
                Iterator V2 = l.V(h);
                while (V2.hasNext()) {
                    HashMap hashMap2 = new HashMap();
                    p.a(hashMap2, ((g.a) V2.next()).d);
                    EventTrackSafetyUtils.trackEvent(this.b, new EventWrapper(EventStat.Op.IMPR), hashMap2);
                }
            }
        }
    }

    public b(g gVar, Context context, Map<String, JSONObject> map) {
        super(gVar);
        this.f19194a = new HashMap();
        this.b = context;
        this.f19194a = map;
    }
}
