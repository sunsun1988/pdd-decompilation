package com.xunmeng.pinduoduo.social.common.g;

import android.support.v7.widget.RecyclerView;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.timeline.guidance.PXQPageTipMediatorV2;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface d {
    void g(Moment moment, Comment comment, int i, JSONObject jSONObject);

    void j();

    void k(Moment moment, String str, int i, int i2);

    void l(Moment moment, int i);

    void m(Object obj);

    int n();

    boolean o();

    int p();

    RecyclerView q();

    int r();

    PXQPageTipMediatorV2 s();

    int t();

    boolean u();
}
