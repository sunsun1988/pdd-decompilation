package com.xunmeng.pinduoduo.wallet.jsapi.a;

import android.app.Activity;
import android.content.Intent;
import android.support.v4.app.FragmentActivity;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.wallet.common.patternlock.CheckResultCallback;
import com.xunmeng.pinduoduo.wallet.jsapi.c;
import com.xunmeng.pinduoduo.wallet.patternlock.PatternLockHelper;
import com.xunmeng.pinduoduo.wallet.patternlock.PatternLockParamsData;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g extends b {

    /* renamed from: a  reason: collision with root package name */
    public Activity f25719a;

    @Override // com.xunmeng.pinduoduo.wallet.jsapi.a.b, com.xunmeng.pinduoduo.wallet.jsapi.c
    public void d(FragmentActivity fragmentActivity, JSONObject jSONObject) {
        FragmentActivity fragmentActivity2;
        this.f25719a = fragmentActivity;
        if (PatternLockHelper.initPatternLockValue((PatternLockParamsData) JSONFormatUtils.fromJson(jSONObject, PatternLockParamsData.class))) {
            if (PatternLockHelper.refActivity != null) {
                fragmentActivity2 = PatternLockHelper.refActivity.get();
            } else {
                fragmentActivity2 = null;
            }
            if (fragmentActivity2 != null && !fragmentActivity2.isFinishing()) {
                PatternLockHelper.goCheckPatternLock(fragmentActivity, null, c(), 3);
                return;
            }
            com.xunmeng.pinduoduo.wallet.jsapi.d dVar = new com.xunmeng.pinduoduo.wallet.jsapi.d(this.i);
            dVar.d(false);
            j(dVar);
            return;
        }
        com.xunmeng.pinduoduo.wallet.jsapi.d dVar2 = new com.xunmeng.pinduoduo.wallet.jsapi.d(this.i);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("pattern_lock_status", 0);
        } catch (JSONException e) {
            Logger.e("DDPay.PatternLockService", e);
        }
        dVar2.d(true);
        dVar2.b = jSONObject2.toString();
        PatternLockHelper.notifyEnterWallet(3);
        j(dVar2);
    }

    @Override // com.xunmeng.pinduoduo.wallet.jsapi.a.b, com.xunmeng.pinduoduo.wallet.jsapi.c
    public void f(int i, int i2, Intent intent) {
        PatternLockHelper.handleOnActivityResult(i2, intent, 3, new CheckResultCallback() { // from class: com.xunmeng.pinduoduo.wallet.jsapi.a.g.1
            @Override // com.xunmeng.pinduoduo.wallet.common.patternlock.CheckResultCallback
            public void onFailure() {
                FragmentActivity fragmentActivity;
                if (PatternLockHelper.refActivity != null) {
                    fragmentActivity = PatternLockHelper.refActivity.get();
                } else {
                    fragmentActivity = null;
                }
                if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
                    fragmentActivity.finish();
                    PatternLockHelper.notifyExitWallet(3);
                }
                if (g.this.f25719a != null && !g.this.f25719a.isFinishing()) {
                    g.this.f25719a.finish();
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.patternlock.CheckResultCallback
            public void onSuccess() {
                com.xunmeng.pinduoduo.wallet.jsapi.d dVar = new com.xunmeng.pinduoduo.wallet.jsapi.d(g.this.i);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("pattern_lock_status", 1);
                } catch (JSONException e) {
                    Logger.e("DDPay.PatternLockService", e);
                }
                dVar.d(true);
                dVar.b = jSONObject.toString();
                g.this.j(dVar);
            }
        });
    }

    public g(c.a aVar, String str) {
        super(aVar, str);
    }

    @Override // com.xunmeng.pinduoduo.wallet.jsapi.a.b, com.xunmeng.pinduoduo.wallet.jsapi.c
    public int c() {
        return 10004;
    }

    @Override // com.xunmeng.pinduoduo.wallet.jsapi.a.b, com.xunmeng.pinduoduo.wallet.jsapi.c
    public boolean g() {
        return false;
    }
}
