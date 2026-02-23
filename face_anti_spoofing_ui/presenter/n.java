package com.xunmeng.pinduoduo.face_anti_spoofing_ui.presenter;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.face_anti_spoofing_ui.presenter.l;
import com.xunmeng.pinduoduo.face_anti_spoofing_ui.util.Result;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class n extends l implements com.xunmeng.pinduoduo.face_anti_spoofing_ui.b.f {
    private com.xunmeng.pinduoduo.faceantispoofing.data.b h;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a extends l.a {
        void onUploadResultSuccess(String str, com.xunmeng.pinduoduo.faceantispoofing.data.b bVar);
    }

    public void c(com.xunmeng.pinduoduo.faceantispoofing.data.b bVar) {
        String str;
        this.h = bVar;
        this.o.i();
        com.xunmeng.pinduoduo.face_anti_spoofing_ui.b.c cVar = this.p;
        if (bVar.f14888a != null) {
            str = bVar.f14888a;
        } else {
            str = com.pushsdk.a.d;
        }
        cVar.c(str, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f() {
        if (this.u != null) {
            this.u.handleShowDialog(20006, Result.NETWORK_ERROR);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(Result result) {
        if (this.u != null) {
            if (result != null) {
                this.u.handleCallbackFailed(result);
            } else {
                this.u.handleShowDialog(20008, Result.CLIENT_ERROR);
            }
        }
    }

    private Result i(int i) {
        Result[] values;
        for (Result result : Result.values()) {
            if (i == result.getCode()) {
                return result;
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.b.f
    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.o.j();
            Logger.logI("FaceAntiSpoofing.ResultManger", "upload file success, url is : " + str, "0");
            if (this.u != null) {
                ((a) this.u).onUploadResultSuccess(str, this.h);
                return;
            }
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073lI", "0");
        com.xunmeng.pinduoduo.face_anti_spoofing_ui.util.g.a("FaceAntiSpoofing.ResultManger#onUrl", new Runnable(this) { // from class: com.xunmeng.pinduoduo.face_anti_spoofing_ui.presenter.p

            /* renamed from: a  reason: collision with root package name */
            private final n f14857a;

            @Override // java.lang.Runnable
            public void run() {
                this.f14857a.f();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14857a = this;
            }
        });
        com.xunmeng.pinduoduo.face_anti_spoofing_ui.util.e.b(10008).l();
    }

    public void e(int i) {
        final Result i2 = i(i);
        com.xunmeng.pinduoduo.face_anti_spoofing_ui.util.e.c(i);
        com.xunmeng.pinduoduo.face_anti_spoofing_ui.util.g.a("FaceAntiSpoofing.ResultManger#onResultFail", new Runnable(this, i2) { // from class: com.xunmeng.pinduoduo.face_anti_spoofing_ui.presenter.o

            /* renamed from: a  reason: collision with root package name */
            private final n f14856a;
            private final Result b;

            @Override // java.lang.Runnable
            public void run() {
                this.f14856a.g(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14856a = this;
                this.b = i2;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.presenter.l
    protected String b() {
        return "FaceAntiSpoofing.ResultManger";
    }

    public n(com.xunmeng.pinduoduo.face_anti_spoofing_ui.presenter.a aVar, a aVar2) {
        super(aVar, aVar2);
    }
}
