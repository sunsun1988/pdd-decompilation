package com.xunmeng.pinduoduo.arch.vita.client.pushpull;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8446a;
    protected com.xunmeng.pinduoduo.arch.vita.p.a b = com.xunmeng.pinduoduo.arch.vita.b.a.b().b("push_pull_comp_meta_mmkv", true, null);
    private final com.xunmeng.pinduoduo.arch.vita.fs.c.e f;
    private final long g;
    private h h;

    private boolean i(String str, long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Long(j)}, this, f8446a, false, 4340);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        boolean e = this.f.e(str, j);
        if (e) {
            this.b.putBoolean("is_updating", true);
        } else {
            com.xunmeng.pinduoduo.arch.vita.b.a.e().e("v3TryLockFailed");
        }
        return e;
    }

    private void j(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f8446a, false, 4344).f1422a) {
            return;
        }
        this.b.putBoolean("is_updating", false);
        this.f.g(str);
    }

    public void c(PullResp pullResp) {
        Map<String, V3RespCompInfo> g;
        if (com.android.efix.d.c(new Object[]{pullResp}, this, f8446a, false, 4322).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072t4\u0005\u0007%s", "0", Integer.valueOf(pullResp.getUserSeq()));
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(pullResp.getLatest());
        while (V.hasNext()) {
            V3RespCompInfo v3RespCompInfo = (V3RespCompInfo) V.next();
            V3RemoteComponentInfo buildGrayCompInfo = v3RespCompInfo.buildGrayCompInfo();
            V3RemoteComponentInfo buildReleaseCompInfo = v3RespCompInfo.buildReleaseCompInfo();
            if (buildGrayCompInfo != null) {
                arrayList.add(buildGrayCompInfo);
            }
            if (buildReleaseCompInfo != null) {
                arrayList.add(buildReleaseCompInfo);
            }
        }
        if (!i("rebuild", 5000L)) {
            return;
        }
        long userSeq = pullResp.getUserSeq();
        h hVar = this.h;
        if (hVar == null) {
            g = new HashMap<>();
        } else {
            g = hVar.g();
        }
        Map<String, V3RespCompInfo> map = g;
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(pullResp.getLatest());
        while (V2.hasNext()) {
            V3RespCompInfo v3RespCompInfo2 = (V3RespCompInfo) V2.next();
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, v3RespCompInfo2.compId, v3RespCompInfo2);
            this.b.putString(v3RespCompInfo2.compId, JSONFormatUtils.toJson(v3RespCompInfo2));
        }
        List<String> abandonList = pullResp.getAbandonList();
        long currentTimeMillis = System.currentTimeMillis();
        this.b.putString("comp_info_list", Arrays.toString(map.keySet().toArray()));
        this.b.putLong("user_seq", userSeq);
        this.b.putString("abandon_list", Arrays.toString(pullResp.getAbandonList().toArray()));
        this.b.putLong("last_pull_time", currentTimeMillis);
        this.h = new h(abandonList, map, currentTimeMillis, userSeq);
        j("rebuild");
        com.xunmeng.pinduoduo.arch.vita.client.pushpull.b.f.a(arrayList);
    }

    public void d(PushResp pushResp) {
        if (com.android.efix.d.c(new Object[]{pushResp}, this, f8446a, false, 4332).f1422a) {
            return;
        }
        if (this.h == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072ts", "0");
        } else if (!i("update", 5000L)) {
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072tt\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(this.h.f()), Integer.valueOf(pushResp.getUserSeq()));
            if (this.h.f() + 1 == pushResp.getUserSeq()) {
                long userSeq = pushResp.getUserSeq();
                Map<String, V3RespCompInfo> g = this.h.g();
                List<String> a2 = this.h.a();
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(pushResp.getLatest());
                while (V.hasNext()) {
                    V3RemoteComponentInfo v3RemoteComponentInfo = (V3RemoteComponentInfo) V.next();
                    V3RespCompInfo v3RespCompInfo = (V3RespCompInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(g, v3RemoteComponentInfo.uniqueName);
                    if (v3RemoteComponentInfo.operation == 1) {
                        if (v3RespCompInfo == null) {
                            v3RespCompInfo = new V3RespCompInfo(v3RemoteComponentInfo);
                            com.xunmeng.pinduoduo.aop_defensor.l.I(g, v3RemoteComponentInfo.uniqueName, v3RespCompInfo);
                        } else {
                            v3RespCompInfo.updateRemoteInfo(v3RemoteComponentInfo);
                        }
                        this.b.putString(v3RemoteComponentInfo.uniqueName, JSONFormatUtils.toJson(v3RespCompInfo));
                    } else if (v3RemoteComponentInfo.operation == 2) {
                        if (!a2.contains(v3RemoteComponentInfo.uniqueName)) {
                            a2.add(v3RemoteComponentInfo.uniqueName);
                        }
                        if (v3RespCompInfo != null) {
                            this.b.remove(v3RemoteComponentInfo.uniqueName);
                            g.remove(v3RemoteComponentInfo.uniqueName);
                        }
                    }
                }
                this.b.putString("comp_info_list", Arrays.toString(g.keySet().toArray()));
                this.b.putLong("user_seq", userSeq);
                this.h = new h(a2, g, this.h.e(), userSeq);
                com.xunmeng.pinduoduo.arch.vita.client.pushpull.b.f.a(pushResp.getLatest());
                com.xunmeng.pinduoduo.arch.vita.client.pushpull.b.e.b(this.h.f(), pushResp);
                com.xunmeng.pinduoduo.arch.vita.client.pushpull.b.d.b(pushResp.getLatest());
            }
            j("update");
        }
    }

    public e() {
        com.xunmeng.pinduoduo.arch.vita.fs.c.e a2 = com.xunmeng.pinduoduo.arch.vita.fs.c.e.a(new File(com.xunmeng.pinduoduo.arch.vita.b.a.A(), "comp_meta_info_v3.vlock"));
        this.f = a2;
        this.g = 5000L;
        if (!a2.c("create", 5000L)) {
            com.xunmeng.pinduoduo.arch.vita.b.a.e().e("v3ReadLockFailed");
            return;
        }
        boolean z = this.b.getBoolean("is_updating", true);
        long j = this.b.getLong("user_seq", 0L);
        if (!z && 0 != j) {
            long j2 = this.b.getLong("last_pull_time", -1L);
            List fromJson2List = JSONFormatUtils.fromJson2List(this.b.a("abandon_list"), String.class);
            List fromJson2List2 = JSONFormatUtils.fromJson2List(this.b.a("comp_info_list"), String.class);
            HashMap hashMap = new HashMap();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(fromJson2List2);
            while (V.hasNext()) {
                String str = (String) V.next();
                V3RespCompInfo v3RespCompInfo = (V3RespCompInfo) JSONFormatUtils.fromJson(this.b.a(str), V3RespCompInfo.class);
                if (v3RespCompInfo != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, str, v3RespCompInfo);
                }
            }
            this.h = new h(fromJson2List, hashMap, j2, j);
        } else {
            this.b.clear();
        }
        this.f.d("create");
    }

    public h e() {
        return this.h;
    }
}
