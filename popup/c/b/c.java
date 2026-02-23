package com.xunmeng.pinduoduo.popup.c.b;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    private static volatile c g;

    public static c a() {
        if (g == null) {
            synchronized (c.class) {
                if (g == null) {
                    g = new c();
                }
            }
        }
        return g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f(String str, String str2) {
        try {
            com.xunmeng.pinduoduo.bridge.a.i(NewBaseApplication.getContext(), "biz_popup_log_debugger", str, str2);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public void b(String str, int i, String str2, String str3, String str4) {
        if (!com.xunmeng.pinduoduo.bridge.a.e()) {
            return;
        }
        com.xunmeng.pinduoduo.m.a aVar = new com.xunmeng.pinduoduo.m.a();
        aVar.a("trackId", str3);
        aVar.a("tag", str);
        aVar.a("pageSn", str2);
        aVar.a("msg", str4);
        aVar.c("logLevel", i);
        aVar.d("logTime", System.currentTimeMillis());
        e(str, aVar.f().toString());
    }

    public void c(int i, com.xunmeng.pinduoduo.popup.network.b bVar, String str) {
        if (!com.xunmeng.pinduoduo.bridge.a.e()) {
            return;
        }
        com.xunmeng.pinduoduo.m.a aVar = new com.xunmeng.pinduoduo.m.a();
        aVar.a("trackId", bVar.m());
        aVar.a("pageSn", bVar.u());
        aVar.c("logLevel", i);
        aVar.a("msg", str);
        aVar.a("tag", "请求");
        aVar.d("logTime", System.currentTimeMillis());
        aVar.a("requestParam", bVar.a().toString());
        e("请求", aVar.f().toString());
    }

    public void d(String str, int i, PopupEntity popupEntity, String str2) {
        if (!com.xunmeng.pinduoduo.bridge.a.e()) {
            return;
        }
        com.xunmeng.pinduoduo.m.a aVar = new com.xunmeng.pinduoduo.m.a();
        aVar.a("trackId", popupEntity.getReqLogId());
        aVar.a("pageSn", popupEntity.getPageSn());
        aVar.c("logLevel", i);
        aVar.a("msg", str2);
        aVar.a("tag", str);
        aVar.d("logTime", System.currentTimeMillis());
        aVar.a("entityId", popupEntity.getId());
        aVar.c(Consts.PAGE_SOURCE, popupEntity.getSource());
        aVar.a("popupEntity", popupEntity.toString());
        char c = 65535;
        int i2 = l.i(str);
        if (i2 != 697191) {
            if (i2 == 820174 && l.R(str, "拉起")) {
                c = 1;
            }
        } else if (l.R(str, "响应")) {
            c = 0;
        }
        if (c == 0 || c == 1) {
            aVar.c("renderId", popupEntity.getRenderId());
            aVar.a("popupName", popupEntity.getPopupName());
            aVar.c("displayType", popupEntity.getDisplayType());
            aVar.a(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, popupEntity.getData());
            aVar.a("statData", popupEntity.getStatData());
            aVar.a(BaseFragment.EXTRA_KEY_PUSH_URL, popupEntity.getTemplateId());
        }
        e(str, aVar.f().toString());
    }

    public void e(final String str, final String str2) {
        com.xunmeng.pinduoduo.operation.a.b.b().post("PopupHtqLogDebugImpl#asyncDeliveryBusinessData", new Runnable(str, str2) { // from class: com.xunmeng.pinduoduo.popup.c.b.d

            /* renamed from: a  reason: collision with root package name */
            private final String f19391a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                c.f(this.f19391a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19391a = str;
                this.b = str2;
            }
        });
    }

    private c() {
    }
}
