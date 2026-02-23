package com.xunmeng.pinduoduo.image_search.c;

import android.support.v7.widget.RecyclerView;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.image_search.entity.ImageSearchResponse;
import com.xunmeng.pinduoduo.image_search.entity.h;
import com.xunmeng.pinduoduo.image_search.entity.j;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface f extends com.aimi.android.common.mvp.a {
    void c(j jVar, int i);

    void d(int i, ImageSearchResponse imageSearchResponse, j jVar, JSONObject jSONObject);

    void e(int i, HttpError httpError, j jVar);

    void f(j jVar, Exception exc);

    void g(boolean z, ImageSearchResponse imageSearchResponse, JSONObject jSONObject, j jVar);

    boolean h(String str);

    void i(RecyclerView recyclerView, int i);

    void j();

    String k();

    String l();

    String m();

    boolean n();

    boolean o();

    void p(j jVar);

    void q(String str);

    boolean r(h hVar);
}
