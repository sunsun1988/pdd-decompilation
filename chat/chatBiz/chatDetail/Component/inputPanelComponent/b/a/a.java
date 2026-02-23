package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a;

import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.api.TitanApiRequest;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.foundation.utils.n;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.aa;
import okhttp3.af;
import okhttp3.ag;
import okhttp3.ah;
import okio.u;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedBlockingQueue<List<Byte>> f9816a;
    public final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a b;
    public volatile boolean c = true;
    public volatile String d = com.pushsdk.a.d;
    public volatile Integer e;
    public volatile boolean f;
    private RunnableC0522a o;
    private AtomicInteger p;
    private String q;
    private String r;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a.a$4  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass4 extends CMTCallback<JsonObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f9818a;
        final /* synthetic */ CountDownLatch b;
        final /* synthetic */ boolean c;

        AnonymousClass4(boolean z, CountDownLatch countDownLatch, boolean z2) {
            this.f9818a = z;
            this.b = countDownLatch;
            this.c = z2;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: e */
        public void onResponseSuccess(int i, JsonObject jsonObject) {
            String str;
            int i2;
            String str2;
            int i3;
            boolean z;
            try {
                boolean z2 = false;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072TQ\u0005\u0007%s", "0", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject));
                JsonElement jsonElement = (JsonElement) m.b.a(jsonObject).g(c.f9821a).b();
                if (jsonElement != null && jsonElement.isJsonPrimitive()) {
                    str = jsonElement.getAsString();
                } else {
                    str = com.pushsdk.a.d;
                }
                if (this.f9818a) {
                    if (!TextUtils.isEmpty(str)) {
                        a.this.d = str;
                    }
                    this.b.countDown();
                }
                if (!str.equals(a.this.d)) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072Uq", "0");
                    return;
                }
                JsonElement jsonElement2 = (JsonElement) m.b.a(jsonObject).g(d.f9822a).b();
                JsonElement jsonElement3 = (JsonElement) m.b.a(jsonObject).g(e.f9823a).b();
                JsonElement jsonElement4 = (JsonElement) m.b.a(jsonObject).g(f.f9824a).b();
                JsonElement jsonElement5 = (JsonElement) m.b.a(jsonObject).g(g.f9825a).b();
                int i4 = -1;
                if (jsonElement2 != null && jsonElement2.isJsonPrimitive()) {
                    i2 = jsonElement2.getAsInt();
                } else {
                    i2 = 0;
                }
                if (jsonElement3 != null && jsonElement3.isJsonPrimitive()) {
                    str2 = jsonElement3.getAsString();
                } else {
                    str2 = com.pushsdk.a.d;
                }
                if (jsonElement4 != null && jsonElement4.isJsonPrimitive()) {
                    i3 = jsonElement4.getAsInt();
                } else {
                    i3 = Integer.MIN_VALUE;
                }
                if (jsonElement5 != null && jsonElement5.isJsonPrimitive()) {
                    i4 = jsonElement5.getAsInt();
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072Ur\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i2), str2.replaceAll(".", "*"), Integer.valueOf(i4), Integer.valueOf(i3));
                if (i2 > a.this.e.intValue()) {
                    a.this.e = Integer.valueOf(i2);
                    com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a aVar = a.this.b;
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i3 > Integer.MIN_VALUE && i3 < 0) {
                        z2 = true;
                    }
                    aVar.c(z, z2, str2);
                }
            } catch (Exception e) {
                if (this.c) {
                    a.this.b.c(true, true, com.pushsdk.a.d);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072VX", "0");
                }
                PLog.e("ASRTask", "recognize response parse error, message is: ", e);
                a.m(e);
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            super.onFailure(exc);
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072WT", "0", Log.getStackTraceString(exc));
            if (this.c) {
                a.this.b.c(true, true, com.pushsdk.a.d);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072Xp", "0");
            }
            if (this.f9818a) {
                this.b.countDown();
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            String error_msg;
            super.onResponseError(i, httpError);
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(i);
            if (httpError == null) {
                error_msg = com.pushsdk.a.d;
            } else {
                error_msg = httpError.getError_msg();
            }
            objArr[1] = error_msg;
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072Wo\u0005\u0007%s\u0005\u0007%s", "0", objArr);
            if (this.c) {
                a.this.b.c(true, true, com.pushsdk.a.d);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072Wp", "0");
            }
            if (this.f9818a) {
                this.b.countDown();
            }
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    private class RunnableC0522a implements Runnable {
        private RunnableC0522a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            List<Byte> take;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Um", "0");
            while (a.this.f && !Thread.currentThread().isInterrupted()) {
                try {
                    take = a.this.f9816a.take();
                } catch (Exception e) {
                    PLog.e("ASRTask", "asr task exception, error message is ", e);
                    a.m(e);
                }
                if (com.xunmeng.pinduoduo.chat.base.c.b.b(take)) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072Un", "0");
                    break;
                } else if (take.size() == 1) {
                    a.this.f9816a.clear();
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072Ut", "0");
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072Uu", "0");
                    a.this.j(new ArrayList(), a.this.c);
                    a.this.c = true;
                } else {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072Uv\u0005\u0007%s", "0", Integer.valueOf(take.size()));
                    a aVar = a.this;
                    aVar.j(take, aVar.c);
                    a.this.c = false;
                }
            }
            a.this.f9816a.clear();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072US", "0");
        }
    }

    public void i() {
        this.f = true;
        this.e = 0;
        if (this.o == null) {
            this.o = new RunnableC0522a();
            ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "ASRTask#startRecord", this.o);
        }
    }

    public void l() {
        this.o = null;
        this.d = com.pushsdk.a.d;
        this.f = false;
        this.c = true;
        this.e = 0;
        m.a(this.p, b.f9820a);
    }

    public static void m(Exception exc) {
        HashMap hashMap = new HashMap(2);
        l.I(hashMap, "errorStack", Log.getStackTraceString(exc));
        com.xunmeng.pinduoduo.common.track.a.a().c(NewBaseApplication.getContext()).e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30007")).d(24).g(hashMap).l();
    }

    private void s(final List<Byte> list, boolean z) {
        String str;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        int andIncrement = this.p.getAndIncrement();
        HashMap<String, String> b = com.xunmeng.pinduoduo.aj.c.b();
        if (z) {
            str = com.pushsdk.a.d;
        } else {
            str = this.d;
        }
        l.K(b, "vttid", str);
        l.K(b, "sequence", String.valueOf(andIncrement));
        l.K(b, Consts.DURATION, String.valueOf(100));
        l.K(b, "mallid", this.r);
        l.K(b, "appid", this.q);
        ag agVar = new ag() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a.a.3
            @Override // okhttp3.ag
            public aa a() {
                return aa.b(TitanApiRequest.OCTET_STREAM);
            }

            @Override // okhttp3.ag
            public long b() {
                return l.u(list);
            }

            @Override // okhttp3.ag
            public void c(okio.d dVar) throws IOException {
                if (list.isEmpty()) {
                    return;
                }
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a.this.k(list));
                u f = okio.m.f(byteArrayInputStream);
                okio.c cVar = new okio.c();
                while (true) {
                    long g = f.g(cVar, 2048L);
                    if (g != -1) {
                        dVar.d(cVar, g);
                    } else {
                        byteArrayInputStream.close();
                        f.close();
                        cVar.close();
                        dVar.close();
                        return;
                    }
                }
            }
        };
        if (com.xunmeng.pinduoduo.chat.base.c.b.b(list)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072TT\u0005\u0007%s", "0", Integer.valueOf(andIncrement));
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Uo\u0005\u0007%s", "0", Integer.valueOf(andIncrement));
        }
        HttpCall.get().url(n.p()).method("POST").header(b).requestBody(agVar).callback(new AnonymousClass4(z, countDownLatch, com.xunmeng.pinduoduo.chat.base.c.b.b(list))).callbackOnMain(false).build().execute();
        if (z) {
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                m(e);
            }
        }
    }

    public void g(String str, String str2) {
        this.q = str2;
        this.r = str;
    }

    public void h() {
        this.p = new AtomicInteger(1);
    }

    public a(LinkedBlockingQueue<List<Byte>> linkedBlockingQueue, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a aVar) {
        this.f9816a = linkedBlockingQueue;
        this.b = aVar;
    }

    public void j(final List<Byte> list, final boolean z) {
        String str;
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_asr_enable_check_vttid_6350", true) && !z && TextUtils.isEmpty(this.d)) {
            return;
        }
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_enable_new_asr_request_6590", true)) {
            s(list, z);
            return;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        int andIncrement = this.p.getAndIncrement();
        af.a l = new af.a().l(n.p());
        if (z) {
            str = com.pushsdk.a.d;
        } else {
            str = this.d;
        }
        af.a o = l.o("vttid", str).o("sequence", String.valueOf(andIncrement)).o(Consts.DURATION, String.valueOf(100)).o("mallid", this.r).o("appid", this.q);
        HashMap<String, String> b = com.xunmeng.pinduoduo.aj.c.b();
        if (!b.isEmpty()) {
            for (String str2 : b.keySet()) {
                o.o(str2, (String) l.L(b, str2));
            }
        }
        if (com.xunmeng.pinduoduo.chat.base.c.b.b(list)) {
            o.u("end_request");
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072TT\u0005\u0007%s", "0", Integer.valueOf(andIncrement));
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Uo\u0005\u0007%s", "0", Integer.valueOf(andIncrement));
        }
        com.xunmeng.pinduoduo.basekit.http.manager.b.n().k().aQ(o.s(new ag() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a.a.1
            @Override // okhttp3.ag
            public aa a() {
                return aa.b(TitanApiRequest.OCTET_STREAM);
            }

            @Override // okhttp3.ag
            public long b() {
                return l.u(list);
            }

            @Override // okhttp3.ag
            public void c(okio.d dVar) throws IOException {
                if (list.isEmpty()) {
                    return;
                }
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a.this.k(list));
                u f = okio.m.f(byteArrayInputStream);
                okio.c cVar = new okio.c();
                while (true) {
                    long g = f.g(cVar, 2048L);
                    if (g != -1) {
                        dVar.d(cVar, g);
                    } else {
                        byteArrayInputStream.close();
                        f.close();
                        cVar.close();
                        dVar.close();
                        return;
                    }
                }
            }
        }).y()).enqueue(new okhttp3.g() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a.a.2
            @Override // okhttp3.g
            public void f(okhttp3.f fVar, IOException iOException) {
                PLog.e("ASRTask", "request recognize failed, error message is: ", iOException);
                if (fVar.request() != null && l.R("end_request", fVar.request().q())) {
                    a.this.b.c(true, true, com.pushsdk.a.d);
                }
                if (z) {
                    countDownLatch.countDown();
                }
            }

            @Override // okhttp3.g
            public void g(okhttp3.f fVar, ah ahVar) {
                JsonObject jsonObject;
                boolean z2;
                String str3;
                int i;
                String str4;
                int i2;
                boolean z3;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072TP", "0");
                try {
                    jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(ahVar.x().l(), JsonObject.class);
                    z2 = false;
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072TQ\u0005\u0007%s", "0", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject));
                    JsonElement jsonElement = jsonObject.get("vttId");
                    if (jsonElement != null && jsonElement.isJsonPrimitive()) {
                        str3 = jsonElement.getAsString();
                    } else {
                        str3 = com.pushsdk.a.d;
                    }
                    if (z) {
                        if (!TextUtils.isEmpty(str3)) {
                            a.this.d = str3;
                        }
                        countDownLatch.countDown();
                    }
                } catch (Exception e) {
                    if (fVar.request() != null && l.R("end_request", fVar.request().q())) {
                        a.this.b.c(true, true, com.pushsdk.a.d);
                    }
                    PLog.e("ASRTask", "recognize response parse error, message is: ", e);
                    a.m(e);
                }
                if (!str3.equals(a.this.d)) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072Uq", "0");
                    ahVar.close();
                    return;
                }
                JsonElement jsonElement2 = jsonObject.get("sequence");
                JsonElement jsonElement3 = jsonObject.get(PayChannel.IconContentVO.TYPE_TEXT);
                JsonElement jsonElement4 = jsonObject.get("sentence_id");
                JsonElement jsonElement5 = jsonObject.get("over");
                int i3 = -1;
                if (jsonElement2 != null && jsonElement2.isJsonPrimitive()) {
                    i = jsonElement2.getAsInt();
                } else {
                    i = 0;
                }
                if (jsonElement3 != null && jsonElement3.isJsonPrimitive()) {
                    str4 = jsonElement3.getAsString();
                } else {
                    str4 = com.pushsdk.a.d;
                }
                if (jsonElement4 != null && jsonElement4.isJsonPrimitive()) {
                    i2 = jsonElement4.getAsInt();
                } else {
                    i2 = Integer.MIN_VALUE;
                }
                if (jsonElement5 != null && jsonElement5.isJsonPrimitive()) {
                    i3 = jsonElement5.getAsInt();
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072Ur\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), str4.replaceAll(".", "*"), Integer.valueOf(i3), Integer.valueOf(i2));
                if (i > a.this.e.intValue()) {
                    a.this.e = Integer.valueOf(i);
                    com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a aVar = a.this.b;
                    if (i3 == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (i2 > Integer.MIN_VALUE && i2 < 0) {
                        z2 = true;
                    }
                    aVar.c(z3, z2, str4);
                }
                ahVar.close();
            }
        });
        if (z) {
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                m(e);
            }
        }
    }

    public byte[] k(List<Byte> list) {
        if (com.xunmeng.pinduoduo.chat.base.c.b.b(list)) {
            return null;
        }
        int u = l.u(list);
        byte[] bArr = new byte[u];
        for (int i = 0; i < u; i++) {
            bArr[i] = p.f((Byte) l.y(list, i));
        }
        return bArr;
    }
}
