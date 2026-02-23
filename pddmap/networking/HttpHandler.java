package com.xunmeng.pinduoduo.pddmap.networking;

import java.io.IOException;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class HttpHandler {

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void onCancel();

        void onFailure(IOException iOException);

        void onResponse(int i, byte[] bArr);
    }

    public abstract void cancelRequest(Object obj);

    public abstract String configUrl(String str, boolean z);

    public abstract Object startRequest(String str, a aVar, boolean z);

    public abstract Object startYmlRequest(String str, HashMap<String, String> hashMap, HashMap<String, String> hashMap2, a aVar);
}
