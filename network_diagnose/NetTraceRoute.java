package com.xunmeng.pinduoduo.network_diagnose;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.probe.ProbeStatus;
import com.xunmeng.basiccomponent.probe.jni.DataStructure.TraceRequest;
import com.xunmeng.basiccomponent.probe.jni.DataStructure.TraceResponse;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.dynamic_so.aa;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class NetTraceRoute {
    private static final String MATCH_PING_IP = "(?<=from ).*(?=: icmp_seq=1 ttl=)";
    private static final String MATCH_PING_TIME = "(?<=time=).*?ms";
    private static final String MATCH_TRACE_IP = "(?<=From )(?:[0-9]{1,3}\\.){3}[0-9]{1,3}";
    private static NetTraceRoute instance;
    static boolean loaded;
    private final String LOG_TAG = "LDNetTraceRoute";
    public boolean isCTrace = true;
    a listener;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void g(String str);

        void h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class b {
        private String c;

        public b(String str) {
            this.c = str;
            Matcher matcher = Pattern.compile("(?<=\\().*?(?=\\))").matcher(str);
            if (matcher.find()) {
                this.c = matcher.group();
            }
        }

        public String b() {
            return this.c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class c {
        private final String e;
        private int f;

        public c(String str, int i) {
            this.e = str;
            this.f = i;
        }

        public void d(int i) {
            this.f = i;
        }

        public String b() {
            return this.e;
        }

        public int c() {
            return this.f;
        }
    }

    public native void startJNICTraceRoute(String str);

    static {
        try {
            aa.a("tracepath");
            loaded = true;
        } catch (UnsatisfiedLinkError e) {
            ThrowableExtension.printStackTrace(e);
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String MakeLogString(TraceResponse traceResponse) {
        StringBuilder sb = new StringBuilder();
        List<TraceResponse.TraceInfo> infoList = traceResponse.getInfoList();
        if (infoList != null) {
            for (int i = 0; i < l.u(infoList); i++) {
                TraceResponse.TraceInfo traceInfo = (TraceResponse.TraceInfo) l.y(infoList, i);
                if (traceInfo != null) {
                    List<TraceResponse.TraceItem> items = traceInfo.getItems();
                    StringBuilder sb2 = new StringBuilder();
                    if (items != null) {
                        Iterator V = l.V(items);
                        String str = com.pushsdk.a.d;
                        while (V.hasNext()) {
                            TraceResponse.TraceItem traceItem = (TraceResponse.TraceItem) V.next();
                            if (traceItem.getErr() != 0) {
                                sb2.append("\terr:");
                                sb2.append(traceItem.getErr());
                                sb2.append(" errMsg:");
                                sb2.append(traceItem.getErrMsg());
                            } else {
                                str = traceItem.getRecvIp();
                                sb2.append("\t");
                                sb2.append(((float) traceItem.getCost()) / 1000.0f);
                                sb2.append("ms");
                            }
                        }
                        sb.append(i + 1);
                        sb.append(": ");
                        sb.append(str);
                        sb.append(sb2.toString());
                        sb.append("\n");
                    }
                }
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
        if (r2 == null) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0079: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:37:0x0079 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.lang.Process] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String execPing(com.xunmeng.pinduoduo.network_diagnose.NetTraceRoute.b r7) {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5c java.lang.InterruptedException -> L5f java.io.IOException -> L69
            r2.<init>()     // Catch: java.lang.Throwable -> L5c java.lang.InterruptedException -> L5f java.io.IOException -> L69
            java.lang.String r3 = "ping -c 1 "
            r2.append(r3)     // Catch: java.lang.Throwable -> L5c java.lang.InterruptedException -> L5f java.io.IOException -> L69
            java.lang.String r7 = r7.b()     // Catch: java.lang.Throwable -> L5c java.lang.InterruptedException -> L5f java.io.IOException -> L69
            r2.append(r7)     // Catch: java.lang.Throwable -> L5c java.lang.InterruptedException -> L5f java.io.IOException -> L69
            java.lang.String r7 = r2.toString()     // Catch: java.lang.Throwable -> L5c java.lang.InterruptedException -> L5f java.io.IOException -> L69
            java.lang.Class r2 = r6.getClass()     // Catch: java.lang.Throwable -> L5c java.lang.InterruptedException -> L5f java.io.IOException -> L69
            java.lang.String r2 = r2.getName()     // Catch: java.lang.Throwable -> L5c java.lang.InterruptedException -> L5f java.io.IOException -> L69
            java.lang.Process r7 = com.xunmeng.pinduoduo.sensitive_api.d.a.a(r7, r2)     // Catch: java.lang.Throwable -> L5c java.lang.InterruptedException -> L5f java.io.IOException -> L69
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L50 java.lang.InterruptedException -> L52 java.io.IOException -> L57
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L50 java.lang.InterruptedException -> L52 java.io.IOException -> L57
            java.io.InputStream r4 = r7.getInputStream()     // Catch: java.lang.Throwable -> L50 java.lang.InterruptedException -> L52 java.io.IOException -> L57
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L50 java.lang.InterruptedException -> L52 java.io.IOException -> L57
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L50 java.lang.InterruptedException -> L52 java.io.IOException -> L57
        L35:
            java.lang.String r1 = r2.readLine()     // Catch: java.lang.InterruptedException -> L4c java.io.IOException -> L4e java.lang.Throwable -> L78
            if (r1 == 0) goto L3f
            r0.append(r1)     // Catch: java.lang.InterruptedException -> L4c java.io.IOException -> L4e java.lang.Throwable -> L78
            goto L35
        L3f:
            r2.close()     // Catch: java.lang.InterruptedException -> L4c java.io.IOException -> L4e java.lang.Throwable -> L78
            r7.waitFor()     // Catch: java.lang.InterruptedException -> L4c java.io.IOException -> L4e java.lang.Throwable -> L78
        L45:
            r2.close()     // Catch: java.lang.Exception -> L73
        L48:
            r7.destroy()     // Catch: java.lang.Exception -> L73
            goto L73
        L4c:
            r1 = move-exception
            goto L63
        L4e:
            r1 = move-exception
            goto L6d
        L50:
            r0 = move-exception
            goto L7a
        L52:
            r2 = move-exception
            r5 = r2
            r2 = r1
            r1 = r5
            goto L63
        L57:
            r2 = move-exception
            r5 = r2
            r2 = r1
            r1 = r5
            goto L6d
        L5c:
            r0 = move-exception
            r7 = r1
            goto L7a
        L5f:
            r7 = move-exception
            r2 = r1
            r1 = r7
            r7 = r2
        L63:
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r1)     // Catch: java.lang.Throwable -> L78
            if (r2 == 0) goto L48
            goto L45
        L69:
            r7 = move-exception
            r2 = r1
            r1 = r7
            r7 = r2
        L6d:
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r1)     // Catch: java.lang.Throwable -> L78
            if (r2 == 0) goto L48
            goto L45
        L73:
            java.lang.String r7 = r0.toString()
            return r7
        L78:
            r0 = move-exception
            r1 = r2
        L7a:
            if (r1 == 0) goto L7f
            r1.close()     // Catch: java.lang.Exception -> L82
        L7f:
            r7.destroy()     // Catch: java.lang.Exception -> L82
        L82:
            goto L84
        L83:
            throw r0
        L84:
            goto L83
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.network_diagnose.NetTraceRoute.execPing(com.xunmeng.pinduoduo.network_diagnose.NetTraceRoute$b):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x016c, code lost:
        if (r4 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x016e, code lost:
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0171, code lost:
        r3.destroy();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0179, code lost:
        if (r4 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0185, code lost:
        if (r4 != null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0188, code lost:
        r14.listener.h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x018d, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void execTrace(com.xunmeng.pinduoduo.network_diagnose.NetTraceRoute.c r15) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.network_diagnose.NetTraceRoute.execTrace(com.xunmeng.pinduoduo.network_diagnose.NetTraceRoute$c):void");
    }

    public static NetTraceRoute getInstance() {
        if (instance == null) {
            instance = new NetTraceRoute();
        }
        return instance;
    }

    public void printTraceInfo(String str) {
        this.listener.g(str);
    }

    public void resetInstance() {
        if (instance != null) {
            instance = null;
        }
    }

    public void startTraceRoute(String str) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        ProbeStatus g = com.xunmeng.basiccomponent.probe.b.b().g(new TraceRequest.Builder().host(str).build(), new com.xunmeng.basiccomponent.probe.a.b() { // from class: com.xunmeng.pinduoduo.network_diagnose.NetTraceRoute.1
            @Override // com.xunmeng.basiccomponent.probe.a.b
            public void a(TraceResponse traceResponse) {
                if (traceResponse != null) {
                    NetTraceRoute.this.listener.g(NetTraceRoute.this.MakeLogString(traceResponse));
                } else {
                    NetTraceRoute.this.listener.g("TraceFailed: traceResponse is null.");
                }
                NetTraceRoute.this.listener.h();
                countDownLatch.countDown();
            }
        });
        PLog.logI("LDNetTraceRoute", "Probe trace result:" + g.name(), "0");
        if (g == ProbeStatus.SUCCESSFUL) {
            try {
                boolean await = countDownLatch.await(3L, TimeUnit.MINUTES);
                PLog.logI("LDNetTraceRoute", "startTraceRoute:latch result:" + await, "0");
                return;
            } catch (InterruptedException unused) {
                return;
            }
        }
        execTrace(new c(str, 1));
    }

    private NetTraceRoute() {
    }

    public void initListenter(a aVar) {
        this.listener = aVar;
    }
}
