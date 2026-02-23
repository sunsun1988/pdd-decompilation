package com.xunmeng.pinduoduo.effect.foundation;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import java.io.IOException;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ag implements com.xunmeng.effect_core_api.foundation.f {
    @Override // com.xunmeng.effect_core_api.foundation.f
    public boolean a(String str) {
        return com.xunmeng.pinduoduo.sensitive_api.c.l(str);
    }

    @Override // com.xunmeng.effect_core_api.foundation.f
    public Bitmap b(String str, BitmapFactory.Options options) {
        return com.xunmeng.pinduoduo.sensitive_api.c.o(str, options);
    }

    @Override // com.xunmeng.effect_core_api.foundation.f
    public ExifInterface c(String str) throws IOException {
        return com.xunmeng.pinduoduo.sensitive_api.c.u(str);
    }
}
