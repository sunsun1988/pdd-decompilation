package com.xunmeng.pinduoduo.network_diagnose;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.probe.ProbeStatus;
import com.xunmeng.basiccomponent.probe.jni.DataStructure.PingRequest;
import com.xunmeng.basiccomponent.probe.jni.DataStructure.PingResponse;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    a f18352a;
    private final int d;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void s(String str);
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

    /* JADX WARN: Code restructure failed: missing block: B:35:0x007f, code lost:
        if (r7 == null) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.xunmeng.pinduoduo.network_diagnose.f$b] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Process] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String e(com.xunmeng.pinduoduo.network_diagnose.f.b r6, boolean r7) {
        /*
            r5 = this;
            if (r7 == 0) goto L5
            java.lang.String r7 = "ping -s 8185 -c  "
            goto L7
        L5:
            java.lang.String r7 = "ping -c "
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6b java.lang.InterruptedException -> L6e java.io.IOException -> L78
            r2.<init>()     // Catch: java.lang.Throwable -> L6b java.lang.InterruptedException -> L6e java.io.IOException -> L78
            r2.append(r7)     // Catch: java.lang.Throwable -> L6b java.lang.InterruptedException -> L6e java.io.IOException -> L78
            int r7 = r5.d     // Catch: java.lang.Throwable -> L6b java.lang.InterruptedException -> L6e java.io.IOException -> L78
            r2.append(r7)     // Catch: java.lang.Throwable -> L6b java.lang.InterruptedException -> L6e java.io.IOException -> L78
            java.lang.String r7 = " "
            r2.append(r7)     // Catch: java.lang.Throwable -> L6b java.lang.InterruptedException -> L6e java.io.IOException -> L78
            java.lang.String r6 = r6.b()     // Catch: java.lang.Throwable -> L6b java.lang.InterruptedException -> L6e java.io.IOException -> L78
            r2.append(r6)     // Catch: java.lang.Throwable -> L6b java.lang.InterruptedException -> L6e java.io.IOException -> L78
            java.lang.String r6 = r2.toString()     // Catch: java.lang.Throwable -> L6b java.lang.InterruptedException -> L6e java.io.IOException -> L78
            java.lang.Class r7 = r5.getClass()     // Catch: java.lang.Throwable -> L6b java.lang.InterruptedException -> L6e java.io.IOException -> L78
            java.lang.String r7 = r7.getName()     // Catch: java.lang.Throwable -> L6b java.lang.InterruptedException -> L6e java.io.IOException -> L78
            java.lang.Process r6 = com.xunmeng.pinduoduo.sensitive_api.d.a.a(r6, r7)     // Catch: java.lang.Throwable -> L6b java.lang.InterruptedException -> L6e java.io.IOException -> L78
            java.io.BufferedReader r7 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L61 java.io.IOException -> L66
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L61 java.io.IOException -> L66
            java.io.InputStream r3 = r6.getInputStream()     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L61 java.io.IOException -> L66
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L61 java.io.IOException -> L66
            r7.<init>(r2)     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L61 java.io.IOException -> L66
        L44:
            java.lang.String r1 = r7.readLine()     // Catch: java.lang.InterruptedException -> L5b java.io.IOException -> L5d java.lang.Throwable -> L87
            if (r1 == 0) goto L4e
            r0.append(r1)     // Catch: java.lang.InterruptedException -> L5b java.io.IOException -> L5d java.lang.Throwable -> L87
            goto L44
        L4e:
            r7.close()     // Catch: java.lang.InterruptedException -> L5b java.io.IOException -> L5d java.lang.Throwable -> L87
            r6.waitFor()     // Catch: java.lang.InterruptedException -> L5b java.io.IOException -> L5d java.lang.Throwable -> L87
        L54:
            r7.close()     // Catch: java.lang.Exception -> L82
        L57:
            r6.destroy()     // Catch: java.lang.Exception -> L82
            goto L82
        L5b:
            r1 = move-exception
            goto L72
        L5d:
            r1 = move-exception
            goto L7c
        L5f:
            r0 = move-exception
            goto L89
        L61:
            r7 = move-exception
            r4 = r1
            r1 = r7
            r7 = r4
            goto L72
        L66:
            r7 = move-exception
            r4 = r1
            r1 = r7
            r7 = r4
            goto L7c
        L6b:
            r0 = move-exception
            r6 = r1
            goto L89
        L6e:
            r6 = move-exception
            r7 = r1
            r1 = r6
            r6 = r7
        L72:
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r1)     // Catch: java.lang.Throwable -> L87
            if (r7 == 0) goto L57
            goto L54
        L78:
            r6 = move-exception
            r7 = r1
            r1 = r6
            r6 = r7
        L7c:
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r1)     // Catch: java.lang.Throwable -> L87
            if (r7 == 0) goto L57
            goto L54
        L82:
            java.lang.String r6 = r0.toString()
            return r6
        L87:
            r0 = move-exception
            r1 = r7
        L89:
            if (r1 == 0) goto L8e
            r1.close()     // Catch: java.lang.Exception -> L91
        L8e:
            r6.destroy()     // Catch: java.lang.Exception -> L91
        L91:
            goto L93
        L92:
            throw r0
        L93:
            goto L92
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.network_diagnose.f.e(com.xunmeng.pinduoduo.network_diagnose.f$b, boolean):java.lang.String");
    }

    public void b(String str, boolean z) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        ProbeStatus h = com.xunmeng.basiccomponent.probe.b.b().h(new PingRequest.Builder().host(str).build(), new com.xunmeng.basiccomponent.probe.a.a() { // from class: com.xunmeng.pinduoduo.network_diagnose.f.1
            @Override // com.xunmeng.basiccomponent.probe.a.a
            public void a(PingResponse pingResponse) {
                if (pingResponse != null) {
                    f.this.f18352a.s(f.this.c(pingResponse));
                } else {
                    f.this.f18352a.s("ping failed, response is null.");
                }
                countDownLatch.countDown();
            }
        });
        Logger.logI("LDNetPing", "probe ping:" + h.name(), "0");
        if (h == ProbeStatus.SUCCESSFUL) {
            try {
                boolean await = countDownLatch.await(1L, TimeUnit.MINUTES);
                PLog.logI("LDNetPing", "LDNetPing: latch result:" + await, "0");
                return;
            } catch (InterruptedException unused) {
                return;
            }
        }
        b bVar = new b(str);
        StringBuilder sb = new StringBuilder((int) TDnsSourceType.kDSourceProxy);
        String e = e(bVar, z);
        if (Pattern.compile("(?<=from ).*(?=: icmp_seq=1 ttl=)").matcher(e).find()) {
            Logger.logI("LDNetPing", "status" + e, "0");
            sb.append("\t");
            sb.append(e);
        } else if (l.m(e) == 0) {
            sb.append("unknown host or network error");
        } else {
            sb.append("timeout");
        }
        this.f18352a.s(com.xunmeng.pinduoduo.network_diagnose.a.b.a(str, sb.toString()));
    }

    public String c(PingResponse pingResponse) {
        if (pingResponse == null) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("host:");
        sb.append(pingResponse.getHost());
        sb.append("\n");
        String ip = pingResponse.getIp();
        List<PingResponse.CommPingItem> items = pingResponse.getItems();
        if (items == null || items.isEmpty()) {
            return com.pushsdk.a.d;
        }
        Iterator V = l.V(items);
        while (V.hasNext()) {
            PingResponse.CommPingItem commPingItem = (PingResponse.CommPingItem) V.next();
            sb.append(ip);
            sb.append("\tseq:");
            sb.append(commPingItem.getSeq());
            sb.append("\tttl:");
            sb.append(commPingItem.getTtl());
            sb.append("\tcost:");
            sb.append(commPingItem.getCost());
            sb.append("ms\trtt:");
            sb.append(commPingItem.getRtt());
            sb.append("ms\terr:");
            sb.append(commPingItem.getErr());
            sb.append("\n");
        }
        return sb.toString();
    }

    public f(a aVar, int i) {
        this.f18352a = aVar;
        this.d = i;
    }
}
