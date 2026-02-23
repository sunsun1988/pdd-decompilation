package com.xunmeng.pinduoduo.wallet.common.accountbiz.biz;

import android.os.Bundle;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.wallet.common.card.aa;
import com.xunmeng.pinduoduo.wallet.common.card.j;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a implements b {
    @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.b
    public boolean a(j.b bVar, aa aaVar) {
        Bundle bundle;
        Bundle bundle2 = bVar.i;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("EXTRA_JSON_BUNDLE_KEY");
        } else {
            bundle = null;
        }
        boolean z = false;
        if (bundle == null) {
            return false;
        }
        aaVar.f25482a = bVar.f25493a;
        aaVar.w = bundle2;
        aaVar.o = true;
        aaVar.B(bundle.getString("wormhole_ext_map"));
        aaVar.D(bundle.getString("wormhole_extend_map_info"));
        aaVar.g = bundle.getString("trade_id");
        aaVar.b = com.xunmeng.pinduoduo.basekit.commonutil.b.e(bundle.getString("biz_type"), 1001);
        String string = bundle.getString("need_identity");
        if (string != null && com.xunmeng.pinduoduo.basekit.commonutil.b.a(string) == 1) {
            z = true;
        }
        aaVar.n = z;
        aaVar.G(com.xunmeng.pinduoduo.basekit.commonutil.b.e(bundle.getString("show_biz_type"), -1));
        if (aaVar.n) {
            aaVar.b = 1007;
        }
        aaVar.u = !l.R(String.valueOf(1), bundle.getString("pay_pass_word_status"));
        aaVar.p = com.xunmeng.pinduoduo.basekit.commonutil.b.e(bundle.getString("custom_navi_scene", "-1"), -1);
        return true;
    }
}
