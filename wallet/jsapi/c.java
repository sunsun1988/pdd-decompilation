package com.xunmeng.pinduoduo.wallet.jsapi;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface c {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface a {
        void onResult(d dVar);
    }

    boolean b();

    int c();

    void d(FragmentActivity fragmentActivity, JSONObject jSONObject);

    void e(Fragment fragment, JSONObject jSONObject);

    void f(int i, int i2, Intent intent);

    boolean g();

    boolean h(Bundle bundle);
}
