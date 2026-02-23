package com.xunmeng.pinduoduo.timeline.moment_feed.d;

import com.xunmeng.pinduoduo.timeline.moment_feed.fragment.MomentsRecFeedsFragment;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class a implements b {

    /* renamed from: a  reason: collision with root package name */
    protected final MomentsRecFeedsFragment f23699a;
    protected final com.xunmeng.pinduoduo.timeline.moment_feed.a.b b = e();
    protected JSONObject c;

    public abstract com.xunmeng.pinduoduo.timeline.moment_feed.a.b e();

    public a(MomentsRecFeedsFragment momentsRecFeedsFragment) {
        this.f23699a = momentsRecFeedsFragment;
    }

    public void d(JSONObject jSONObject) {
        this.c = jSONObject;
    }
}
