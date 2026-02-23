package com.xunmeng.pinduoduo.personal_center.a;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.almighty.eventbus.event.AlmightyEvent;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.personal_center.PersonalFragment;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements com.xunmeng.almighty.eventbus.a.a {
    private final WeakReference<PersonalFragment> d;
    private final WeakReference<com.xunmeng.pinduoduo.personal_center.c> e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(AlmightyEvent almightyEvent) {
        WeakReference<PersonalFragment> weakReference = this.d;
        if (weakReference != null && this.e != null) {
            final PersonalFragment personalFragment = weakReference.get();
            com.xunmeng.pinduoduo.personal_center.c cVar = this.e.get();
            if (personalFragment != null && cVar != null && personalFragment.isResumed() && personalFragment.hasBecomeVisible()) {
                try {
                    PLog.logI("PDD.PersonalCommonBackListener", "%s", "0", almightyEvent.b());
                    JSONObject optJSONObject = k.a(almightyEvent.b()).optJSONObject("personal");
                    if (optJSONObject == null || !TextUtils.equals("10001", optJSONObject.optString("referPageSn"))) {
                        return;
                    }
                    String optString = optJSONObject.optString("top_type");
                    if (TextUtils.isEmpty(optString) || !TextUtils.equals(AbTest.getStringValue("ab_personal_main_back_top_6900", "0"), "1")) {
                        return;
                    }
                    final int[] Z = cVar.Z(optString);
                    if (Z.length == 2 && Z[0] > 0) {
                        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Personal, "CommonBackListener#onNotify1", new Runnable(personalFragment, Z) { // from class: com.xunmeng.pinduoduo.personal_center.a.c

                            /* renamed from: a  reason: collision with root package name */
                            private final PersonalFragment f19094a;
                            private final int[] b;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f19094a.k(r1[0], this.b[1]);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f19094a = personalFragment;
                                this.b = Z;
                            }
                        }, 500L);
                    }
                } catch (JSONException e) {
                    PLog.e("MaicaiEventExecutor", e);
                }
            }
        }
    }

    public a(PersonalFragment personalFragment, com.xunmeng.pinduoduo.personal_center.c cVar) {
        this.d = new WeakReference<>(personalFragment);
        this.e = new WeakReference<>(cVar);
    }

    @Override // com.xunmeng.almighty.eventbus.a.a
    public void a(final AlmightyEvent almightyEvent) {
        ThreadPool.getInstance().uiTask(ThreadBiz.Personal, "CommonBackListener#onNotify", new Runnable(this, almightyEvent) { // from class: com.xunmeng.pinduoduo.personal_center.a.b

            /* renamed from: a  reason: collision with root package name */
            private final a f19093a;
            private final AlmightyEvent b;

            @Override // java.lang.Runnable
            public void run() {
                this.f19093a.b(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19093a = this;
                this.b = almightyEvent;
            }
        });
    }
}
