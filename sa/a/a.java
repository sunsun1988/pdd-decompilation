package com.xunmeng.pinduoduo.sa.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements com.xunmeng.pinduoduo.sensitive_api.m.a {

    /* renamed from: a  reason: collision with root package name */
    public final com.xunmeng.pinduoduo.sensitive_api_impl.d.a<String> f20053a = new com.xunmeng.pinduoduo.sensitive_api_impl.d.a<>("sensitive_api.access_album_on_background_list_5610", String.class, "[\n  \"com.xunmeng.pinduoduo.common.screenshot.ScreenshotManagerV2\",\n  \"com.xunmeng.pinduoduo.sensitive_api_impl.storage.ExternalStorage\"\n]");

    public a() {
        ThreadPool.getInstance().ioTask(ThreadBiz.SA, "AccessAlbumInterceptor#init", new Runnable() { // from class: com.xunmeng.pinduoduo.sa.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                a.this.f20053a.a(null);
            }
        });
    }

    private static boolean c() {
        if (!com.xunmeng.pinduoduo.sensitive_api.e.b.c() && !com.xunmeng.pinduoduo.sensitive_api_impl.c.b()) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.m.a
    public boolean b(String str, String str2, String str3) {
        if (com.xunmeng.pinduoduo.sensitive_api_impl.c.O() && !f.b(str3)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Ix\u0005\u0007%s\u0005\u0007%s", "0", str2, str3);
            return true;
        }
        if (c()) {
            if (!com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
                Logger.logE("SAPDD", "before privacy passed,intercept " + str + ",method:" + str2 + ",caller:" + str3, "0");
                return true;
            } else if (!AppUtils.a(NewBaseApplication.getContext())) {
                if (this.f20053a.b().contains(str3)) {
                    if (!com.xunmeng.pinduoduo.sensitive_api_impl.c.r()) {
                        return false;
                    }
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074II\u0005\u0007%s\u0005\u0007%s", "0", str, str3);
                    return true;
                }
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074II\u0005\u0007%s\u0005\u0007%s", "0", str, str3);
                return true;
            }
        }
        return false;
    }
}
