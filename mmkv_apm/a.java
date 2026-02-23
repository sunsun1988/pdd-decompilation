package com.xunmeng.pinduoduo.mmkv_apm;

import android.text.TextUtils;
import android.util.Log;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements com.xunmeng.pinduoduo.mmkv.d {
    private static final a d = new a();

    private void e(final com.xunmeng.pinduoduo.mmkv.h hVar, final int i, final Throwable th) {
        if (i == 500 || i == 501) {
            Logger.e("MMKVErrorTracker", "report dummy mmkv", th);
            ThreadPool.getInstance().delayTask(ThreadBiz.STG, "MMKVUtils#reportDummyMMKV", new Runnable() { // from class: com.xunmeng.pinduoduo.mmkv_apm.a.1
                @Override // java.lang.Runnable
                public void run() {
                    HashMap hashMap = new HashMap();
                    l.I(hashMap, "type", "com.xunmeng.pinduoduo.mmkv.DummyMMKV");
                    l.I(hashMap, "biz", "STG");
                    HashMap hashMap2 = new HashMap();
                    l.I(hashMap2, "mmkvName", hVar.c());
                    l.I(hashMap2, "errorCode", String.valueOf(i));
                    String stackTraceString = Log.getStackTraceString(th);
                    if (!TextUtils.isEmpty(stackTraceString)) {
                        l.I(hashMap2, "stack", stackTraceString);
                    }
                    ITracker.PMMReport().customReport(new c.a().q(91319L).l(hashMap).n(hashMap2).v());
                }
            }, 2000L);
        }
    }

    private static void g(final int i, final String str, final Map<String, String> map) {
        Logger.logI("MMKVErrorTracker", "reportMMKV2Marmot: " + i + " errorMsg: " + str + "  payload: " + map, "0");
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.STG).post("MMKVUtils#reportMMKV2Marmot", new Runnable(str, i, map) { // from class: com.xunmeng.pinduoduo.mmkv_apm.b

            /* renamed from: a  reason: collision with root package name */
            private final String f18172a;
            private final int b;
            private final Map c;

            @Override // java.lang.Runnable
            public void run() {
                a.h(this.f18172a, this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18172a = str;
                this.b = i;
                this.c = map;
            }
        });
    }

    private void f(com.xunmeng.pinduoduo.mmkv.h hVar, int i, String str, Map<String, String> map, boolean z, Throwable th) {
        boolean z2;
        if (MMKVCompat.i(hVar, i)) {
            return;
        }
        MMKVCompat.h(hVar, i);
        String stackTraceString = Log.getStackTraceString(th);
        if (!TextUtils.isEmpty(stackTraceString)) {
            Logger.logE("MMKVErrorTracker", stackTraceString, "0");
        }
        Map<String, String> e = hVar.e();
        if (map != null) {
            e.putAll(map);
        }
        l.I(e, "errorStack", stackTraceString);
        if (z && com.xunmeng.pinduoduo.mmkv.i.a(50) != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            g(i, str, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(String str, int i, Map map) {
        ITracker.error().e(30310).f(str).d(i).g(map).l();
    }

    @Override // com.xunmeng.pinduoduo.mmkv.d
    public void a(com.xunmeng.pinduoduo.mmkv.h hVar, Throwable th, int i, Map<String, String> map) {
        String str;
        boolean z;
        String str2;
        e(hVar, i, th);
        com.xunmeng.pinduoduo.mmkv.g gVar = MMKVCompat.f18170a;
        if (gVar != null && gVar.c()) {
            if (i != 500) {
                if (i != 501) {
                    if (i != 1101) {
                        if (i != 1102) {
                            if (i != 2101) {
                                if (i != 2102) {
                                    switch (i) {
                                        case 100:
                                            str = "mmkv initialize failed";
                                            break;
                                        case 110:
                                            str2 = "mmkvWithID failed";
                                            z = true;
                                            break;
                                        case CommandConfig.VIDEO_DUMP /* 200 */:
                                            str = "mmkv get failed";
                                            break;
                                        case 220:
                                            str = "mmkv remove failed";
                                            break;
                                        case 230:
                                            str = "mmkv clear failed";
                                            break;
                                        case 240:
                                            str = "mmkv contains failed";
                                            break;
                                        case 250:
                                            str = "mmkv edit failed";
                                            break;
                                        case 260:
                                            str = "mmkv commit failed";
                                            break;
                                        case 270:
                                            str = "mmkv apply failed";
                                            break;
                                        case 280:
                                            str = "mmkv throw UnsupportedOperationException";
                                            break;
                                        case 290:
                                            str = "call mainApi in sub process";
                                            break;
                                        case 300:
                                            str = "sp failed";
                                            break;
                                        case 310:
                                            str = "mmkv totalsize failed";
                                            break;
                                        case 320:
                                            str = "mmkv encode failed";
                                            break;
                                        case 330:
                                            str = "mmkv decode failed";
                                            break;
                                        case 340:
                                            str = "low save space";
                                            break;
                                        case 350:
                                            str = "mmkv close fail";
                                            break;
                                        case 360:
                                            str = "getAllKeys failed";
                                            break;
                                        default:
                                            switch (i) {
                                                case 390:
                                                    str = "file size is overflow";
                                                    break;
                                                case 391:
                                                    str = "file expand too large";
                                                    break;
                                                case 392:
                                                    str = "memory exist wrong key with file";
                                                    break;
                                                case 393:
                                                    str = "put large size";
                                                    break;
                                                case 394:
                                                    str = "loadFromFile failed";
                                                    break;
                                                case 395:
                                                    str = "permission changed";
                                                    break;
                                                default:
                                                    str = "mmkv failed";
                                                    break;
                                            }
                                    }
                                    f(hVar, i, str2, map, z, th);
                                }
                                str = "mmkv put failed";
                            } else {
                                str = "mmkv put error";
                            }
                        } else {
                            str = "mmkv file length error";
                        }
                    } else {
                        str = "crc check fail";
                    }
                } else {
                    str = "get mmkv wrapper";
                }
            } else {
                str = "get dummy mmkv";
            }
            str2 = str;
            z = false;
            f(hVar, i, str2, map, z, th);
        }
    }

    private a() {
    }

    public static com.xunmeng.pinduoduo.mmkv.d b() {
        return d;
    }
}
