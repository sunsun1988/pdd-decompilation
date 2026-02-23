package com.xunmeng.pinduoduo.address.lbs.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private static boolean k;

    /* renamed from: a  reason: collision with root package name */
    public final com.xunmeng.pinduoduo.mmkv.a f6148a;
    public String b;

    private List<c_1> l(List<f> list) {
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            f fVar = (f) V.next();
            if (fVar != null) {
                c_1 c_1Var = new c_1();
                c_1Var.c = fVar.c;
                c_1Var.b = fVar.b;
                c_1Var.d = fVar.d;
                c_1Var.f6151a = l.q(fVar.f6153a);
                arrayList.add(c_1Var);
            }
        }
        return arrayList;
    }

    public void c(long j) {
        this.f6148a.putLong("key_last_scan_wifi_time", j);
    }

    public long d() {
        return this.f6148a.getLong("key_last_scan_wifi_time", 0L);
    }

    public List<f> f(List<c_1> list) {
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            c_1 c_1Var = (c_1) V.next();
            if (c_1Var != null) {
                f fVar = new f();
                fVar.c = c_1Var.c;
                fVar.b = c_1Var.b;
                fVar.d = c_1Var.d;
                fVar.f6153a = l.p(c_1Var.f6151a);
                arrayList.add(fVar);
            }
        }
        return arrayList;
    }

    public void g(final List<c_1> list) {
        if (list != null && !list.isEmpty()) {
            final long c = p.c(TimeStamp.getRealLocalTime());
            final c_1[] c_1VarArr = (c_1[]) list.toArray(new c_1[0]);
            ThreadPool.getInstance().computeTask(ThreadBiz.HX, "DiskCache#cacheData", new Runnable() { // from class: com.xunmeng.pinduoduo.address.lbs.location.b.1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:61:0x0125 A[Catch: all -> 0x01a6, TryCatch #12 {, blocks: (B:4:0x0003, B:6:0x0015, B:8:0x0023, B:10:0x0069, B:12:0x006c, B:14:0x008b, B:20:0x00c0, B:24:0x00ca, B:25:0x00cd, B:23:0x00c5, B:44:0x00ed, B:48:0x00f7, B:47:0x00f2, B:53:0x00ff, B:57:0x0109, B:58:0x010f, B:56:0x0104, B:59:0x0110, B:61:0x0125, B:62:0x0142, B:70:0x0163, B:71:0x01a4, B:64:0x0144), top: B:89:0x0003 }] */
                /* JADX WARN: Removed duplicated region for block: B:69:0x0161  */
                /* JADX WARN: Removed duplicated region for block: B:78:0x00ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:82:0x00ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void run() {
                    /*
                        Method dump skipped, instructions count: 427
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.address.lbs.location.b.AnonymousClass1.run():void");
                }
            });
        }
    }

    public void h() {
        this.f6148a.putString("key_cached_location_data", com.pushsdk.a.d);
        this.f6148a.putLong("key_last_cached_location_time", 0L);
        File file = new File(com.xunmeng.pinduoduo.sensitive_api.storage.l.b(NewBaseApplication.getContext(), SceneType.LOCATION), "location_cache_list");
        if (com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            StorageApi.h(file, "Location#DiskCache#cleanCache");
        }
    }

    public b() {
        com.xunmeng.pinduoduo.mmkv.a d = com.xunmeng.pinduoduo.ag.a.d("module_location_info_cache", true, "HX");
        this.f6148a = d;
        if (!k && AbTest.instance().isFlowControl("ab_location_mmkv_6050", true) && d.l() > 4000000) {
            Logger.logI("Pdd.LocationCacheStrategy", "trim before: " + d.l(), "0");
            k = true;
            d.x();
            Logger.logI("Pdd.LocationCacheStrategy", "trim after: " + d.l(), "0");
        }
    }

    public static byte[] i(List<Parcelable> list) {
        Parcel obtain = Parcel.obtain();
        obtain.setDataPosition(0);
        obtain.writeTypedList(list);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return com.xunmeng.pinduoduo.secure_interface.d.a().r(marshall, a.f6146a, a.f6146a);
    }

    public static Parcel j(byte[] bArr) {
        byte[] s = com.xunmeng.pinduoduo.secure_interface.d.a().s(bArr, a.f6146a, a.f6146a);
        if (s == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(s, 0, s.length);
        obtain.setDataPosition(0);
        return obtain;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0113 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0170 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<com.xunmeng.pinduoduo.address.lbs.location.c_1> e() {
        /*
            Method dump skipped, instructions count: 415
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.address.lbs.location.b.e():java.util.List");
    }
}
