package com.xunmeng.pinduoduo.app_default_home;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyData;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface i {
    String D();

    String E();

    void K(HomeBodyData homeBodyData, int i, String str, com.xunmeng.pinduoduo.app_default_home.entity.g gVar);

    int L();

    RecyclerView M();

    int N();

    JSONObject S(Object obj);

    void W(int i, int i2, int i3, Map<String, String> map);

    void d();

    void e(String str, Map<String, String> map, boolean z);

    void f();

    void g(Map<String, String> map);

    Context getContext();

    void i(int i, com.xunmeng.pinduoduo.app_default_home.entity.g gVar, Map<String, String> map, int i2);

    boolean isAdded();

    void j(int i, com.xunmeng.pinduoduo.app_default_home.entity.g gVar, Map<String, String> map, int i2, com.xunmeng.pinduoduo.app_default_home.a.b bVar);

    void o(boolean z, int i, boolean z2, boolean z3);

    void r(boolean z, boolean z2, int i, boolean z3);

    void s(String str, int i);
}
