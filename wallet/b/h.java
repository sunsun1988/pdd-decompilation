package com.xunmeng.pinduoduo.wallet.b;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class h {
    private PDDFragment d;
    private View e;
    private TextView f;
    private TextView g;
    private TextView h;
    private ImageView i;
    private int j;

    public void a() {
        k(false);
    }

    public void b(JSONObject jSONObject) {
        String str;
        String str2;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075zU", "0", jSONObject);
        int i = -1;
        if (jSONObject != null) {
            i = jSONObject.optInt("contract_status", -1);
        }
        this.j = i;
        String str3 = null;
        if (jSONObject != null) {
            str = jSONObject.optString("pap_content");
        } else {
            str = null;
        }
        if (jSONObject != null) {
            str2 = jSONObject.optString("icon_url");
        } else {
            str2 = null;
        }
        if (jSONObject != null) {
            str3 = jSONObject.optString("entrance_text");
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075zV", "0");
                    k(false);
                    return;
                }
            } else {
                k(true);
                l(true, str3, str2);
                m(str);
                return;
            }
        }
        k(true);
        l(false, str3, str2);
        m(str);
    }

    private void k(boolean z) {
        int i;
        View view = this.e;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            l.T(view, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void l(boolean r4, java.lang.String r5, java.lang.String r6) {
        /*
            r3 = this;
            android.widget.TextView r0 = r3.f
            if (r0 == 0) goto L94
            r0 = 8
            if (r4 == 0) goto L7e
            boolean r4 = android.text.TextUtils.isEmpty(r5)
            r1 = 1
            r2 = 0
            if (r4 != 0) goto L59
            boolean r4 = android.text.TextUtils.isEmpty(r6)
            if (r4 != 0) goto L59
            com.xunmeng.pinduoduo.base.fragment.PDDFragment r4 = r3.d
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r4 = com.xunmeng.pinduoduo.glide.GlideUtils.with(r4)
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r4 = r4.load(r6)
            r6 = 2131166982(0x7f070706, float:1.7948225E38)
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r4 = r4.placeHolder(r6)
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r4 = r4.build()
            android.widget.ImageView r6 = r3.i
            r4.into(r6)
            java.lang.String r4 = "##"
            java.lang.String[] r4 = com.xunmeng.pinduoduo.aop_defensor.l.k(r5, r4)
            int r5 = r4.length
            r6 = 2
            if (r5 < r6) goto L59
            r5 = r4[r2]
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto L59
            r5 = r4[r1]
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto L59
            android.widget.TextView r5 = r3.h
            r6 = r4[r2]
            com.xunmeng.pinduoduo.aop_defensor.l.O(r5, r6)
            android.widget.TextView r5 = r3.f
            r4 = r4[r1]
            com.xunmeng.pinduoduo.aop_defensor.l.O(r5, r4)
            goto L5a
        L59:
            r1 = 0
        L5a:
            if (r1 == 0) goto L67
            android.widget.TextView r4 = r3.h
            r4.setVisibility(r2)
            android.widget.ImageView r4 = r3.i
            com.xunmeng.pinduoduo.aop_defensor.l.U(r4, r2)
            goto L94
        L67:
            android.widget.TextView r4 = r3.h
            r4.setVisibility(r0)
            android.widget.ImageView r4 = r3.i
            com.xunmeng.pinduoduo.aop_defensor.l.U(r4, r0)
            android.widget.TextView r4 = r3.f
            r5 = 2131758215(0x7f100c87, float:1.9147388E38)
            java.lang.String r5 = com.xunmeng.pinduoduo.util.ImString.get(r5)
            com.xunmeng.pinduoduo.aop_defensor.l.O(r4, r5)
            goto L94
        L7e:
            android.widget.TextView r4 = r3.h
            r4.setVisibility(r0)
            android.widget.ImageView r4 = r3.i
            com.xunmeng.pinduoduo.aop_defensor.l.U(r4, r0)
            android.widget.TextView r4 = r3.f
            r5 = 2131758214(0x7f100c86, float:1.9147386E38)
            java.lang.String r5 = com.xunmeng.pinduoduo.util.ImString.getString(r5)
            com.xunmeng.pinduoduo.aop_defensor.l.O(r4, r5)
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.wallet.b.h.l(boolean, java.lang.String, java.lang.String):void");
    }

    private void m(String str) {
        if (this.g != null) {
            if (!TextUtils.isEmpty(str)) {
                this.g.setVisibility(0);
                l.O(this.g, str);
                return;
            }
            this.g.setVisibility(8);
        }
    }

    public h(final PDDFragment pDDFragment, View view) {
        this.d = pDDFragment;
        this.e = view;
        if (view != null) {
            this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f091b6a);
            this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f091b6b);
            this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f091b69);
            this.i = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b7e);
            this.e.setOnClickListener(new View.OnClickListener(this, pDDFragment) { // from class: com.xunmeng.pinduoduo.wallet.b.i

                /* renamed from: a  reason: collision with root package name */
                private final h f25302a;
                private final PDDFragment b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f25302a.c(this.b, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25302a = this;
                    this.b = pDDFragment;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(PDDFragment pDDFragment, View view) {
        if (aa.a()) {
            return;
        }
        String str = "0";
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075As", "0");
        String str2 = ImString.get(R.string.app_wallet_url_direct_sign) + "?pre_sign_status=%s";
        Object[] objArr = new Object[1];
        if (this.j == 1) {
            str = "1";
        }
        objArr[0] = str;
        RouterService.getInstance().go(pDDFragment.getContext(), com.xunmeng.pinduoduo.aop_defensor.h.h(str2, objArr), null);
    }
}
