package com.xunmeng.pinduoduo.search.viewmodel;

import android.arch.lifecycle.ViewModel;
import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnceValueViewModel extends ViewModel {
    private String c;
    private boolean d = true;

    public String a() {
        if (!TextUtils.isEmpty(this.c) && this.d) {
            this.d = false;
            return this.c;
        }
        return null;
    }

    public void b(String str) {
        this.c = str;
    }
}
