package com.xunmeng.pinduoduo.popup.appfloat.a;

import android.app.Activity;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.popup.appfloat.entity.PageControl;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.util.ac;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends a {
    private PageControl e;

    private boolean f(Activity activity, JSONArray jSONArray) {
        if (activity != null && jSONArray != null && jSONArray.length() != 0) {
            return j.b().b(g(activity), jSONArray);
        }
        return false;
    }

    private Map<String, String> g(Activity activity) {
        HashMap hashMap = new HashMap();
        if (activity instanceof com.aimi.android.common.interfaces.c) {
            hashMap.putAll(((com.aimi.android.common.interfaces.c) activity).getPageContext());
        }
        if (TextUtils.equals((String) l.h(hashMap, "page_sn"), "10014")) {
            List<PageStack> b = com.xunmeng.pinduoduo.api_router.a.a.b();
            if (ac.a(b)) {
                return hashMap;
            }
            if (TextUtils.equals(((PageStack) l.y(b, l.u(b) - 1)).getPageSn(), "10058")) {
                hashMap.clear();
                l.I(hashMap, "page_sn", "10058");
            }
        }
        return hashMap;
    }

    public d(PopupEntity popupEntity, PageControl pageControl) {
        super(popupEntity);
        this.e = pageControl;
    }

    @Override // com.xunmeng.pinduoduo.popup.appfloat.a.e
    public boolean d(Activity activity, Map<Activity, Boolean> map) {
        Boolean bool;
        if (!ac.c(map) && (bool = (Boolean) l.h(map, activity)) != null) {
            return p.g(bool);
        }
        if (c(activity) || !super.b(activity) || this.e == null) {
            return false;
        }
        JSONArray jSONArray = new JSONArray((Collection) this.e.getPageList());
        if (this.e.getType() == 0) {
            return f(activity, jSONArray);
        }
        if (this.e.getType() != 1) {
            return false;
        }
        return !f(activity, jSONArray);
    }
}
