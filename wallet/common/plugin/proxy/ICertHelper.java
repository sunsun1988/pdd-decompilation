package com.xunmeng.pinduoduo.wallet.common.plugin.proxy;

import android.arch.lifecycle.Observer;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface ICertHelper {
    void createKeyPair(String str, Observer<String> observer);

    void deleteLocalCert(String str, boolean z);

    String getLocalCertIndex();

    void updateLocalCertIndex(Object obj, String str);
}
