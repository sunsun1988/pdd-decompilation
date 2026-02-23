package com.xunmeng.pinduoduo.social.mall.b;

import android.content.Context;
import com.xunmeng.pinduoduo.social.mall.entity.MallMomentData;
import com.xunmeng.pinduoduo.social.mall.entity.MallMomentListData;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface a {
    void a(Object obj, String str, ModuleServiceCallback<MallMomentListData> moduleServiceCallback);

    void b(Object obj, String str, ModuleServiceCallback<MallMomentData> moduleServiceCallback);

    void c(Context context, String str, String str2, int i, int i2, ModuleServiceCallback<String> moduleServiceCallback);

    void d(Context context, String str, String str2, ModuleServiceCallback<String> moduleServiceCallback);

    void e(Context context, String str, int i, ModuleServiceCallback<String> moduleServiceCallback);

    void f(Context context, String str, int i, ModuleServiceCallback<String> moduleServiceCallback);

    void g(Object obj, String str, ModuleServiceCallback<MallMomentListData> moduleServiceCallback);
}
