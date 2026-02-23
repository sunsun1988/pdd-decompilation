package com.xunmeng.pinduoduo.app_widget;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.ModuleService;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class WidgetClickObserver implements com.xunmeng.pinduoduo.ax.a, ModuleService {
    public static com.android.efix.a efixTag;

    @Override // com.xunmeng.pinduoduo.ax.a
    public void onBizJump(String str, Intent intent, Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{str, intent, map}, this, efixTag, false, 20856).f1422a) {
            return;
        }
        final String f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "source_widget_id");
        final Bundle n = com.xunmeng.pinduoduo.aop_defensor.j.n(intent);
        Logger.logI("Pdd.WidgetClickObserver", "onBizJump, sourceWidgetId: " + f + ", forwardId: " + str, "0");
        if (!TextUtils.isEmpty(f)) {
            try {
                ThreadPool.getInstance().ioTask(ThreadBiz.CS, "after_click_jump", new Runnable(f, n) { // from class: com.xunmeng.pinduoduo.app_widget.i

                    /* renamed from: a  reason: collision with root package name */
                    private final String f8020a;
                    private final Bundle b;

                    @Override // java.lang.Runnable
                    public void run() {
                        j.a().e(NewBaseApplication.getContext(), this.f8020a, this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f8020a = f;
                        this.b = n;
                    }
                });
            } catch (Exception e) {
                Logger.e("Pdd.WidgetClickObserver", "invoke widget after click jump error: " + l.s(e), e);
            }
        }
    }
}
