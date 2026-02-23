package com.xunmeng.pinduoduo.download.jsapi;

import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.aimi.android.hybrid.f.c;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback;
import com.xunmeng.basiccomponent.irisinterface.downloader.c;
import com.xunmeng.basiccomponent.irisinterface.downloader.d;
import com.xunmeng.basiccomponent.irisinterface.downloader.e;
import com.xunmeng.basiccomponent.irisinterface.downloader.f;
import com.xunmeng.basiccomponent.irisinterface.downloader.g;
import com.xunmeng.basiccomponent.irisinterface.downloader.h;
import com.xunmeng.basiccomponent.irisinterface.downloader.i;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class JSDownloader extends c {
    public ConcurrentHashMap<String, a> b = new ConcurrentHashMap<>();
    public ConcurrentHashMap<String, com.xunmeng.basiccomponent.irisinterface.downloader.a<d>> c = new ConcurrentHashMap<>();
    private CopyOnWriteArrayList<String> d = new CopyOnWriteArrayList<>();

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    static class a {
        private final h c;
        private AtomicInteger d = new AtomicInteger();

        public int a() {
            return this.d.incrementAndGet();
        }

        public void b() {
            this.c.e();
        }

        public a(h hVar) {
            this.c = hVar;
        }
    }

    private String a(String str) {
        if (!str.startsWith("/")) {
            StringBuilder sb = new StringBuilder();
            sb.append(a());
            if (TextUtils.isEmpty(str)) {
                str = a();
            } else {
                sb.append("/");
                sb.append(str);
                str = sb.toString();
            }
            PLog.logI("JSDownloader", "final filepath:" + str, "0");
        }
        return str;
    }

    public JSONArray a(List<String> list) {
        JSONArray jSONArray = new JSONArray();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            jSONArray.put((String) V.next());
        }
        return jSONArray;
    }

    @JsInterface
    public void batchDownload(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        PLog.logI("JSDownloader", "batchDownload request:" + bridgeRequest.toString(), "0");
        JSONArray optJSONArray = bridgeRequest.optJSONArray("urls");
        ArrayList arrayList = new ArrayList();
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                arrayList.add(optJSONArray.getString(i));
            }
        }
        String a2 = a(bridgeRequest.optString("save_dir", com.pushsdk.a.d));
        boolean z = true;
        if (bridgeRequest.optInt("only_wifi", 0) != 1) {
            z = false;
        }
        boolean optBoolean = bridgeRequest.optBoolean("auto_cancel", false);
        final ICommonCallBack<JSONObject> optBridgeCallback = bridgeRequest.optBridgeCallback("progress_receiver");
        final ICommonCallBack<JSONObject> optBridgeCallback2 = bridgeRequest.optBridgeCallback("complete_receiver");
        h b = f.a().b(new i.a().a(arrayList).c("JSDownloader").b(a2).d(z).e());
        if (b != null) {
            String o = b.o();
            l.J(this.b, o, new a(b));
            if (optBoolean) {
                this.d.add(o);
            }
            b.n(new g() { // from class: com.xunmeng.pinduoduo.download.jsapi.JSDownloader.2
                @Override // com.xunmeng.basiccomponent.irisinterface.downloader.g
                public void b(String str, List<String> list, List<String> list2) {
                    if (optBridgeCallback2 == null) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00073iQ", "0");
                        JSDownloader.this.b.remove(str);
                        return;
                    }
                    if (((a) l.g(JSDownloader.this.b, str)) != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("tid", str);
                            jSONObject2.put("success_urls", JSDownloader.this.a(list));
                            jSONObject2.put("failure_urls", JSDownloader.this.a(list2));
                            jSONObject.put("result", jSONObject2);
                            PLog.logI("JSDownloader", "batchDownload: bunch download: complete:" + jSONObject.toString(), "0");
                            optBridgeCallback2.invoke(0, jSONObject);
                        } catch (JSONException e) {
                            PLog.logI("JSDownloader", "batchDownload: make result json error. e:" + e.getMessage(), "0");
                            optBridgeCallback2.invoke(60000, null);
                        }
                    } else {
                        PLog.logI("JSDownloader", "batchDownload: onProgress get multi info error. taskId:" + str + " info is null.", "0");
                        optBridgeCallback2.invoke(60000, null);
                    }
                    JSDownloader.this.b.remove(str);
                }

                @Override // com.xunmeng.basiccomponent.irisinterface.downloader.g
                public void c(String str, d dVar, int i2, int i3) {
                    if (optBridgeCallback == null) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00073j7", "0");
                        return;
                    }
                    a aVar = (a) l.g(JSDownloader.this.b, str);
                    if (aVar != null) {
                        if (dVar.f == 8) {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("tid", str);
                                jSONObject2.put("success_task_count", aVar.a());
                                jSONObject2.put("total_task_count", i3);
                                jSONObject.put("result", jSONObject2);
                                PLog.logI("JSDownloader", "bunch download onprogress:" + jSONObject.toString(), "0");
                                optBridgeCallback.invoke(0, jSONObject);
                                return;
                            } catch (JSONException e) {
                                PLog.logI("JSDownloader", "make result json error. e:" + e.getMessage(), "0");
                                return;
                            }
                        }
                        String str2 = dVar.b;
                        PLog.logI("JSDownloader", "task" + str + " one task download failed, urls:" + str2, "0");
                        return;
                    }
                    PLog.logI("JSDownloader", "onProgress get multi info error. taskId:" + str + " info is null.", "0");
                }
            });
            if (!TextUtils.isEmpty(o)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("tid", o);
                iCommonCallBack.invoke(0, jSONObject);
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073jr", "0");
            iCommonCallBack.invoke(60000, null);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073js", "0");
        iCommonCallBack.invoke(60000, null);
    }

    @JsInterface
    public void cancel(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        a aVar;
        PLog.logI("JSDownloader", "cancel request:" + bridgeRequest.toString(), "0");
        String optString = bridgeRequest.optString("tid", com.pushsdk.a.d);
        boolean z = true;
        if (this.c.containsKey(optString)) {
            com.xunmeng.basiccomponent.irisinterface.downloader.a aVar2 = (com.xunmeng.basiccomponent.irisinterface.downloader.a) l.g(this.c, optString);
            if (aVar2 != null) {
                aVar2.e();
                this.c.remove(optString);
                PLog.logI("JSDownloader", "cancel task:" + optString, "0");
            }
            z = false;
        } else {
            if (this.b.containsKey(optString) && (aVar = (a) l.g(this.b, optString)) != null) {
                aVar.b();
                this.b.remove(optString);
                PLog.logI("JSDownloader", "cancel task:" + optString, "0");
            }
            z = false;
        }
        this.d.remove(optString);
        if (z) {
            PLog.logI("JSDownloader", "cancel task:" + optString, "0");
            iCommonCallBack.invoke(0, null);
            return;
        }
        PLog.logI("JSDownloader", "cancel failed, not found task: " + optString, "0");
        iCommonCallBack.invoke(70100, null);
    }

    @JsInterface
    public void download(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        PLog.logI("JSDownloader", "download request：" + bridgeRequest.toString(), "0");
        String optString = bridgeRequest.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
        String optString2 = bridgeRequest.optString("save_name");
        String a2 = a(bridgeRequest.optString("save_dir", com.pushsdk.a.d));
        boolean optBoolean = bridgeRequest.optBoolean("only_wifi", false);
        boolean optBoolean2 = bridgeRequest.optBoolean("auto_cancel", false);
        final ICommonCallBack<JSONObject> optBridgeCallback = bridgeRequest.optBridgeCallback("progress_receiver");
        final ICommonCallBack<JSONObject> optBridgeCallback2 = bridgeRequest.optBridgeCallback("complete_receiver");
        com.xunmeng.basiccomponent.irisinterface.downloader.a<d> c = f.a().c(new c.a().w(optString).A("JSDownloader").y(optString2).x(a2).J(optBoolean).T());
        if (c != null) {
            e d = c.d();
            if (d == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073iS", "0");
                if (iCommonCallBack != null) {
                    iCommonCallBack.invoke(60000, null);
                    return;
                }
                return;
            }
            final String str = d.f2419a;
            l.J(this.c, str, c);
            if (optBoolean2) {
                this.d.add(str);
            }
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("tid", str);
                iCommonCallBack.invoke(0, jSONObject);
            } else {
                PLog.logI("JSDownloader", "download: task id is " + str + " , start failed.", "0");
                iCommonCallBack.invoke(60000, null);
            }
            c.a(new DownloadCallback<d>() { // from class: com.xunmeng.pinduoduo.download.jsapi.JSDownloader.1
                @Override // com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback
                /* renamed from: e */
                public void onCompleted(d dVar) {
                    if (optBridgeCallback2 == null) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00073iR", "0");
                        JSDownloader.this.c.remove(str);
                        return;
                    }
                    if (dVar != null) {
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("tid", str);
                            if (dVar.f == 8) {
                                jSONObject2.put("success", 1);
                                jSONObject2.put("file_path", dVar.c);
                            } else {
                                jSONObject2.put("success", 0);
                                jSONObject2.put(Consts.ERRPR_CODE, dVar.o);
                            }
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("result", jSONObject2);
                            PLog.logI("JSDownloader", "download: onComplete:" + jSONObject3.toString(), "0");
                            optBridgeCallback2.invoke(0, jSONObject3);
                        } catch (JSONException e) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00073j6\u0005\u0007%d\u0005\u0007%s", "0", str, e.getMessage());
                            optBridgeCallback2.invoke(60000, null);
                        }
                    } else {
                        PLog.logI("JSDownloader", "download: task:" + str + " response is null", "0");
                        optBridgeCallback2.invoke(60000, null);
                    }
                    JSDownloader.this.c.remove(str);
                }

                @Override // com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback
                public void onProgress(long j, long j2) {
                    if (optBridgeCallback == null) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00073jq", "0");
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("tid", str);
                        jSONObject3.put("downloaded_size", j);
                        jSONObject3.put("total_size", j2);
                        jSONObject2.put("result", jSONObject3);
                        optBridgeCallback.invoke(0, jSONObject2);
                    } catch (JSONException e) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00073j6\u0005\u0007%d\u0005\u0007%s", "0", str, e.getMessage());
                        optBridgeCallback.invoke(60000, null);
                    }
                }
            });
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073j5", "0");
        iCommonCallBack.invoke(60000, null);
    }

    @Override // com.aimi.android.hybrid.f.c, com.aimi.android.hybrid.f.a
    public void onDestroy() {
        a aVar;
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.d.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (this.c.containsKey(next)) {
                com.xunmeng.basiccomponent.irisinterface.downloader.a aVar2 = (com.xunmeng.basiccomponent.irisinterface.downloader.a) l.g(this.c, next);
                if (aVar2 != null) {
                    aVar2.e();
                    this.c.remove(next);
                    arrayList.add(next);
                    PLog.logI("JSDownloader", "onDestroy:cancel task:" + next, "0");
                }
            } else if (this.b.containsKey(next) && (aVar = (a) l.g(this.b, next)) != null) {
                aVar.b();
                this.b.remove(next);
                arrayList.add(next);
                PLog.logI("JSDownloader", "onDestroy:cancel task:" + next, "0");
            }
        }
        Iterator V = l.V(arrayList);
        while (V.hasNext()) {
            this.d.remove((String) V.next());
        }
    }

    private String a() {
        File parentFile;
        Context context = NewBaseApplication.getContext();
        if (context != null && (parentFile = l.E(context).getParentFile()) != null) {
            return parentFile.getAbsolutePath();
        }
        return com.pushsdk.a.d;
    }
}
