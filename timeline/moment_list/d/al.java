package com.xunmeng.pinduoduo.timeline.moment_list.d;

import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.timeline.b.bd;
import com.xunmeng.pinduoduo.timeline.moment_list.base.BaseMomentListChildFragment;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class al extends com.xunmeng.pinduoduo.timeline.moment_list.base.f {
    public static com.android.efix.a l;
    public String m;
    public boolean n;
    public String o;
    public final bd p;
    private final int v;

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.h
    public void h(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, l, false, 16683).f1422a && (this.b.al() instanceof ProductListView)) {
            this.b.al().setPullRefreshEnabled(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.h
    public void i(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, l, false, 16685).f1422a || this.n) {
            return;
        }
        this.n = true;
        if (!z) {
            this.m = null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cursor", this.m);
            jSONObject.put("limit", this.v);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.get().method("post").tag(this.b.requestTag()).url(com.xunmeng.pinduoduo.timeline.constant.b.aK()).header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(new CMTCallback<com.xunmeng.pinduoduo.timeline.moment_list.entity.a>() { // from class: com.xunmeng.pinduoduo.timeline.moment_list.d.al.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f23731a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.timeline.moment_list.entity.a aVar) {
                Integer num = new Integer(i);
                if (com.android.efix.d.c(new Object[]{num, aVar}, this, f23731a, false, 16684).f1422a) {
                    return;
                }
                if (aVar != null) {
                    boolean isEmpty = TextUtils.isEmpty(al.this.m);
                    al.this.m = aVar.b;
                    al.this.b.L(aVar.d(), aVar.c, isEmpty);
                    if (isEmpty && !TextUtils.isEmpty(al.this.o)) {
                        int i2 = 0;
                        for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(aVar.d()); i3++) {
                            if (TextUtils.equals(al.this.o, ((Moment) com.xunmeng.pinduoduo.aop_defensor.l.y(aVar.d(), i3)).getBroadcastSn())) {
                                i2 = i3 + 1;
                            }
                        }
                        if (i2 > 0) {
                            al.this.p.c(al.this.b.al(), i2);
                        }
                        al.this.o = com.pushsdk.a.d;
                        return;
                    }
                    return;
                }
                al.this.b.O(-1);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                if (com.android.efix.d.c(new Object[0], this, f23731a, false, 16688).f1422a) {
                    return;
                }
                super.onEndCall();
                al.this.n = false;
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f23731a, false, 16686).f1422a) {
                    return;
                }
                al.this.b.O(-1);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                int error_code;
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f23731a, false, 16687).f1422a) {
                    return;
                }
                BaseMomentListChildFragment baseMomentListChildFragment = al.this.b;
                if (httpError == null) {
                    error_code = -1;
                } else {
                    error_code = httpError.getError_code();
                }
                baseMomentListChildFragment.O(error_code);
            }
        }).build().execute();
    }

    public al(BaseMomentListChildFragment baseMomentListChildFragment, JSONObject jSONObject) {
        super(baseMomentListChildFragment, jSONObject);
        String str;
        this.v = com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("timeline.ugc_accu_limit", "50"), 10);
        this.p = new bd();
        if (jSONObject != null) {
            str = jSONObject.optString("broadcast_sn");
        } else {
            str = com.pushsdk.a.d;
        }
        this.o = str;
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.h
    public int j() {
        return 10;
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.h
    public String k() {
        return "110619";
    }
}
