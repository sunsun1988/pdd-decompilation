package com.xunmeng.pinduoduo.app_default_home;

import android.app.Application;
import android.arch.lifecycle.AndroidViewModel;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class HomeDynamicViewModel extends AndroidViewModel {
    private final Set<String> c;

    public HomeDynamicViewModel(Application application) {
        super(application);
        this.c = new HashSet();
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            PLog.logI("PddHome.HomeDynamicViewModel", "add templateSn: " + str, "0");
            this.c.add(str);
        }
    }

    public void b(List<Object> list) {
        JSONObject j = com.xunmeng.pinduoduo.app_dynamic_view.e.e.j(list);
        if (j != null) {
            String optString = j.optString("template_sn");
            this.c.remove(optString);
            PLog.logI("PddHome.HomeDynamicViewModel", "onSingleTemplateRenderEnd: " + optString, "0");
            if (this.c.isEmpty()) {
                e.a().c();
            }
        }
    }
}
