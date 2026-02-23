package com.xunmeng.pinduoduo.address.lbs;

import android.content.Context;
import android.location.Location;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.address.lbs.c.b;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.location_api.f;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private long g = -1;

    /* renamed from: a  reason: collision with root package name */
    public long f6102a = -1;
    public List<Object> b = new ArrayList();
    c c = null;

    public void f() {
        this.c = null;
    }

    public void e(Context context, List<String> list, c cVar, long j, String str) {
        Logger.logI("Pdd.LocationAddressSuggestionModel", "listenForLocationUpdates timeout:" + j + " scene=" + str, "0");
        this.c = cVar;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(BaseFragment.EXTRA_KEY_SCENE, str);
            jSONObject.put("payload", jSONObject2);
        } catch (JSONException e) {
            Logger.e("Pdd.LocationAddressSuggestionModel", e);
        }
        new com.xunmeng.pinduoduo.address.lbs.c.b(f.a.e().o(jSONObject).l(j).m(1000.0d).p(false).E(), str, new com.xunmeng.pinduoduo.address.lbs.location.e("AddressSuggestionModel", str), new b.a() { // from class: com.xunmeng.pinduoduo.address.lbs.b.1
            @Override // com.xunmeng.pinduoduo.address.lbs.c.b.a
            public void d(Location location, boolean z, boolean z2, int i) {
                if (b.this.c == null) {
                    return;
                }
                if (location != null) {
                    b.this.c.a(location.getLatitude(), location.getLongitude());
                } else {
                    b.this.c.b();
                }
            }
        }).f();
    }

    public double[] d() {
        Location f = com.xunmeng.pinduoduo.address.lbs.c.a.b().f();
        return f == null ? new double[]{0.0d, 0.0d} : new double[]{f.getLatitude(), f.getLongitude()};
    }
}
