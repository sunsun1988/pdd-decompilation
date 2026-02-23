package com.xunmeng.pinduoduo.popup.ab;

import android.content.Context;
import android.net.Uri;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.popup.PopupData;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.popup.m;
import com.xunmeng.pinduoduo.util.ac;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d implements m {
    @Override // com.xunmeng.pinduoduo.popup.m
    public boolean a(String str, com.aimi.android.common.interfaces.c cVar) {
        if (cVar == null) {
            return false;
        }
        if (j.b().a(cVar.getPageContext())) {
            return true;
        }
        if (cVar instanceof BaseFragment) {
            return f(((BaseFragment) cVar).getForwardProps());
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.popup.m
    public void b(String str) {
        if (str == null) {
            str = com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.clipboard.f.g(str, "uni_popup_caller");
        com.xunmeng.pinduoduo.popup.ac.a.b("last_paste_text", str);
    }

    private boolean f(ForwardProps forwardProps) {
        if (!com.xunmeng.pinduoduo.popup.g.b.g() || forwardProps == null) {
            return false;
        }
        String url = forwardProps.getUrl();
        if (!TextUtils.isEmpty(url)) {
            Uri a2 = r.a(url);
            if (a2.isHierarchical()) {
                for (String str : a2.getQueryParameterNames()) {
                    if (str.startsWith("_popup_enable_uni_popup")) {
                        String a3 = q.a(a2, str);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074wv\u0005\u0007%s\u0005\u0007%s", "0", a3, url);
                        return TextUtils.equals("1", a3);
                    }
                }
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.popup.m
    public void c(List<String> list) {
        boolean a2 = ac.a(list);
        String str = com.pushsdk.a.d;
        if (!a2 && !TextUtils.isEmpty((CharSequence) l.y(list, 0))) {
            str = (String) l.y(list, 0);
            Logger.logI("PopupServiceImpl", "putStrings : %s", "0", Arrays.toString(list.toArray()));
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074wN", "0");
        }
        com.xunmeng.pinduoduo.popup.u.d.n(list);
        com.xunmeng.pinduoduo.popup.ac.a.b("last_paste_text", str);
    }

    @Override // com.xunmeng.pinduoduo.popup.m
    public void d(Context context, PopupData popupData, ICommonCallBack<JSONObject> iCommonCallBack) {
        e.a().b(context, popupData, iCommonCallBack);
    }

    @Override // com.xunmeng.pinduoduo.popup.m
    public void e(Fragment fragment, PopupData popupData, ICommonCallBack<JSONObject> iCommonCallBack) {
        e.a().c(fragment, popupData, iCommonCallBack);
    }
}
