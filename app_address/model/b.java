package com.xunmeng.pinduoduo.app_address.model;

import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.pinduoduo.entity.AddressEntity;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final b f6807a = new b();
    }

    public void b(Object obj, CMTCallback<List<AddressEntity>> cMTCallback) {
        HttpCall.get().method("GET").tag(obj).url(com.xunmeng.pinduoduo.t.a.g()).header(com.xunmeng.pinduoduo.t.a.c()).callback(cMTCallback).build().execute();
    }

    private b() {
    }

    public static b a() {
        return a.f6807a;
    }
}
