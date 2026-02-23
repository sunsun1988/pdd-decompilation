package com.xunmeng.pinduoduo.album.album_algo.service;

import android.os.SystemClock;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.effect_core_api.foundation.o;
import com.xunmeng.pinduoduo.album.album_algo.model.AlgoResponse;
import com.xunmeng.pinduoduo.album.album_algo.service.d;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d implements a {
    public static final String b = com.xunmeng.pinduoduo.album.album_algo.a.a.a("AlbumAlgoService");

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.album.album_algo.service.d$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements g<com.xunmeng.pinduoduo.album.album_algo.model.e> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AlgoServiceStage f6185a;
        final /* synthetic */ com.xunmeng.pinduoduo.album.album_algo.model.a b;
        final /* synthetic */ c c;

        AnonymousClass1(AlgoServiceStage algoServiceStage, com.xunmeng.pinduoduo.album.album_algo.model.a aVar, c cVar) {
            this.f6185a = algoServiceStage;
            this.b = aVar;
            this.c = cVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void h(ArrayList arrayList, int i, String[] strArr, CountDownLatch countDownLatch) {
            String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.z(arrayList, i);
            com.xunmeng.effect_core_api.foundation.d.a().LOG().f(d.b, "start downloadImage: %s", str);
            String absolutePath = new File(com.xunmeng.effect_core_api.foundation.d.a().STORAGE().b(), "album/").getAbsolutePath();
            String b = i.b(str, absolutePath, MD5Utils.digest(str) + ".jpg");
            com.xunmeng.effect_core_api.foundation.d.a().LOG().f(d.b, "download filePath: %s", b);
            strArr[i] = b;
            countDownLatch.countDown();
        }

        @Override // com.xunmeng.pinduoduo.album.album_algo.service.g
        /* renamed from: e */
        public void g(com.xunmeng.pinduoduo.album.album_algo.model.e eVar) {
            com.xunmeng.effect_core_api.foundation.d.a().LOG().f(d.b, "publishEffect onSuccess: %s", eVar);
            this.f6185a.requestEndTime = System.currentTimeMillis();
            AlgoResponse algoResponse = new AlgoResponse();
            if (eVar != null) {
                algoResponse.e(eVar.e);
                this.f6185a.realCode = eVar.e;
                final ArrayList<String> arrayList = eVar.f6184a;
                if (arrayList != null && !arrayList.isEmpty()) {
                    algoResponse.b(true);
                    algoResponse.g(arrayList);
                    this.f6185a.resultSucceed = true;
                    if (this.b.l()) {
                        int v = com.xunmeng.pinduoduo.aop_defensor.l.v(arrayList);
                        final String[] strArr = new String[v];
                        final CountDownLatch countDownLatch = new CountDownLatch(v);
                        this.f6185a.downloadStartTime = System.currentTimeMillis();
                        for (final int i = 0; i < v; i++) {
                            com.xunmeng.effect_core_api.foundation.d.a().THREAD_V2().i(new Runnable(arrayList, i, strArr, countDownLatch) { // from class: com.xunmeng.pinduoduo.album.album_algo.service.e

                                /* renamed from: a  reason: collision with root package name */
                                private final ArrayList f6187a;
                                private final int b;
                                private final String[] c;
                                private final CountDownLatch d;

                                @Override // java.lang.Runnable
                                public void run() {
                                    d.AnonymousClass1.h(this.f6187a, this.b, this.c, this.d);
                                }

                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    this.f6187a = arrayList;
                                    this.b = i;
                                    this.c = strArr;
                                    this.d = countDownLatch;
                                }
                            });
                        }
                        try {
                            countDownLatch.await(30000L, TimeUnit.MILLISECONDS);
                        } catch (InterruptedException e) {
                            com.xunmeng.effect_core_api.foundation.d.a().LOG().m(d.b, "InterruptedException ", e);
                        }
                        this.f6185a.downloadEndTime = System.currentTimeMillis();
                        boolean z = true;
                        for (int i2 = 0; i2 < v; i2++) {
                            z &= com.xunmeng.pinduoduo.aop_defensor.l.G(new File(strArr[0]));
                        }
                        com.xunmeng.effect_core_api.foundation.d.a().LOG().f(d.b, "resultPath success:%s ", Boolean.valueOf(z));
                        algoResponse.b(z);
                        algoResponse.i(Arrays.asList(strArr));
                        this.f6185a.resultSucceed = Boolean.valueOf(z);
                        if (!z) {
                            this.f6185a.errorCode = AlgoResponse.Error.FILE_DOWNLOAD.code;
                        }
                    }
                }
            } else {
                algoResponse.b(false);
                algoResponse.c(AlgoResponse.Error.ALGO_REQUEST);
                this.f6185a.resultSucceed = false;
                this.f6185a.errorCode = AlgoResponse.Error.ALGO_REQUEST.code;
            }
            this.c.a(algoResponse);
            this.f6185a.endTime = System.currentTimeMillis();
            this.f6185a.reportFirstTime(false);
        }

        @Override // com.xunmeng.pinduoduo.album.album_algo.service.g
        public void f(int i, String str, HashMap hashMap) {
            com.xunmeng.effect_core_api.foundation.d.a().LOG().f(d.b, "onError:%s ", str);
            this.f6185a.requestEndTime = System.currentTimeMillis();
            this.f6185a.endTime = System.currentTimeMillis();
            this.f6185a.errorCode = AlgoResponse.Error.ALGO_REQUEST.code;
            this.f6185a.realCode = i;
            this.f6185a.errorMsg = str;
            this.f6185a.resultSucceed = false;
            AlgoResponse algoResponse = new AlgoResponse();
            algoResponse.b(false);
            algoResponse.c(AlgoResponse.Error.ALGO_REQUEST);
            algoResponse.e(i);
            algoResponse.f(str);
            this.c.a(algoResponse);
            this.f6185a.reportFirstTime(false);
        }
    }

    private String d() {
        return "b" + com.xunmeng.effect_core_api.foundation.d.a().APP_TOOLS().k() + StringUtil.get32UUID();
    }

    @Override // com.xunmeng.pinduoduo.album.album_algo.service.a
    public void a(com.xunmeng.pinduoduo.album.album_algo.model.a aVar, c cVar) {
        o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
        String str = b;
        LOG.e(str, "requestServerAlgo start");
        AlgoServiceStage algoServiceStage = new AlgoServiceStage();
        algoServiceStage.type = "AlbumServerAlgo";
        algoServiceStage.startTime = System.currentTimeMillis();
        algoServiceStage.effectName = aVar.g();
        if (aVar.i() == null && TextUtils.isEmpty(aVar.h())) {
            algoServiceStage.endTime = System.currentTimeMillis();
            algoServiceStage.resultSucceed = false;
            algoServiceStage.errorCode = AlgoResponse.Error.PARAMS.code;
            com.xunmeng.effect_core_api.foundation.d.a().LOG().k(str, "downloadImage error", aVar);
            cVar.a(new AlgoResponse(false, AlgoResponse.Error.PARAMS, "params error"));
            algoServiceStage.reportFirstTime(false);
            return;
        }
        String h = aVar.h();
        if (TextUtils.isEmpty(h)) {
            algoServiceStage.uploadStartTime = System.currentTimeMillis();
            boolean c = i.c(aVar.g());
            com.xunmeng.effect_core_api.foundation.d.a().LOG().f(str, "requestServerAlgo useBos: %s", Boolean.valueOf(c));
            h = i.d(aVar.i(), c);
            algoServiceStage.uploadEndTime = System.currentTimeMillis();
        }
        String str2 = h;
        com.xunmeng.effect_core_api.foundation.d.a().LOG().f(str, "requestServerAlgo cdnUrl is: %s", str2);
        if (TextUtils.isEmpty(str2)) {
            algoServiceStage.resultSucceed = false;
            algoServiceStage.endTime = System.currentTimeMillis();
            algoServiceStage.errorCode = AlgoResponse.Error.IMAGE_UPLOAD.code;
            cVar.a(new AlgoResponse(false, AlgoResponse.Error.IMAGE_UPLOAD, "image upload error"));
            algoServiceStage.reportFirstTime(false);
            return;
        }
        algoServiceStage.requestStartTime = System.currentTimeMillis();
        c(str2, aVar.g(), aVar.j(), aVar.k(), new AnonymousClass1(algoServiceStage, aVar, cVar));
    }

    private void c(String str, String str2, boolean z, float[] fArr, final g gVar) {
        com.xunmeng.effect_core_api.foundation.d.a().LOG().e(b, "start publishEffect request ");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("biz_type", 0);
            jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, str);
            jSONObject.put("social_request_id", d());
            if (z) {
                str2 = str2 + "_cover";
            }
            jSONObject.put("play_type", str2);
            JSONArray jSONArray = new JSONArray();
            if (fArr != null) {
                for (float f : fArr) {
                    jSONArray.put(f);
                }
            }
            jSONObject.put("face_info", jSONArray);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("needSkinBalance", "true");
            jSONObject.put("param", jSONObject2);
        } catch (Exception e) {
            com.xunmeng.effect_core_api.foundation.d.a().LOG().m(b, "publishEffect params exception:", e);
        }
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        HttpCall.get().method("POST").url(f.a()).params(jSONObject.toString()).callbackOnMain(false).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.album.album_algo.service.d.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, String str3) {
                String str4;
                long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
                String str5 = d.b;
                Object[] objArr = new Object[3];
                objArr[0] = Long.valueOf(elapsedRealtime2);
                objArr[1] = Integer.valueOf(i);
                if (str3 != null) {
                    str4 = str3;
                } else {
                    str4 = com.pushsdk.a.d;
                }
                objArr[2] = str4;
                LOG.f(str5, "publishEffect::onResponseSuccess: time = %d, code = %s, response = %s", objArr);
                if (!TextUtils.isEmpty(str3)) {
                    com.xunmeng.pinduoduo.album.album_algo.model.e eVar = (com.xunmeng.pinduoduo.album.album_algo.model.e) JSONFormatUtils.fromJson(str3, com.xunmeng.pinduoduo.album.album_algo.model.e.class);
                    if (eVar == null) {
                        gVar.f(i, "response parse error", null);
                        return;
                    } else if (!eVar.d) {
                        gVar.f(eVar.e, eVar.c, null);
                        return;
                    } else {
                        gVar.g(eVar);
                        return;
                    }
                }
                gVar.f(i, "response is empty ", null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                com.xunmeng.effect_core_api.foundation.d.a().LOG().j(d.b, String.valueOf(exc));
                gVar.f(0, String.valueOf(exc), null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
                String str3 = d.b;
                LOG.e(str3, "publishEffect onResponseError: code=" + i + ",err=" + httpError);
                gVar.f(i, String.valueOf(httpError), null);
            }
        }).build().execute();
    }
}
