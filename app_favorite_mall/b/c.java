package com.xunmeng.pinduoduo.app_favorite_mall.b;

import com.aimi.android.common.mvp.MvpBasePresenter;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface c {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a extends MvpBasePresenter<b> {
        void a(Object obj, boolean z, boolean z2);

        void b(Object obj);

        void c(Object obj);

        boolean d(com.xunmeng.pinduoduo.app_favorite_mall.entity.a aVar);

        void e(boolean z);

        void f(String str);

        String g();

        void h();
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface b extends com.xunmeng.pinduoduo.ao.b<com.xunmeng.pinduoduo.app_favorite_mall.entity.a> {
        boolean u();

        void v(com.xunmeng.pinduoduo.app_favorite_mall.entity.a aVar);

        void y(int i, HttpError httpError);
    }
}
