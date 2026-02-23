package com.xunmeng.pinduoduo.app_subjects.scene_group_ext;

import android.support.v4.app.Fragment;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_subjects.ui.fragment.SubjectsExtFragment;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class BottomTabbarJsApiModules {
    Fragment hostFragment;

    private com.xunmeng.pinduoduo.app_subjects.entity.c parseTabExtListApi(JSONObject jSONObject) {
        try {
            com.xunmeng.pinduoduo.app_subjects.entity.c cVar = new com.xunmeng.pinduoduo.app_subjects.entity.c();
            ArrayList arrayList = new ArrayList();
            JSONArray optJSONArray = jSONObject.optJSONArray("tab_list");
            if (optJSONArray != null && optJSONArray.length() != 0) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                    if (optJSONObject != null) {
                        com.xunmeng.pinduoduo.app_subjects.entity.b bVar = new com.xunmeng.pinduoduo.app_subjects.entity.b();
                        bVar.f7916a = optJSONObject.optLong("tab_id");
                        bVar.k = optJSONObject.optString("web_url");
                        bVar.l = optJSONObject.optString("lego_url");
                        bVar.b = optJSONObject.optString("tab_name");
                        bVar.c = optJSONObject.optString("icon_normal");
                        bVar.d = optJSONObject.optString("icon_selected");
                        bVar.f = optJSONObject.optInt("icon_width", 50);
                        bVar.e = optJSONObject.optInt("icon_height", 34);
                        bVar.i = optJSONObject.optInt("text_normal_font", 10);
                        bVar.j = optJSONObject.optInt("text_selected_font", 10);
                        bVar.h = optJSONObject.optString("text_selected_color", "#E02020");
                        bVar.g = optJSONObject.optString("text_normal_color", "#333333");
                        bVar.m = optJSONObject.optBoolean("jump_to_page", false);
                        arrayList.add(bVar);
                    }
                }
                cVar.g(arrayList);
                cVar.b = jSONObject.optInt("bar_height");
                cVar.d = jSONObject.optString("bg_color", "#FFFFFF");
                cVar.c = jSONObject.optLong("current_id", -1L);
                cVar.f7917a = jSONObject.optString("bg_url");
                cVar.e = jSONObject.optInt("safe_offset");
                cVar.f = jSONObject.optJSONObject("selected_bottom_skin");
                return cVar;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void create(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072hG", "0");
        if (iCommonCallBack == null) {
            return;
        }
        if (bridgeRequest == null) {
            iCommonCallBack.invoke(60000, null);
        } else if (bridgeRequest.getData() == null) {
            iCommonCallBack.invoke(60001, null);
        } else {
            com.xunmeng.pinduoduo.app_subjects.entity.c parseTabExtListApi = parseTabExtListApi(bridgeRequest.getData());
            for (Fragment fragment = this.hostFragment; fragment != null; fragment = fragment.getParentFragment()) {
                if (fragment instanceof SubjectsExtFragment) {
                    ((SubjectsExtFragment) fragment).e(parseTabExtListApi, iCommonCallBack);
                    return;
                }
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072hU", "0");
            iCommonCallBack.invoke(60000, null);
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void hide(BridgeRequest bridgeRequest, final ICommonCallBack iCommonCallBack) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072iq", "0");
        if (iCommonCallBack == null) {
            return;
        }
        for (Fragment fragment = this.hostFragment; fragment != null; fragment = fragment.getParentFragment()) {
            if (fragment instanceof SubjectsExtFragment) {
                ((SubjectsExtFragment) fragment).g();
                ThreadPool.getInstance().uiTask(ThreadBiz.Subjects, "BottomTabbarJsApiModules#hideCallback", new Runnable(iCommonCallBack) { // from class: com.xunmeng.pinduoduo.app_subjects.scene_group_ext.b

                    /* renamed from: a  reason: collision with root package name */
                    private final ICommonCallBack f7938a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f7938a.invoke(0, null);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7938a = iCommonCallBack;
                    }
                });
                return;
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072hU", "0");
        iCommonCallBack.invoke(60000, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void selectTab(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072j3", "0");
        if (iCommonCallBack == null) {
            return;
        }
        if (bridgeRequest == null) {
            iCommonCallBack.invoke(60000, null);
        } else if (bridgeRequest.getData() == null) {
            iCommonCallBack.invoke(60001, null);
        } else {
            for (Fragment fragment = this.hostFragment; fragment != null; fragment = fragment.getParentFragment()) {
                if (fragment instanceof SubjectsExtFragment) {
                    ((SubjectsExtFragment) fragment).l(bridgeRequest.getData(), iCommonCallBack);
                    return;
                }
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072hU", "0");
            iCommonCallBack.invoke(60000, null);
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void setBadge(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072iH", "0");
        if (iCommonCallBack == null) {
            return;
        }
        if (bridgeRequest == null) {
            iCommonCallBack.invoke(60000, null);
        } else if (bridgeRequest.getData() == null) {
            iCommonCallBack.invoke(60001, null);
        } else {
            for (Fragment fragment = this.hostFragment; fragment != null; fragment = fragment.getParentFragment()) {
                if (fragment instanceof SubjectsExtFragment) {
                    ((SubjectsExtFragment) fragment).k(bridgeRequest.getData(), iCommonCallBack);
                    return;
                }
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072hU", "0");
            iCommonCallBack.invoke(60000, null);
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void show(BridgeRequest bridgeRequest, final ICommonCallBack iCommonCallBack) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072hV", "0");
        if (iCommonCallBack == null) {
            return;
        }
        Fragment fragment = this.hostFragment;
        while (true) {
            final int i = 60000;
            if (fragment != null) {
                if (fragment instanceof SubjectsExtFragment) {
                    if (((SubjectsExtFragment) fragment).f()) {
                        i = 0;
                    }
                    ThreadPool.getInstance().uiTask(ThreadBiz.Subjects, "BottomTabbarJsApiModules#showCallback", new Runnable(iCommonCallBack, i) { // from class: com.xunmeng.pinduoduo.app_subjects.scene_group_ext.a

                        /* renamed from: a  reason: collision with root package name */
                        private final ICommonCallBack f7937a;
                        private final int b;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f7937a.invoke(this.b, null);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f7937a = iCommonCallBack;
                            this.b = i;
                        }
                    });
                    return;
                }
                fragment = fragment.getParentFragment();
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072hU", "0");
                iCommonCallBack.invoke(60000, null);
                return;
            }
        }
    }

    public BottomTabbarJsApiModules(Page page) {
        this.hostFragment = page.l();
    }
}
