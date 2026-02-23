package com.xunmeng.pinduoduo.album.plugin.support.album;

import android.content.Context;
import com.xunmeng.effect.kirby.a;
import com.xunmeng.effect.kirby.b;
import com.xunmeng.effect_core_api.foundation.d;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class EKirbyJniService {
    private static final String TAG = "EKirbyJniService";
    private b kirbyGlProcessorJniService;

    public EKirbyJniService(Context context, String str) {
        this.kirbyGlProcessorJniService = new a(context, str);
    }

    public int getKirbySDKVersion() {
        d.a().LOG().e(TAG, "getKirbySDKVersion");
        return this.kirbyGlProcessorJniService.a();
    }

    public void setBizType(String str) {
        d.a().LOG().f(TAG, "setBizType %s", str);
    }
}
