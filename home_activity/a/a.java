package com.xunmeng.pinduoduo.home_activity.a;

import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Printer;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.aj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements Printer {
    public static int c = 1000;
    public static int d = 1001;

    /* renamed from: a  reason: collision with root package name */
    public volatile b f16377a;
    public Map<String, b> b;
    public Thread e;
    public volatile boolean f;
    private PddHandler m;
    private PddHandler.b n;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.home_activity.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    private static class C0679a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f16381a = new a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        int f16382a;
        volatile long b;
        volatile long c;
        volatile long d;
        StackTraceElement[] e;
        String f;

        b(int i) {
            this.f16382a = i;
        }
    }

    /* renamed from: j */
    public void l() {
        if (this.f) {
            return;
        }
        this.f = true;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Hh", "0");
        i();
        ThreadPool.getInstance().ioTask(ThreadBiz.Home, "MainLooperMonitor#stopAndReport", new Runnable() { // from class: com.xunmeng.pinduoduo.home_activity.a.a.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ArrayList<Map.Entry> arrayList = new ArrayList(a.this.b.entrySet());
                    Collections.sort(arrayList, new Comparator<Map.Entry<String, b>>() { // from class: com.xunmeng.pinduoduo.home_activity.a.a.2.1
                        @Override // java.util.Comparator
                        /* renamed from: b */
                        public int compare(Map.Entry<String, b> entry, Map.Entry<String, b> entry2) {
                            return (int) (entry2.getValue().d - entry.getValue().d);
                        }
                    });
                    HashMap hashMap = new HashMap();
                    StringBuilder sb = new StringBuilder();
                    int i = 1;
                    for (Map.Entry entry : arrayList) {
                        String str = (String) entry.getKey();
                        b bVar = (b) entry.getValue();
                        if (bVar.d > 0) {
                            if (i % 10 == 0) {
                                hashMap.put("msg" + ((i / 10) - 1), sb.toString());
                                Logger.logI("PddHome.MainLooperMonitor", "msg" + ((i / 10) - 1) + ":" + sb.toString(), "0");
                                sb.delete(0, sb.length());
                            }
                            sb.append(str + "+" + bVar.d + ";\n");
                            i++;
                        }
                    }
                    hashMap.put("msg" + (arrayList.size() / 10), sb.toString());
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("max_cost", Long.valueOf(((b) ((Map.Entry) arrayList.get(0)).getValue()).d));
                    com.xunmeng.pinduoduo.home.base.util.b.d("collect_main_thread", hashMap, hashMap2);
                } catch (Exception e) {
                    Logger.logE("PddHome.MainLooperMonitor", "stopAndReport error:" + l.s(e), "0");
                }
            }
        });
    }

    public String k(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr != null && stackTraceElementArr.length > 7 && stackTraceElementArr[6] != null && stackTraceElementArr[7] != null) {
            int length = stackTraceElementArr.length;
            String stackTraceElement = stackTraceElementArr[length - 7].toString();
            if (!TextUtils.isEmpty(stackTraceElement)) {
                if (stackTraceElement.startsWith("android.os.Handler.handleCallback")) {
                    return stackTraceElementArr[length - 8].toString();
                }
                return stackTraceElement;
            }
            return null;
        }
        return null;
    }

    private a() {
        this.f16377a = new b(0);
        this.b = new HashMap();
        this.f = false;
        this.n = new PddHandler.b() { // from class: com.xunmeng.pinduoduo.home_activity.a.a.1
            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
            public void handleMessage(Message message) {
                if (!a.this.f && (message.obj instanceof b)) {
                    b bVar = (b) message.obj;
                    if (bVar.f16382a != a.this.f16377a.f16382a) {
                        return;
                    }
                    if (message.what == a.c) {
                        bVar.e = a.this.e.getStackTrace();
                    } else if (message.what == a.d) {
                        String k = a.this.k(bVar.e);
                        bVar.d = bVar.c - bVar.b;
                        if (a.this.b.containsKey(k) && ((b) l.h(a.this.b, k)).d > bVar.d) {
                            return;
                        }
                        if (k != null) {
                            bVar.e = null;
                            bVar.f = null;
                            l.I(a.this.b, k, bVar);
                        }
                        if (l.M(a.this.b) > 100) {
                            a.this.l();
                        }
                        if (TextUtils.isEmpty(k)) {
                            k = bVar.f;
                        }
                        if (bVar.d > 16) {
                            Logger.logI("PddHome.MainLooperMonitor", "msg" + bVar.f16382a + ",cost=" + bVar.d + ":\n" + k + "\n", "0");
                        }
                    }
                }
            }
        };
        this.m = ThreadPool.getInstance().newHandler(ThreadBiz.Home, ThreadPool.getInstance().obtainBizHandlerThread(ThreadBiz.Home, true).getLooper(), this.n);
        this.e = Looper.getMainLooper().getThread();
    }

    public void h() {
        aj.a().b(this);
        this.m.postDelayed("MainLooperMonitor#timeout", new Runnable(this) { // from class: com.xunmeng.pinduoduo.home_activity.a.b

            /* renamed from: a  reason: collision with root package name */
            private final a f16383a;

            @Override // java.lang.Runnable
            public void run() {
                this.f16383a.l();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16383a = this;
            }
        }, 20000L);
    }

    public void i() {
        aj.a().c(this);
    }

    @Override // android.util.Printer
    public void println(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith(">")) {
                this.f16377a = new b(this.f16377a.f16382a + 1);
                this.f16377a.b = SystemClock.elapsedRealtime();
                this.m.sendMessage("MainLooperMonitor#trace", this.m.obtainMessage("MainLooperMonitor#trace", c, this.f16377a));
            } else if (str.startsWith("<") && this.f16377a.c == 0) {
                this.f16377a.c = SystemClock.elapsedRealtime();
                this.f16377a.f = str;
                this.m.sendMessage("MainLooperMonitor#trace", this.m.obtainMessage("MainLooperMonitor#trace", d, this.f16377a));
            }
        }
    }

    public static a g() {
        return C0679a.f16381a;
    }
}
