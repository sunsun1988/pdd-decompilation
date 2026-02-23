package com.xunmeng.pinduoduo.timeline.moment_list.base;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.timeline.moment_list.d.aa;
import com.xunmeng.pinduoduo.timeline.moment_list.d.al;
import com.xunmeng.pinduoduo.timeline.moment_list.d.am;
import com.xunmeng.pinduoduo.timeline.moment_list.d.s;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class f implements h {

    /* renamed from: a  reason: collision with root package name */
    protected JSONObject f23720a;
    public BaseMomentListChildFragment b;

    public f(BaseMomentListChildFragment baseMomentListChildFragment, JSONObject jSONObject) {
        this.b = baseMomentListChildFragment;
        this.f23720a = jSONObject;
    }

    public static f c(BaseMomentListChildFragment baseMomentListChildFragment, JSONObject jSONObject) {
        int i;
        PLog.logI("Pdd.BaseMomentFriendsOrderPresenter", String.valueOf(baseMomentListChildFragment.getTag()), "0");
        if (jSONObject != null) {
            i = jSONObject.optInt("page_controller_tag");
        } else {
            i = 0;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 9) {
                        if (i != 6) {
                            if (i != 7) {
                                return new com.xunmeng.pinduoduo.timeline.moment_list.dummy.a(baseMomentListChildFragment, jSONObject);
                            }
                            return new com.xunmeng.pinduoduo.timeline.moment_list.d.j(baseMomentListChildFragment, jSONObject);
                        }
                        return new aa(baseMomentListChildFragment, jSONObject);
                    }
                    return new am(baseMomentListChildFragment, jSONObject);
                }
                return new com.xunmeng.pinduoduo.timeline.moment_list.d.a(baseMomentListChildFragment, jSONObject);
            }
            return new al(baseMomentListChildFragment, jSONObject);
        }
        return new s(baseMomentListChildFragment, jSONObject);
    }

    public int d() {
        return i.a(this);
    }

    public void e(JSONObject jSONObject) {
        i.b(this, jSONObject);
    }

    public void f(LoadingFooterHolder loadingFooterHolder) {
        i.c(this, loadingFooterHolder);
    }

    public void g() {
        i.d(this);
    }
}
