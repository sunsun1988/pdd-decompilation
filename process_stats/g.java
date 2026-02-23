package com.xunmeng.pinduoduo.process_stats;

import android.os.DeadObjectException;
import android.os.Debug;
import android.os.IBinder;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.process_stats.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public final String f19580a;
    public a b;

    public boolean c(IBinder iBinder) {
        try {
            iBinder.linkToDeath(new IBinder.DeathRecipient(iBinder) { // from class: com.xunmeng.pinduoduo.process_stats.g.1

                /* renamed from: a  reason: collision with root package name */
                final IBinder f19581a;
                final /* synthetic */ IBinder b;

                {
                    this.b = iBinder;
                    this.f19581a = iBinder;
                }

                @Override // android.os.IBinder.DeathRecipient
                public void binderDied() {
                    g.this.b = null;
                    Logger.logI("PowerIpc.Proxy", g.this.f19580a + " binder die!", "0");
                    try {
                        this.f19581a.unlinkToDeath(this, 0);
                    } catch (Exception e) {
                        Logger.e("PowerIpc.Proxy", e);
                    }
                }
            }, 0);
            this.b = a.AbstractBinderC0795a.c(iBinder);
            return true;
        } catch (Exception e) {
            Logger.e("PowerIpc.Proxy", this.f19580a + " binder disconnect failed !", e);
            return false;
        }
    }

    public List<TaskRecord> i() {
        try {
            if (d()) {
                String a2 = this.b.a(3);
                if (TextUtils.isEmpty(a2)) {
                    return null;
                }
                JSONArray jSONArray = new JSONArray(a2);
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    TaskRecord fromJson = TaskRecord.fromJson(jSONArray.getJSONObject(i));
                    if (fromJson != null) {
                        arrayList.add(fromJson);
                    }
                }
                return arrayList;
            }
        } catch (Exception e) {
            q(e);
            Logger.e("PowerIpc.Proxy", this.f19580a + ", failed to get task stats!", e);
        }
        return null;
    }

    public Map<String, String> o() {
        try {
            if (d()) {
                String a2 = this.b.a(9);
                if (TextUtils.isEmpty(a2)) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject(a2);
                Iterator<String> keys = jSONObject.keys();
                HashMap hashMap = new HashMap();
                while (keys.hasNext()) {
                    String valueOf = String.valueOf(keys.next());
                    hashMap.put(valueOf, jSONObject.optString(valueOf, com.pushsdk.a.d));
                }
                return hashMap;
            }
        } catch (Exception e) {
            q(e);
            Logger.e("PowerIpc.Proxy", this.f19580a + ", failed to get cur page!", e);
        }
        return null;
    }

    private void q(Exception exc) {
        if (exc instanceof DeadObjectException) {
            this.b = null;
        }
    }

    public boolean d() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    public long e() {
        try {
            if (d()) {
                String a2 = this.b.a(1);
                if (TextUtils.isEmpty(a2)) {
                    return 0L;
                }
                return Long.parseLong(a2);
            }
            return 0L;
        } catch (Exception e) {
            q(e);
            Logger.e("PowerIpc.Proxy", this.f19580a + ", failed to get ProcCpuTime!", e);
            return 0L;
        }
    }

    public List<long[]> f() {
        ArrayList arrayList = new ArrayList();
        try {
            if (d()) {
                String a2 = this.b.a(11);
                if (!TextUtils.isEmpty(a2)) {
                    return JSONFormatUtils.fromJson2List(a2, long[].class);
                }
                return arrayList;
            }
            return arrayList;
        } catch (Exception e) {
            q(e);
            Logger.e("PowerIpc.Proxy", this.f19580a + ", failed to get CpuClusterSteps!", e);
            return arrayList;
        }
    }

    public boolean g() {
        if (!TextUtils.equals(com.aimi.android.common.build.a.b, this.f19580a)) {
            return false;
        }
        try {
            if (!d()) {
                return false;
            }
            String a2 = this.b.a(2);
            if (TextUtils.isEmpty(a2)) {
                return false;
            }
            return Boolean.parseBoolean(a2);
        } catch (Exception e) {
            q(e);
            Logger.e("PowerIpc.Proxy", this.f19580a + ", failed to get live state!", e);
            return false;
        }
    }

    public boolean h() {
        if (!TextUtils.equals(com.aimi.android.common.build.a.b, this.f19580a)) {
            return false;
        }
        try {
            if (!d()) {
                return false;
            }
            String a2 = this.b.a(10);
            if (TextUtils.isEmpty(a2)) {
                return false;
            }
            return Boolean.parseBoolean(a2);
        } catch (Exception e) {
            q(e);
            Logger.e("PowerIpc.Proxy", this.f19580a + ", failed to get live state!", e);
            return false;
        }
    }

    public g(String str) {
        this.f19580a = str;
    }

    public void j() {
        try {
            if (d()) {
                this.b.a(7);
            }
        } catch (Exception e) {
            q(e);
            Logger.e("PowerIpc.Proxy", this.f19580a + ", failed to start stats tasks!", e);
        }
    }

    public void k() {
        try {
            if (d()) {
                this.b.a(8);
            }
        } catch (Exception e) {
            q(e);
            Logger.e("PowerIpc.Proxy", this.f19580a + ", failed to stop stats tasks!", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean l() {
        try {
            if (d()) {
                String a2 = this.b.a(4);
                if (!TextUtils.isEmpty(a2)) {
                    return Boolean.parseBoolean(a2);
                }
                return false;
            }
            return false;
        } catch (Exception e) {
            q(e);
            Logger.e("PowerIpc.Proxy", this.f19580a + ", failed to dump java memory!", e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Debug.MemoryInfo m() {
        try {
            if (d()) {
                return this.b.b();
            }
            return null;
        } catch (Exception e) {
            q(e);
            Logger.e("PowerIpc.Proxy", this.f19580a + ", failed to get memory info!", e);
            return null;
        }
    }

    public String n() {
        try {
            if (d()) {
                return this.b.a(5);
            }
            return null;
        } catch (Exception e) {
            q(e);
            Logger.e("PowerIpc.Proxy", this.f19580a + ", failed to dump recent pages!", e);
            return null;
        }
    }

    public Map<String, Long> p() {
        long longValue;
        if (!d()) {
            return null;
        }
        try {
            String a2 = this.b.a(6);
            if (TextUtils.isEmpty(a2)) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(a2);
            HashMap hashMap = new HashMap();
            for (int i = 0; i < jSONArray.length(); i++) {
                com.xunmeng.pinduoduo.process_stats.a.a c = com.xunmeng.pinduoduo.process_stats.a.a.c(jSONArray.getJSONObject(i));
                if (c != null) {
                    Long l = (Long) l.h(hashMap, c.f19576a);
                    String str = c.f19576a;
                    if (l == null) {
                        longValue = c.b;
                    } else {
                        longValue = c.b + l.longValue();
                    }
                    hashMap.put(str, Long.valueOf(longValue));
                }
            }
            return hashMap;
        } catch (Exception e) {
            q(e);
            Logger.e("PowerIpc.Proxy", this.f19580a + ", failed to get page cpu time!", e);
            return null;
        }
    }
}
