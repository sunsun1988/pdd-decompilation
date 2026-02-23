package com.xunmeng.pinduoduo.app_subjects.c;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.mvp.MvpBasePresenter;
import com.aimi.android.common.util.c;
import com.google.gson.Gson;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.app_subjects.entity.TabListApi;
import com.xunmeng.pinduoduo.app_subjects.general.e;
import com.xunmeng.pinduoduo.app_subjects.general.g;
import com.xunmeng.pinduoduo.av.b;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.router.preload.d;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements MvpBasePresenter<e> {

    /* renamed from: a  reason: collision with root package name */
    public e f7909a;
    public boolean b = false;
    public boolean c = false;
    private final b j = new b(ThreadBiz.Subjects);

    public String e(long j) {
        return "pdd_general_tabs_cache_key_" + j;
    }

    public void f(long j) {
        this.j.a(new com.xunmeng.pinduoduo.av.a<String, TabListApi>("GeneralTabPresenter#loadTabsFromCache") { // from class: com.xunmeng.pinduoduo.app_subjects.c.a.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.av.a
            /* renamed from: c */
            public TabListApi b(String... strArr) {
                TabListApi tabListApi = null;
                if (strArr != null && !TextUtils.isEmpty(strArr[0])) {
                    String str = c.f1119a.get(strArr[0], 2592000000L);
                    if (!TextUtils.isEmpty(str) && (tabListApi = (TabListApi) new Gson().fromJson(str, (Class<Object>) TabListApi.class)) != null) {
                        tabListApi.parseTabList();
                    }
                }
                return tabListApi;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.av.a
            /* renamed from: d */
            public void g(TabListApi tabListApi) {
                if (tabListApi != null && !a.this.b && g.e(tabListApi)) {
                    a.this.f7909a.showCachedTabs(tabListApi);
                }
            }
        }, e(j));
    }

    public void g(final BaseFragment baseFragment, Bundle bundle, final long j, String str, String str2) {
        Object obj;
        HashMap hashMap = new HashMap();
        l.I(hashMap, "scene_group", j + com.pushsdk.a.d);
        l.I(hashMap, "list_id", str2);
        try {
            l.I(hashMap, "page_url", r.d(str, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            PLog.e("PddHome.GeneralTabPresenter", e);
        }
        l.I(hashMap, "client_time", System.currentTimeMillis() + com.pushsdk.a.d);
        String C = com.xunmeng.pinduoduo.t.a.C("/api/chameleon/scene", hashMap);
        this.c = true;
        HttpCall.Builder header = HttpCall.get().method("GET").url(C).header(com.xunmeng.pinduoduo.aj.c.b());
        if (baseFragment != null) {
            obj = baseFragment.requestTag();
        } else {
            obj = null;
        }
        HttpCall.Builder callback = header.tag(obj).callback(new com.xunmeng.pinduoduo.router.preload.c<TabListApi>() { // from class: com.xunmeng.pinduoduo.app_subjects.c.a.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, final TabListApi tabListApi) {
                Bundle bundle2;
                a aVar = a.this;
                BaseFragment baseFragment2 = baseFragment;
                if (baseFragment2 != null) {
                    bundle2 = baseFragment2.getArguments();
                } else {
                    bundle2 = null;
                }
                aVar.i(bundle2);
                a.this.c = false;
                if (tabListApi != null) {
                    CollectionUtils.removeNull(tabListApi.tab_list);
                }
                if (g.e(tabListApi)) {
                    a.this.b = true;
                    a.this.f7909a.showTabs(tabListApi);
                    ThreadPool.getInstance().ioTask(ThreadBiz.Subjects, "GeneralTabPresenter#loadTabs", new Runnable() { // from class: com.xunmeng.pinduoduo.app_subjects.c.a.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                c.f1119a.put(a.this.e(j), JSONFormatUtils.toJson(tabListApi));
                            } catch (Exception e2) {
                                PLog.e("PddHome.GeneralTabPresenter", e2);
                            }
                        }
                    });
                    return;
                }
                a.this.f7909a.showTabsFailed(new RuntimeException("Illegal response"));
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.router.preload.c, com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public TabListApi parseResponseString(String str3) throws Throwable {
                TabListApi tabListApi = (TabListApi) super.parseResponseString(str3);
                if (tabListApi != null) {
                    tabListApi.parseTabList();
                }
                return tabListApi;
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                a.this.c = false;
                a.this.f7909a.showTabsFailed(exc);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                a.this.c = false;
                a.this.f7909a.showTabsError(i, httpError);
            }
        });
        if (bundle == null && baseFragment != null) {
            bundle = baseFragment.getArguments();
        }
        d.b(bundle, callback);
    }

    public void i(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        long j = bundle.getLong("router_preload_timestamp", -1L);
        if (j == -1) {
            return;
        }
        com.xunmeng.pinduoduo.router.preload.e.a("pdd_subjects", true, (float) (SystemClock.elapsedRealtime() - j));
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    /* renamed from: d */
    public void attachView(e eVar) {
        this.f7909a = eVar;
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    public void detachView(boolean z) {
    }

    public boolean h() {
        return this.c;
    }
}
