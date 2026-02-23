package com.xunmeng.pinduoduo.arch.foundation.internal;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.album.plugin.support.base.EBizType;
import com.xunmeng.pinduoduo.arch.foundation.concurrent.Valuable;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class p implements com.xunmeng.pinduoduo.arch.foundation.a {
    protected Valuable<String> C;

    @Override // com.xunmeng.pinduoduo.arch.foundation.a
    public String k() {
        try {
            String str = this.C.get();
            if (!TextUtils.isEmpty(str)) {
                if (!EBizType.UNKNOWN_BIZCODE.equals(str)) {
                    return str;
                }
            }
        } catch (Throwable unused) {
        }
        return EBizType.UNKNOWN_BIZCODE;
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a
    public Valuable<String> j() {
        return this.C;
    }
}
