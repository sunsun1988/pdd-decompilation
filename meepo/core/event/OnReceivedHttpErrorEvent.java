package com.xunmeng.pinduoduo.meepo.core.event;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.xunmeng.pinduoduo.meepo.core.base.c;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface OnReceivedHttpErrorEvent extends c {
    void onReceivedHttpError(WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse);
}
