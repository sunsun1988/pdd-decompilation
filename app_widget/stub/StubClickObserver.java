package com.xunmeng.pinduoduo.app_widget.stub;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_widget.utils.p;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.ModuleService;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class StubClickObserver implements com.xunmeng.pinduoduo.ax.a, ModuleService {
    public static com.android.efix.a efixTag;

    @Override // com.xunmeng.pinduoduo.ax.a
    public void onBizJump(String str, Intent intent, Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{str, intent, map}, this, efixTag, false, 20863).f1422a) {
            return;
        }
        final String f = j.f(intent, "source_widget_id");
        final Bundle n = j.n(intent);
        Logger.logI("Pdd.StubClickObserver", "onBizJump, sourceWidgetId: " + f + ", forwardId: " + str, "0");
        if (!TextUtils.isEmpty(f)) {
            try {
                ThreadPool.getInstance().computeTask(ThreadBiz.CS, "StubClickObserver#onBizJump", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.stub.StubClickObserver.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f8036a;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (com.android.efix.d.c(new Object[0], this, f8036a, false, 20858).f1422a) {
                            return;
                        }
                        p.f(f, n);
                    }
                });
            } catch (Exception e) {
                Logger.e("Pdd.StubClickObserver", "invoke stub after click jump error: " + l.s(e), e);
            }
        }
    }
}
