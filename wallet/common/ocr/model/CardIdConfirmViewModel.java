package com.xunmeng.pinduoduo.wallet.common.ocr.model;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModel;
import com.xunmeng.core.log.Logger;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class CardIdConfirmViewModel extends ViewModel implements Observer<com.xunmeng.pinduoduo.wallet.common.ocr.a.a> {
    private a h = new a();
    private MutableLiveData<Integer> i;
    private MutableLiveData<String> j;
    private MutableLiveData<String> k;
    private WeakReference<Lifecycle> l;

    public void a(Lifecycle lifecycle) {
        this.l = new WeakReference<>(lifecycle);
    }

    public MutableLiveData<Integer> c() {
        if (this.i == null) {
            MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
            this.i = mutableLiveData;
            mutableLiveData.setValue(0);
        }
        return this.i;
    }

    public MutableLiveData<String> d() {
        if (this.j == null) {
            this.j = new MutableLiveData<>();
        }
        return this.j;
    }

    public MutableLiveData<String> e() {
        if (this.k == null) {
            this.k = new MutableLiveData<>();
        }
        return this.k;
    }

    public void f(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.h.f25612a = jSONObject.optString("CARD_IDENTITY_NAME_KEY");
            this.h.h(jSONObject.optString("SCAN_RESULT_KEY"));
            this.h.b = jSONObject.optString("CARD_SOURCE_FILE_PATH_KEY");
            d().setValue(jSONObject.optString("CARD_NO_FILE_KEY"));
            e().setValue(jSONObject.optString("CARD_FILE_KEY"));
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00075HL", "0");
    }

    @Override // android.arch.lifecycle.Observer
    /* renamed from: g */
    public void onChanged(com.xunmeng.pinduoduo.wallet.common.ocr.a.a aVar) {
        Lifecycle lifecycle;
        if (aVar == null) {
            return;
        }
        WeakReference<Lifecycle> weakReference = this.l;
        if (weakReference != null && (lifecycle = weakReference.get()) != null && lifecycle.c().isAtLeast(Lifecycle.State.STARTED)) {
            int i = aVar.b;
            int i2 = 2;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075HN\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(aVar.f25591a), Integer.valueOf(i));
            d().setValue(aVar.e);
            e().setValue(aVar.f);
            if (i == 2) {
                this.h.h(aVar.c);
            } else if (i == 1) {
                this.h.f(aVar.d, aVar.c);
            }
            MutableLiveData<Integer> c = c();
            if (aVar.f25591a) {
                i2 = 3;
            }
            c.setValue(Integer.valueOf(i2));
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00075HM", "0");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.arch.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        this.l = null;
    }

    public a b() {
        return this.h;
    }
}
