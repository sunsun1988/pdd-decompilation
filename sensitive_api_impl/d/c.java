package com.xunmeng.pinduoduo.sensitive_api_impl.d;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f20585a = new c();
    public final a<String> b = new a<>("sensitive_api.empty_android_ids_6010", String.class, "[\n  \"0000000000000000\"\n]");
    public final a<String> c = new a<>("sensitive_api.get_app_list_on_bg_callers_6380", String.class, "[\"com.xunmeng.pinduoduo.secure.lvm.InfoCollectImpl\"]");

    private c() {
        ThreadPool.getInstance().ioTask(ThreadBiz.SA, "SAConfigManager#init", new Runnable() { // from class: com.xunmeng.pinduoduo.sensitive_api_impl.d.c.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    c.this.b.a(null);
                    c.this.c.a(null);
                } catch (Throwable th) {
                    Logger.e("SAConfigManager", th);
                }
            }
        });
    }

    public boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        Object[] array = this.b.b().toArray();
        if (array != null) {
            for (Object obj : array) {
                if (TextUtils.equals((String) obj, str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
