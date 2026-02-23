package com.xunmeng.pinduoduo.popup.highlayer.a;

import android.app.Activity;
import android.app.Application;
import android.support.v4.app.FragmentManager;
import android.view.ViewGroup;
import com.aimi.android.common.interfaces.c;
import com.xunmeng.pinduoduo.popup.highlayer.e;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface b {

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(Map<String, Object> map);
    }

    com.xunmeng.pinduoduo.popup.highlayer.a A(Activity activity);

    com.xunmeng.pinduoduo.popup.highlayer.a B(Activity activity, ViewGroup viewGroup, FragmentManager fragmentManager);

    b b(String str);

    b c(String str);

    b d(String str);

    b e(JSONObject jSONObject);

    b f(Object obj);

    b g(String str);

    b h(Map<String, String> map);

    b i();

    b j();

    b k(boolean z);

    @Deprecated
    b l();

    b m();

    b n();

    b o(int i);

    b p();

    b q();

    b r(com.xunmeng.pinduoduo.popup.highlayer.a.a aVar);

    b s(e eVar);

    b t(String str);

    b u(String str);

    @Deprecated
    b v(String str, Object obj);

    b w(a aVar);

    b x(c cVar);

    b y();

    com.xunmeng.pinduoduo.popup.highlayer.a z(Application application);
}
