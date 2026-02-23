package com.xunmeng.pinduoduo.web.f.a;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.basiccomponent.pnet.jni.struct.StQuicConfig;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_storage_base.IApmStorageService;
import com.xunmeng.pinduoduo.app_storage_base.entity.InternalStorageFile;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    @SerializedName("container_local_storage_monitor_switch")
    private boolean c = false;
    @SerializedName("file_tree_depth")
    private int d = 3;
    @SerializedName("delay_report_time_ms")
    private int e = StQuicConfig.PNET_QUIC_DEFAULT_IDLE_TIMEOUT;
    @SerializedName("file_tree_root_list")
    private final List<String> f = new ArrayList();

    private static void g(InternalStorageFile internalStorageFile) {
        if (internalStorageFile != null && internalStorageFile.file != null) {
            h(internalStorageFile);
            List<InternalStorageFile> list = internalStorageFile.subStorageFiles;
            for (int i = 0; i < l.u(list); i++) {
                g((InternalStorageFile) l.y(list, i));
            }
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075R8", "0");
    }

    private static void h(InternalStorageFile internalStorageFile) {
        if (internalStorageFile.file != null) {
            HashMap hashMap = new HashMap();
            l.I(hashMap, "file_name", internalStorageFile.file.getName());
            HashMap hashMap2 = new HashMap();
            l.I(hashMap2, "file_size", Long.valueOf(internalStorageFile.fileSize));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075R9\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2);
            ITracker.PMMReport().customReport(new c.a().q(90175L).l(hashMap).n(null).o(hashMap2).p(null).v());
        }
    }

    public static void a() {
        String y = m.j().y("mc_container_local_storage_monitor", com.pushsdk.a.d);
        if (TextUtils.isEmpty(y)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075QW", "0");
            return;
        }
        final a aVar = (a) new Gson().fromJson(y, (Class<Object>) a.class);
        if (aVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075QX", "0");
        } else if (!aVar.c) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075QY", "0");
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075QZ\u0005\u0007%s", "0", com.xunmeng.pinduoduo.fastjs.b.a.e());
            ThreadPool.getInstance().delayTask(ThreadBiz.Uno, "ContainerLocalStorageMonitorUtil#containerLocalStorageReport", new Runnable(aVar) { // from class: com.xunmeng.pinduoduo.web.f.a.b

                /* renamed from: a  reason: collision with root package name */
                private final a f25969a;

                @Override // java.lang.Runnable
                public void run() {
                    a.b(this.f25969a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25969a = aVar;
                }
            }, aVar.e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b(a aVar) {
        if (!com.xunmeng.pinduoduo.aa.a.a().d()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ra", "0");
            return;
        }
        for (int i = 0; i < l.u(aVar.f); i++) {
            g(((IApmStorageService) Router.build("Pdd.IApmStorageService").getModuleService(IApmStorageService.class)).getStorage(com.xunmeng.pinduoduo.fastjs.b.a.e() + ((String) l.y(aVar.f, i)), aVar.d));
        }
    }
}
