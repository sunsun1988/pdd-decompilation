package com.xunmeng.pinduoduo.web.meepo.event;

import com.xunmeng.pinduoduo.meepo.core.base.c;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface OnWebNetToolStartReloadEvent extends c {
    void onReceivedErrorForReload(int i, String str, String str2);

    void onReloadUrl(String str);
}
