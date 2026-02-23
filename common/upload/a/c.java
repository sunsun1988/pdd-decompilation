package com.xunmeng.pinduoduo.common.upload.a;

import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.basiccomponent.titan.api.TitanApiRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.upload.b.g;
import com.xunmeng.pinduoduo.common.upload.constants.UploadFileConstant;
import com.xunmeng.pinduoduo.common.upload.entity.a;
import com.xunmeng.pinduoduo.common.upload.entity.d;
import com.xunmeng.pinduoduo.common.upload.entity.j;
import com.xunmeng.pinduoduo.common.upload.entity.k;
import com.xunmeng.pinduoduo.common.upload.entity.l;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.common.upload.task.f;
import com.xunmeng.pinduoduo.pdddiinterface.network.a.a;
import com.xunmeng.pinduoduo.pdddiinterface.network.a.a.a;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private int j;
    private final Object k = new Object();
    private final Object l = new Object();
    private final Object m = new Object();
    private boolean n = false;
    private int o = 0;
    private long p = 0;
    private AtomicLong q = new AtomicLong(0);
    private k r;
    private d s;
    private FileInputStream t;
    private UploadFileConstant.UploadTaskType u;
    private l v;

    public boolean d(boolean z, k kVar) {
        if (z && !this.n) {
            synchronized (this.k) {
                if (!this.n) {
                    this.n = z;
                    this.r = kVar;
                    return z;
                }
            }
        }
        return false;
    }

    public long a(long j) {
        return this.q.addAndGet(j);
    }

    public void b(long j, d dVar, UploadFileConstant.UploadTaskType uploadTaskType) {
        synchronized (this.l) {
            long j2 = this.p + j;
            this.p = j2;
            Logger.logD(com.pushsdk.a.d, "\u0005\u00073cR\u0005\u0007%d", "0", Long.valueOf(j2));
            if (uploadTaskType == UploadFileConstant.UploadTaskType.VIDEO_PIPELINE_UPLOAD) {
                f.D().p(this.p, dVar);
            } else {
                com.xunmeng.pinduoduo.common.upload.task.d.D().q(this.p, dVar.be(), dVar, false);
            }
        }
    }

    public int f() {
        int i = this.o + 1;
        this.o = i;
        return i;
    }

    public Pair<Integer, k> g(Map<Integer, Long> map) {
        byte[] bArr;
        j g;
        int i;
        String jVar;
        synchronized (this.m) {
            byte[] bArr2 = null;
            if (this.s.ci()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073cZ", "0");
                return new Pair<>(0, null);
            } else if (this.n) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073d0", "0");
                return new Pair<>(0, null);
            } else {
                int co = this.s.co();
                l lVar = this.v;
                if (lVar != null) {
                    i = lVar.c();
                    byte[] a2 = this.v.a();
                    if (this.v.c() == 1 && this.v.e()) {
                        this.s.cm(true);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073dq", "0");
                    }
                    this.s.ck().addAndGet(1);
                    if (this.v.d() && this.v.e()) {
                        this.s.cj(true);
                    }
                    j g2 = new j.a().d(this.v.c()).f(this.v.b()).e(this.v.f()).g();
                    if (this.v.e()) {
                        this.v = null;
                    }
                    bArr = a2;
                    g = g2;
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073dr", "0");
                    g cg = this.s.cg();
                    if (cg == null) {
                        Logger.logI("galerie.upload.ParallelUploadManager", "Video Pipeline No Producer", "0");
                        k p = k.a.h().i(20).j("Video Pipeline No Producer").p();
                        this.s.al();
                        return new Pair<>(0, p);
                    }
                    com.xunmeng.pinduoduo.common.upload.entity.f b = cg.b();
                    if (b != null) {
                        bArr2 = b.a();
                    }
                    if (b != null && bArr2 != null) {
                        JSONObject b2 = b.b();
                        int cn = this.s.cn();
                        this.s.ck().addAndGet(1);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073dz", "0");
                        int length = bArr2.length;
                        if (length > this.j && a.o().G()) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073dB\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(cn), Integer.valueOf(length));
                            l m = new l.a().k(this.j).g(bArr2).j(b.c()).i(cn).h(co).l(b2).m();
                            this.v = m;
                            byte[] a3 = m.a();
                            j g3 = new j.a().d(this.v.c()).f(this.v.b()).e(this.v.f()).g();
                            a.C0601a ae = this.s.ae();
                            if (ae != null) {
                                ae.g++;
                            }
                            g = g3;
                            bArr = a3;
                            i = cn;
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073dA\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(cn), Integer.valueOf(length));
                        if (cn == 1) {
                            this.s.cm(true);
                        }
                        if (b.c()) {
                            this.s.cj(true);
                        }
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(co);
                        bArr = bArr2;
                        g = new j.a().d(cn).f(jSONArray.toString()).e(b2).g();
                        i = cn;
                    }
                    Logger.logI("galerie.upload.ParallelUploadManager", "Video Pipeline No Entity", "0");
                    k p2 = k.a.h().i(20).j("Video Pipeline No Entity").p();
                    this.s.al();
                    return new Pair<>(0, p2);
                }
                if (bArr == null) {
                    Logger.logI("galerie.upload.ParallelUploadManager", "Video Pipeline Byte Empty", "0");
                    k p3 = k.a.h().i(28).j("Video Pipeline Byte Empty").p();
                    this.s.al();
                    return new Pair<>(0, p3);
                }
                int length2 = bArr.length;
                Object[] objArr = new Object[4];
                objArr[0] = Integer.valueOf(co);
                objArr[1] = Integer.valueOf(i);
                objArr[2] = Integer.valueOf(length2);
                if (g == null) {
                    jVar = com.pushsdk.a.d;
                } else {
                    jVar = g.toString();
                }
                objArr[3] = jVar;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073dX\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d\u0005\u0007%s", "0", objArr);
                a.C0601a ae2 = this.s.ae();
                if (ae2 != null) {
                    ae2.h++;
                }
                String bl = this.s.bl();
                d dVar = this.s;
                byte[] bArr3 = bArr;
                Pair<Boolean, k> i2 = i(bArr, null, bl, co, dVar, dVar.bU(), this.u, map, g, length2);
                while (!p.g((Boolean) i2.first)) {
                    if (this.s.aX() < this.s.aW() && !this.s.am() && !this.n) {
                        int aS = this.s.aS();
                        this.s.aT(co);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073e2\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(co), Integer.valueOf(aS));
                        String bl2 = this.s.bl();
                        d dVar2 = this.s;
                        i2 = i(bArr3, null, bl2, co, dVar2, dVar2.bU(), this.u, map, g, length2);
                    } else {
                        return new Pair<>(0, (k) i2.second);
                    }
                }
                return new Pair<>(Integer.valueOf(bArr3.length), k.f13834a);
            }
        }
    }

    public Pair<Integer, k> h(Map<Integer, Long> map) {
        int i;
        byte[] bArr;
        int i2;
        int be;
        byte[] bArr2 = new byte[0];
        synchronized (this.m) {
            int f = f();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073eq\u0005\u0007%s", "0", Integer.valueOf(f));
            com.xunmeng.pinduoduo.pdddiinterface.network.a.a.a aVar = null;
            if (f > this.s.bU()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073er", "0");
                return new Pair<>(0, null);
            } else if (this.n) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073es", "0");
                return new Pair<>(0, null);
            } else {
                if (a.o().I() && p.c(this.s.bj()) <= 0) {
                    if (f != this.s.bU()) {
                        be = this.j;
                    } else {
                        be = (int) (this.s.be() - ((f - 1) * this.j));
                    }
                    aVar = new a.C0774a().f(this.s.aC()).g(f).h(be).i((int) a.o().A()).j((f - 1) * this.j).k();
                    bArr = bArr2;
                    i = be;
                } else {
                    try {
                        int i3 = this.j;
                        byte[] bArr3 = new byte[i3];
                        int read = this.t.read(bArr3, 0, i3);
                        if (read > 0 && read != this.j) {
                            bArr3 = Arrays.copyOf(bArr3, read);
                        }
                        i = read;
                        bArr = bArr3;
                    } catch (IOException e) {
                        return new Pair<>(0, k.a.h().i(7).j("Big File Part IOException").m(e).p());
                    }
                }
                com.xunmeng.pinduoduo.pdddiinterface.network.a.a.a aVar2 = aVar;
                if (this.s.cs() && this.s.cw().h().contains(Integer.valueOf(f))) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073ez\u0005\u0007%d", "0", Integer.valueOf(f));
                    b(i, this.s, this.u);
                    return new Pair<>(Integer.valueOf(i), k.f13834a);
                }
                String bl = this.s.bl();
                d dVar = this.s;
                int i4 = i;
                Pair<Boolean, k> i5 = i(bArr, aVar2, bl, f, dVar, dVar.bU(), this.u, map, null, i);
                while (!p.g((Boolean) i5.first)) {
                    if (this.s.aX() < this.s.aW() && !this.s.am() && !this.n) {
                        int aS = this.s.aS();
                        this.s.aT(f);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073e2\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(f), Integer.valueOf(aS));
                        if (a.o().I() && p.c(this.s.bj()) <= 0) {
                            i2 = i4;
                            aVar2 = new a.C0774a().f(this.s.aC()).g(f).h(i2).i((int) a.o().A()).j((f - 1) * this.j).k();
                        } else {
                            i2 = i4;
                        }
                        String bl2 = this.s.bl();
                        d dVar2 = this.s;
                        i4 = i2;
                        i5 = i(bArr, aVar2, bl2, f, dVar2, dVar2.bU(), this.u, map, null, i2);
                    } else {
                        return new Pair<>(0, (k) i5.second);
                    }
                }
                if (this.s.cy()) {
                    this.s.cw().h().add(Integer.valueOf(f));
                    com.xunmeng.pinduoduo.common.upload.c.k.a().c(this.s.cu(), this.s.cw());
                }
                return new Pair<>(Integer.valueOf(i4), k.f13834a);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v1, types: [int] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Boolean, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.xunmeng.pinduoduo.common.upload.constants.UploadFileConstant$UploadTaskType] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public Pair<Boolean, k> i(byte[] bArr, com.xunmeng.pinduoduo.pdddiinterface.network.a.a.a aVar, String str, int i, final d dVar, int i2, UploadFileConstant.UploadTaskType uploadTaskType, final Map<Integer, Long> map, j jVar, int i3) {
        String str2;
        String b;
        HashMap<String, List<String>> hashMap;
        com.xunmeng.pinduoduo.pdddiinterface.network.a.a l;
        com.xunmeng.pinduoduo.pdddiinterface.network.b<com.xunmeng.pinduoduo.pdddiinterface.network.a.b> a2;
        String str3;
        String str4;
        int i4;
        String str5;
        String str6;
        String str7;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073f1\u0005\u0007%d", "0", Integer.valueOf(i3));
        if (uploadTaskType == UploadFileConstant.UploadTaskType.VIDEO_PIPELINE_UPLOAD && i3 > 20971520) {
            k p = k.a.h().i(27).j("Big File Part Oversize").p();
            dVar.cC(true);
            return new Pair<>(false, p);
        }
        HashMap<String, String> hashMap2 = new HashMap<>();
        String bs = dVar.bs();
        if (!TextUtils.isEmpty(bs)) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "User-Agent", bs);
        }
        String g = com.xunmeng.pinduoduo.common.upload.c.f.g(dVar, dVar.aL());
        String l2 = com.xunmeng.pinduoduo.common.upload.c.f.l(w(), g);
        if (!x(dVar.aQ()) || TextUtils.equals(g, l2) || dVar.bk()) {
            str2 = "&& response is:";
            b = com.xunmeng.pinduoduo.common.upload.c.f.b(dVar, uploadTaskType);
            hashMap = null;
        } else {
            String b2 = com.xunmeng.pinduoduo.common.upload.c.f.b(dVar, uploadTaskType);
            if (TextUtils.isEmpty(l2) || TextUtils.isEmpty(g)) {
                str7 = b2;
                str2 = "&& response is:";
                hashMap = null;
            } else {
                str7 = b2;
                ArrayList arrayList = new ArrayList();
                arrayList.add(l2);
                str2 = "&& response is:";
                hashMap = new HashMap<>(1);
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, g, arrayList);
            }
            b = str7;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, TitanApiRequest.CONTENT_TYPE, "multipart/form-data; boundary=---011000010111000001101001");
        String e = com.xunmeng.pinduoduo.common.upload.c.l.e(com.xunmeng.pinduoduo.common.upload.c.l.d(b, dVar), dVar);
        String a3 = com.xunmeng.pinduoduo.common.upload.c.l.a(dVar, e);
        if (!TextUtils.isEmpty(a3)) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "anti-token", a3);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "User-Agent", com.xunmeng.pinduoduo.common.upload.c.l.b());
        HashMap hashMap3 = new HashMap();
        if (!dVar.ba() && uploadTaskType != UploadFileConstant.UploadTaskType.VIDEO_UPLOAD && uploadTaskType != UploadFileConstant.UploadTaskType.VIDEO_PIPELINE_UPLOAD) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "upload_sign", dVar.aY());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "total_part_num", i2 + com.pushsdk.a.d);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "part_num1", i + com.pushsdk.a.d);
            l = a.C0773a.a().d(dVar.aE()).c(com.pushsdk.a.d, bArr).e("part_file1", str).f(hashMap2).g(hashMap3).b(e).i(hashMap).h(aVar).l();
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "sign", dVar.bc());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "part_num", i + com.pushsdk.a.d);
            if (jVar != null) {
                JSONObject b3 = jVar.b();
                if (b3 != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "extra_params", b3.toString());
                }
                if (a.o().G()) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "original_video_part_index", jVar.a() + com.pushsdk.a.d);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "original_video_part_num_list", jVar.c());
                }
            }
            l = a.C0773a.a().d(dVar.aE()).c(com.pushsdk.a.d, bArr).e("part_file", str).f(hashMap2).g(hashMap3).b(e).i(hashMap).h(aVar).l();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073f9\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", e, com.xunmeng.pinduoduo.net_base.hera.a.b.b(hashMap2), hashMap3.toString());
        HashMap hashMap4 = new HashMap();
        if (p.c(dVar.bj()) <= 0) {
            hashMap4 = null;
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap4, "speedLimit", String.valueOf(dVar.bj()));
        }
        if (dVar.am()) {
            Logger.logE("galerie.upload.ParallelUploadManager", "Task Is Canceled", "0");
            return new Pair<>(false, k.a.h().i(18).j("Task Is Canceled").n(e).o(hashMap).p());
        }
        a.C0601a ae = dVar.ae();
        if (ae != null) {
            ae.b = e;
        }
        if (dVar.bk()) {
            a2 = com.xunmeng.pinduoduo.pdddiinterface.a.e().b(l, com.xunmeng.pinduoduo.common.upload.c.l.c("*.pinduoduo.com"), GalerieService.getInstance().getDns(), hashMap4);
        } else {
            a2 = com.xunmeng.pinduoduo.pdddiinterface.a.e().a(l, GalerieService.getInstance().getDns(), hashMap4);
        }
        dVar.ai(a2);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073fy\u0005\u0007%s", "0", Integer.valueOf(i));
        String str8 = "Big File Part Fail";
        if (this.n) {
            dVar.aj(a2);
            Logger.logE("galerie.upload.ParallelUploadManager", "Big File Part Fail", "0");
            return new Pair<>(false, k.a.h().i(26).j("Big File Part Fail").n(e).o(hashMap).p());
        }
        final int i5 = i3;
        com.xunmeng.pinduoduo.pdddiinterface.network.a<com.xunmeng.pinduoduo.pdddiinterface.network.a.b> aVar2 = r4;
        HashMap<String, List<String>> hashMap5 = hashMap;
        final ?? r5 = i;
        final HashMap<String, List<String>> hashMap6 = uploadTaskType;
        com.xunmeng.pinduoduo.pdddiinterface.network.a<com.xunmeng.pinduoduo.pdddiinterface.network.a.b> aVar3 = new com.xunmeng.pinduoduo.pdddiinterface.network.a<com.xunmeng.pinduoduo.pdddiinterface.network.a.b>() { // from class: com.xunmeng.pinduoduo.common.upload.a.c.1
            @Override // com.xunmeng.pinduoduo.pdddiinterface.network.c
            public void g(long j, long j2) {
                long g2 = com.xunmeng.pinduoduo.common.upload.c.l.g(j, j2, i5);
                if (map.containsKey(Integer.valueOf(r5))) {
                    long c = g2 - p.c((Long) com.xunmeng.pinduoduo.aop_defensor.l.h(map, Integer.valueOf(r5)));
                    if (c > dVar.be() / 100 || (g2 == i5 && c > 0)) {
                        Logger.logD(com.pushsdk.a.d, "\u0005\u00073cN\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(r5), Long.valueOf(j), Long.valueOf(j2), Long.valueOf(g2), Integer.valueOf(i5));
                        com.xunmeng.pinduoduo.aop_defensor.l.I(map, Integer.valueOf(r5), Long.valueOf(g2));
                        c.this.b(c, dVar, hashMap6);
                    }
                } else if (g2 > dVar.be() / 100 || g2 == i5) {
                    Logger.logD(com.pushsdk.a.d, "\u0005\u00073cN\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(r5), Long.valueOf(j), Long.valueOf(j2), Long.valueOf(g2), Integer.valueOf(i5));
                    com.xunmeng.pinduoduo.aop_defensor.l.I(map, Integer.valueOf(r5), Long.valueOf(g2));
                    c.this.b(g2, dVar, hashMap6);
                }
            }
        };
        com.xunmeng.pinduoduo.pdddiinterface.network.a.b a4 = a2.a(aVar2);
        dVar.aj(a2);
        String str9 = i5;
        if (a4.a() == 424) {
            String newAccesstoken = GalerieService.getInstance().getGalerieInnerImpl().getNewAccesstoken();
            str9 = i5;
            if (!TextUtils.isEmpty(newAccesstoken)) {
                str9 = i5;
                if (!TextUtils.equals(dVar.aA(), newAccesstoken)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("response code 424, fresh new token:");
                    String a5 = com.xunmeng.pinduoduo.net_base.hera.a.b.a(newAccesstoken);
                    sb.append(a5);
                    Logger.logI("galerie.upload.ParallelUploadManager", sb.toString(), "0");
                    dVar.bg(newAccesstoken);
                    str9 = a5;
                }
            }
        }
        if (a4 == null) {
            str3 = com.pushsdk.a.d;
        } else {
            str3 = a4.toString();
        }
        if (a4 == null || a4.c() == null) {
            str4 = com.pushsdk.a.d;
        } else {
            str4 = a4.c();
        }
        try {
        } catch (JSONException e2) {
            e = e2;
            r5 = "&& response body string is:";
            hashMap6 = hashMap5;
            str9 = str2;
        }
        try {
            if (!TextUtils.isEmpty(str4)) {
                JSONObject a6 = com.xunmeng.pinduoduo.aop_defensor.k.a(str4);
                if (!dVar.ba() && uploadTaskType != UploadFileConstant.UploadTaskType.VIDEO_UPLOAD && uploadTaskType != UploadFileConstant.UploadTaskType.VIDEO_PIPELINE_UPLOAD) {
                    List fromJson2List = JSONFormatUtils.fromJson2List(a6.optString("uploaded_part_num_list"), Integer.class);
                    if (com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List) <= 0 || p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(fromJson2List, 0)) != i) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("uploadPart fail, list error, partIndex:");
                        sb2.append(i);
                        str9 = str2;
                        try {
                            sb2.append(str9);
                            sb2.append(str3);
                            str6 = "&& response body string is:";
                        } catch (JSONException e3) {
                            e = e3;
                            str5 = "&& response body string is:";
                        }
                        try {
                            sb2.append(str6);
                            sb2.append(str4);
                            Logger.logI("galerie.upload.ParallelUploadManager", sb2.toString(), "0");
                            HashMap<String, List<String>> hashMap7 = hashMap5;
                            try {
                                return new Pair<>(false, k.a.h().i(16).j("Big File Part Fail").k(a4.d()).l(a4.c()).m(a4.b()).n(e).o(hashMap7).p());
                            } catch (JSONException e4) {
                                e = e4;
                                r5 = str6;
                                hashMap6 = hashMap7;
                                aVar2 = false;
                                Logger.logE("galerie.upload.ParallelUploadManager", "uploadPart.json error:" + e.getMessage() + str9 + str3 + r5 + str4, "0");
                                return new Pair<>(aVar2, k.a.h().i(8).j("Big File Part JSONException").k(a4.d()).l(a4.c()).m(e).n(e).o(hashMap6).p());
                            }
                        } catch (JSONException e5) {
                            e = e5;
                            str5 = str6;
                            hashMap6 = hashMap5;
                            r5 = str5;
                            aVar2 = false;
                            Logger.logE("galerie.upload.ParallelUploadManager", "uploadPart.json error:" + e.getMessage() + str9 + str3 + r5 + str4, "0");
                            return new Pair<>(aVar2, k.a.h().i(8).j("Big File Part JSONException").k(a4.d()).l(a4.c()).m(e).n(e).o(hashMap6).p());
                        }
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073fI\u0005\u0007%d", "0", Integer.valueOf(i));
                    return new Pair<>(true, k.f13834a);
                }
                String str10 = str2;
                if (a6.optInt("uploaded_part_num", -1) != i) {
                    Logger.logI("galerie.upload.ParallelUploadManager", "uploadPart fail, part index error, partIndex:" + i + str10 + str3 + "&& response body string is:" + str4, "0");
                    return new Pair<>(false, k.a.h().i(16).j("Big File Part Fail").k(a4.d()).l(a4.c()).m(a4.b()).n(e).o(hashMap5).p());
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073fI\u0005\u0007%d", "0", Integer.valueOf(i));
                return new Pair<>(true, k.f13834a);
            }
            String str11 = str2;
            if (a4.b() instanceof IOException) {
                str8 = "Big File Part IOException";
                i4 = 7;
            } else {
                i4 = 13;
            }
            Logger.logI("galerie.upload.ParallelUploadManager", "uploadPart fail, response.body string null, partIndex:" + i + str11 + str3 + "&& response body string is:" + str4, "0");
            return new Pair<>(false, k.a.h().i(i4).j(str8).k(a4.d()).l(a4.c()).m(a4.b()).n(e).o(hashMap5).p());
        } catch (JSONException e6) {
            e = e6;
            Logger.logE("galerie.upload.ParallelUploadManager", "uploadPart.json error:" + e.getMessage() + str9 + str3 + r5 + str4, "0");
            return new Pair<>(aVar2, k.a.h().i(8).j("Big File Part JSONException").k(a4.d()).l(a4.c()).m(e).n(e).o(hashMap6).p());
        }
    }

    public c(d dVar, UploadFileConstant.UploadTaskType uploadTaskType, int i) {
        this.j = 5242880;
        this.s = dVar;
        this.u = uploadTaskType;
        this.j = i;
    }

    public c(d dVar, FileInputStream fileInputStream, UploadFileConstant.UploadTaskType uploadTaskType, int i) {
        this.j = 5242880;
        this.s = dVar;
        this.t = fileInputStream;
        this.u = uploadTaskType;
        this.j = i;
    }

    private Map<String, List<String>> w() {
        return a.o().p();
    }

    private boolean x(int i) {
        return com.xunmeng.pinduoduo.common.upload.c.j.a().b(i);
    }

    public boolean c() {
        return this.n;
    }

    public k e() {
        return this.r;
    }
}
