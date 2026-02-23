package com.xunmeng.pinduoduo.market_ad_common.tracker;

import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.v.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static synchronized void b(final com.xunmeng.pinduoduo.market_ad_common.scheduler.g gVar) {
        synchronized (b.class) {
            if (!com.xunmeng.pinduoduo.market_ad_common.scheduler.i.d()) {
                return;
            }
            com.xunmeng.pinduoduo.market_ad_common.util.e.b(new Runnable(gVar) { // from class: com.xunmeng.pinduoduo.market_ad_common.tracker.d

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.market_ad_common.scheduler.g f18068a;

                @Override // java.lang.Runnable
                public void run() {
                    b.h(this.f18068a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18068a = gVar;
                }
            }, "MRS#saveUnShowV2");
        }
    }

    public static synchronized void c() {
        boolean z;
        synchronized (b.class) {
            if (!com.xunmeng.pinduoduo.market_ad_common.scheduler.i.d()) {
                return;
            }
            long c = com.xunmeng.pinduoduo.market_ad_common.util.c.c();
            long j = g().getLong("track_expired_ts", 0L);
            if (c > j) {
                z = true;
            } else {
                z = false;
            }
            Logger.logI("MRS.ClintTrackerV2", "tryUploadRecords: " + z + ", " + (j - c), "0");
            if (z) {
                g().putLong("track_expired_ts", c + j()).apply();
                com.xunmeng.pinduoduo.market_ad_common.util.e.b(e.f18069a, "MRS#trackV2");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(String str, int i, int i2) {
        String str2 = com.xunmeng.pinduoduo.market_ad_common.network.a.a() + System.currentTimeMillis();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("res_id", com.pushsdk.a.d);
            jSONObject.put("biz_type", com.pushsdk.a.d);
            jSONObject.put("ipr_res_type", str);
            jSONObject.put("request_id", com.pushsdk.a.d);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(i);
            jSONObject.put("code_list", jSONArray);
            JSONObject a2 = com.xunmeng.pinduoduo.market_ad_common.util.c.a(g().b("unshow_record"));
            a2.put(str2, jSONObject);
            g().putString("unshow_record", a2.toString()).apply();
            Logger.logW("MRS.ClintTrackerV2", "trackUnshow updated: " + jSONObject + ", occ=" + i2, "0");
            c();
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            Logger.e("MRS.ClintTrackerV2", "trackUnshow error ", e);
        }
    }

    private static com.xunmeng.pinduoduo.mmkv.a g() {
        return new MMKVCompat.a(MMKVModuleSource.CS, "lifecycle_clint_tracker_v2").e().a(MMKVCompat.ProcessMode.multiProcess).f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void h(com.xunmeng.pinduoduo.market_ad_common.scheduler.g gVar) {
        synchronized (b.class) {
            String h = gVar.h();
            if (TextUtils.isEmpty(h)) {
                return;
            }
            Logger.logW("MRS.ClintTrackerV2", "saveUnShowRecord: " + gVar, "0");
            try {
                JSONObject a2 = com.xunmeng.pinduoduo.market_ad_common.util.c.a(g().b("unshow_record"));
                JSONObject optJSONObject = a2.optJSONObject(h);
                JSONArray jSONArray = new JSONArray();
                if (optJSONObject == null) {
                    optJSONObject = new JSONObject();
                    optJSONObject.put("res_id", gVar.h());
                    optJSONObject.put("biz_type", gVar.j());
                    optJSONObject.put("ipr_res_type", gVar.l());
                    optJSONObject.put("request_id", gVar.n());
                    jSONArray.put(gVar.a());
                } else {
                    JSONArray optJSONArray = optJSONObject.optJSONArray("code_list");
                    if (optJSONArray != null) {
                        jSONArray = optJSONArray;
                    }
                    jSONArray.put(gVar.a());
                }
                optJSONObject.put("code_list", jSONArray);
                Logger.logI("MRS.ClintTrackerV2", "saveUnShowRecord updated: " + optJSONObject, "0");
                a2.put(h, optJSONObject);
                g().putString("unshow_record", a2.toString()).apply();
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                Logger.e("MRS.ClintTrackerV2", "saveUnShowRecord error ", e);
            }
            c();
        }
    }

    private static int j() {
        int b = com.xunmeng.pinduoduo.market_ad_common.util.b.b("ab_mrs_clint_track_v2_cold_ts_6060", 7020);
        if (com.aimi.android.common.build.a.f883a) {
            b = 15;
        }
        Logger.logI("MRS.ClintTrackerV2", "getTrackColdTs: " + b, "0");
        return b * 1000;
    }

    private static void k(JSONObject jSONObject, JSONArray jSONArray) throws JSONException {
        boolean z;
        int b;
        if (jSONArray != null && jSONArray.length() != 0) {
            HashMap hashMap = new HashMap();
            int optInt = jSONArray.optInt(jSONArray.length() - 1);
            int i = 0;
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String valueOf = String.valueOf(jSONArray.optInt(i2));
                Integer num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, valueOf);
                if (num != null && p.b(num) != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    b = 1;
                } else {
                    b = p.b(num) + 1;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, valueOf, Integer.valueOf(b));
            }
            StringBuilder sb = new StringBuilder();
            for (Map.Entry entry : hashMap.entrySet()) {
                String str = ((String) entry.getKey()) + ":" + entry.getValue();
                if (i == 0) {
                    sb.append(str);
                } else {
                    sb.append("&");
                    sb.append(str);
                }
                i++;
            }
            jSONObject.put("last_code", String.valueOf(optInt));
            jSONObject.put("mrs_code", sb.toString());
        }
    }

    private static void l(JSONObject jSONObject) throws JSONException {
        Logger.logI("MRS.ClintTrackerV2", "track unshow code v2: " + jSONObject, "0");
        new a.C0925a().b("channel_a").c("ipr_rsn").d("res_id", jSONObject.optString("res_id")).d("biz_type", jSONObject.optString("biz_type")).d("ipr_res_type", jSONObject.optString("ipr_res_type")).d("request_id", jSONObject.optString("request_id")).d("mrs_code", jSONObject.optString("mrs_code")).d("last_code", jSONObject.optString("last_code")).f();
    }

    public static void a(final String str, final int i, Map<String, String> map, final int i2) {
        if (!com.xunmeng.pinduoduo.market_ad_common.scheduler.i.d()) {
            return;
        }
        com.xunmeng.pinduoduo.market_ad_common.util.e.b(new Runnable(str, i, i2) { // from class: com.xunmeng.pinduoduo.market_ad_common.tracker.c

            /* renamed from: a  reason: collision with root package name */
            private final String f18067a;
            private final int b;
            private final int c;

            @Override // java.lang.Runnable
            public void run() {
                b.e(this.f18067a, this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18067a = str;
                this.b = i;
                this.c = i2;
            }
        }, "MRS#trackUnshowV2");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i() {
        JSONObject a2 = com.xunmeng.pinduoduo.market_ad_common.util.c.a(g().b("unshow_record"));
        Iterator<String> keys = a2.keys();
        ArrayList arrayList = new ArrayList();
        while (keys.hasNext()) {
            String next = keys.next();
            JSONObject optJSONObject = a2.optJSONObject(next);
            if (optJSONObject != null) {
                try {
                    k(optJSONObject, optJSONObject.optJSONArray("code_list"));
                    l(optJSONObject);
                    arrayList.add(next);
                } catch (Exception e) {
                    Logger.e("MRS.ClintTrackerV2", "doTrackUnShowRecords error", e);
                }
            }
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
        while (V.hasNext()) {
            a2.remove((String) V.next());
        }
        g().putString("unshow_record", a2.toString()).apply();
        g().putLong("track_expired_ts", com.xunmeng.pinduoduo.market_ad_common.util.c.c() + j()).apply();
        Logger.logI("MRS.ClintTrackerV2", "doTrackUnShowRecords track after records: " + a2 + ", tracked: " + arrayList, "0");
    }
}
