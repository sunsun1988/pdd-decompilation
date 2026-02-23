package com.xunmeng.pinduoduo.app_widget.network;

import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.C$Gson$Types;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_widget.network.Response;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class a<T extends Response> {
    public abstract void b(int i, T t);

    public abstract void c(int i, HttpError httpError);

    private Type e(Class cls) {
        try {
            Type genericSuperclass = cls.getGenericSuperclass();
            if (genericSuperclass instanceof ParameterizedType) {
                Type f = C$Gson$Types.f(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
                Logger.logD("BizCallback", "type = %s", "0", f);
                return f;
            }
            throw new RuntimeException("Missing type parameter.");
        } catch (Exception e) {
            Logger.e("BizCallback", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(String str, final int i) {
        final T t;
        final HttpError httpError = null;
        try {
            t = a(str);
        } catch (Throwable th) {
            Logger.e("BizCallback", th);
            ThreadPool.getInstance().getMainHandler(ThreadBiz.CS).post("BizCallback#onResponse", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.network.a.1
                @Override // java.lang.Runnable
                public void run() {
                    a.this.c(i, null);
                }
            });
            t = null;
        }
        if (t != null) {
            httpError = new HttpError();
            httpError.setError_code(t.getErrorCode());
            httpError.setError_msg(t.getErrorMsg());
        }
        if (t != null) {
            try {
                if (t.isSuccess() && t.getResult() != null) {
                    ThreadPool.getInstance().getMainHandler(ThreadBiz.CS).post("BizCallback#onResponse", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.network.a.3
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public void run() {
                            a.this.b(i, t);
                        }
                    });
                }
            } catch (Throwable th2) {
                Logger.e("BizCallback", th2);
                ThreadPool.getInstance().getMainHandler(ThreadBiz.CS).post("BizCallback#onResponse", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.network.a.4
                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.c(i, httpError);
                    }
                });
                return;
            }
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.CS).post("BizCallback#onResponse", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.network.a.2
            @Override // java.lang.Runnable
            public void run() {
                a.this.c(i, httpError);
            }
        });
    }

    private T a(String str) throws Throwable {
        Type e = e(getClass());
        if (e == null) {
            return null;
        }
        try {
            return (T) b.b.fromJson(str, e);
        } catch (JsonSyntaxException e2) {
            Logger.e("BizCallback", e2);
            throw e2;
        }
    }
}
