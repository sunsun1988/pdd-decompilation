package com.xunmeng.pinduoduo.index.a.c;

import android.net.Uri;
import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.index.ui.FirstCategoryFragment;
import com.xunmeng.pinduoduo.index.ui.e;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements com.xunmeng.android_ui.smart_list.business.bottom_recommend.a.b.a {
    private final WeakReference<FirstCategoryFragment> d;
    private final WeakReference<e> e;
    private final com.xunmeng.pinduoduo.index.a.b.e f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(com.xunmeng.android_ui.smart_list.business.bottom_recommend.a.b.b bVar) {
        int i;
        int i2;
        FirstCategoryFragment firstCategoryFragment = this.d.get();
        e eVar = this.e.get();
        if (firstCategoryFragment != null && eVar != null) {
            if (firstCategoryFragment.isAdded() && firstCategoryFragment.isResumed() && firstCategoryFragment.hasBecomeVisible()) {
                if (this.f.a() || !TextUtils.equals(bVar.c(), com.xunmeng.android_ui.smart_list.business.bottom_recommend.a.b.e.b)) {
                    return;
                }
                HashMap hashMap = new HashMap();
                if (bVar.f2169a != null) {
                    a(hashMap, bVar.f2169a);
                }
                for (Map.Entry<String, String> entry : hashMap.entrySet()) {
                    if (entry != null) {
                        l.I(hashMap, entry.getKey(), Uri.encode(entry.getValue()));
                    }
                }
                if (!bVar.e()) {
                    int d = bVar.d();
                    int e = firstCategoryFragment.e();
                    if (e < 0 || (i2 = e + d) < 0) {
                        return;
                    }
                    int i3 = i2 + 1;
                    if (i3 < l.u(eVar.a())) {
                        firstCategoryFragment.d(i3, hashMap, 2, com.xunmeng.pinduoduo.index.entity.e.c(d));
                        return;
                    } else {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073L4", "0");
                        return;
                    }
                }
                if (bVar.b != null && bVar.b.has("top_Type")) {
                    i = com.xunmeng.pinduoduo.basekit.util.l.q(bVar.b, "top_Type");
                } else {
                    i = -1;
                }
                int e2 = com.xunmeng.pinduoduo.basekit.commonutil.b.e((String) l.h(hashMap, "req_action_type"), -1);
                if (e2 >= 0) {
                    this.f.e(Integer.valueOf(e2));
                }
                if (i >= 0) {
                    if (i == 1) {
                        if (!com.xunmeng.pinduoduo.basekit.util.l.m(bVar.b, "force_top_list") && firstCategoryFragment.n() < eVar.D()) {
                            firstCategoryFragment.b(hashMap);
                            return;
                        } else {
                            firstCategoryFragment.m(false, hashMap);
                            return;
                        }
                    }
                    firstCategoryFragment.m(true, hashMap);
                    return;
                }
                firstCategoryFragment.b(hashMap);
                return;
            }
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073KE", "0");
        }
    }

    public a(FirstCategoryFragment firstCategoryFragment, e eVar, com.xunmeng.pinduoduo.index.a.b.e eVar2) {
        this.d = new WeakReference<>(firstCategoryFragment);
        this.e = new WeakReference<>(eVar);
        this.f = eVar2;
    }

    public static void a(Map<String, String> map, JsonObject jsonObject) {
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            if (entry != null) {
                String key = entry.getKey();
                JsonElement value = entry.getValue();
                if (!TextUtils.isEmpty(key) && value != null && !TextUtils.isEmpty(value.toString())) {
                    l.I(map, key, com.xunmeng.pinduoduo.basekit.util.l.b(value));
                }
            }
        }
    }

    @Override // com.xunmeng.android_ui.smart_list.business.bottom_recommend.a.b.a
    public void b(final com.xunmeng.android_ui.smart_list.business.bottom_recommend.a.b.b bVar) {
        ThreadPool.getInstance().uiTask(ThreadBiz.Home, "HomeIndexNewRecListener#onNotify", new Runnable(this, bVar) { // from class: com.xunmeng.pinduoduo.index.a.c.b

            /* renamed from: a  reason: collision with root package name */
            private final a f16658a;
            private final com.xunmeng.android_ui.smart_list.business.bottom_recommend.a.b.b b;

            @Override // java.lang.Runnable
            public void run() {
                this.f16658a.c(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16658a = this;
                this.b = bVar;
            }
        });
    }
}
