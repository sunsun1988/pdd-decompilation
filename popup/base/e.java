package com.xunmeng.pinduoduo.popup.base;

import android.os.Bundle;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public int f19380a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;

    public static e h(Bundle bundle) {
        ForwardProps forwardProps;
        if (bundle != null && (forwardProps = (ForwardProps) bundle.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null && forwardProps.getProps() != null) {
            try {
                JSONObject jSONObject = new JSONObject(forwardProps.getProps());
                e eVar = new e();
                eVar.j(jSONObject.optInt("render_id"));
                eVar.n(jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL));
                eVar.v(jSONObject.optString("POPUP_ID"));
                eVar.t(jSONObject.optString("page_sn"));
                if (eVar.i() == 0) {
                    JSONObject jSONObject2 = new JSONObject(jSONObject.optString("extra"));
                    eVar.r(jSONObject2.optString("complete"));
                    eVar.l(jSONObject2.optString(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA));
                    eVar.p(jSONObject2.optString("stat_data"));
                }
                return eVar;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public void j(int i) {
        this.f19380a = i;
    }

    public void l(String str) {
        this.c = str;
    }

    public void n(String str) {
        this.b = str;
    }

    public void p(String str) {
        this.d = str;
    }

    public void r(String str) {
        this.e = str;
    }

    public void t(String str) {
        this.f = str;
    }

    public void v(String str) {
        this.g = str;
    }

    public int i() {
        return this.f19380a;
    }

    public String k() {
        return this.c;
    }

    public String m() {
        return this.b;
    }

    public String o() {
        return this.d;
    }

    public String q() {
        return this.e;
    }

    public String s() {
        return this.f;
    }

    public String u() {
        return this.g;
    }
}
