package com.xunmeng.pinduoduo.share.web.subscribe.activity;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.a.a;
import com.xunmeng.pinduoduo.sa.aop.b;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SubscribeForwardActivity extends Activity {

    /* renamed from: a  reason: collision with root package name */
    private static final String f20799a = "com.xunmeng.pinduoduo.share.web.subscribe.activity.SubscribeForwardActivity";

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Uri data = getIntent().getData();
        if (data != null) {
            try {
                if (TextUtils.equals(data.getPath(), "/spi_activity.html")) {
                    data = data.buildUpon().path("/index.html").build();
                }
                Intent intent = new Intent("android.intent.action.VIEW", data);
                intent.setPackage(getPackageName());
                b.a(this, intent, "com.xunmeng.pinduoduo.share.web.subscribe.activity.SubscribeForwardActivity#onCreate");
            } catch (Exception e) {
                Logger.w(f20799a, e);
            }
        }
        finish();
        a.c();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        a.d();
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        a.e();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        a.f();
    }
}
