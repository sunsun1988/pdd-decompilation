package com.xunmeng.pinduoduo.pdd_bandage;

import android.app.Activity;
import android.app.PddActivityThread;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.l.b.f;
import com.xunmeng.pinduoduo.l.g;
import com.xunmeng.pinduoduo.pdd_bandage.a.h;
import com.xunmeng.pinduoduo.pdd_bandage.a.i;
import com.xunmeng.pinduoduo.pdd_bandage.a.j;
import com.xunmeng.pinduoduo.pdd_bandage.a.k;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends com.xunmeng.pinduoduo.l.b {
    @Override // com.xunmeng.pinduoduo.l.b
    public boolean m(String str) {
        return AbTest.isTrue(str, false);
    }

    @Override // com.xunmeng.pinduoduo.l.b
    public g n() {
        return new b();
    }

    @Override // com.xunmeng.pinduoduo.l.b
    public List<com.xunmeng.pinduoduo.l.b.d> o() {
        ArrayList arrayList = new ArrayList();
        if ((!com.xunmeng.pinduoduo.l.b.a.b() && Build.VERSION.SDK_INT == 25) || Build.VERSION.SDK_INT == 23) {
            arrayList.add(new h());
        }
        if (RomOsUtil.a() && Build.VERSION.SDK_INT == 27) {
            arrayList.add(new com.xunmeng.pinduoduo.pdd_bandage.a.d());
        }
        if (RomOsUtil.c() && Build.VERSION.SDK_INT == 27) {
            arrayList.add(new j());
        }
        arrayList.add(new com.xunmeng.pinduoduo.pdd_bandage.a.g());
        arrayList.add(new k());
        arrayList.add(new f());
        arrayList.add(new com.xunmeng.pinduoduo.l.b.g());
        if (Build.VERSION.SDK_INT == 27) {
            arrayList.add(new com.xunmeng.pinduoduo.pdd_bandage.a.a());
        }
        arrayList.add(new com.xunmeng.pinduoduo.pdd_bandage.a.e());
        arrayList.add(new com.xunmeng.pinduoduo.pdd_bandage.a.c());
        if (Build.VERSION.SDK_INT == 30) {
            arrayList.add(new com.xunmeng.pinduoduo.pdd_bandage.a.f());
        }
        if (Build.VERSION.SDK_INT == 24 && RomOsUtil.o()) {
            arrayList.add(new com.xunmeng.pinduoduo.pdd_bandage.a.b());
        }
        if (Build.VERSION.SDK_INT >= 24 && AbTest.instance().isFlowControl("ab_caught_transaction_too_large_6350", false)) {
            arrayList.add(new i());
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.l.b
    public boolean e() {
        return !com.aimi.android.common.build.a.Y();
    }

    @Override // com.xunmeng.pinduoduo.l.b
    public String f() {
        return PddActivityThread.currentProcessName();
    }

    @Override // com.xunmeng.pinduoduo.l.b
    public String g() {
        String url;
        Activity g = com.xunmeng.pinduoduo.util.a.f().g();
        String str = null;
        if (g == null) {
            return null;
        }
        Intent intent = g.getIntent();
        if (intent != null) {
            Serializable i = com.xunmeng.pinduoduo.aop_defensor.j.i(intent, BaseFragment.EXTRA_KEY_PROPS);
            if ((i instanceof ForwardProps) && (url = ((ForwardProps) i).getUrl()) != null && !TextUtils.isEmpty(url) && (str = r.a(com.xunmeng.pinduoduo.api_router.interfaces.c.b(url)).getPath()) != null && str.startsWith("/")) {
                str = com.xunmeng.pinduoduo.aop_defensor.i.a(str, 1);
            }
        }
        if (TextUtils.isEmpty(str)) {
            return g.getClass().getSimpleName();
        }
        return str;
    }

    @Override // com.xunmeng.pinduoduo.l.b
    public boolean h() {
        boolean z = !com.xunmeng.pinduoduo.app_status.c.a();
        Logger.logI("Pdd.PddBandageConfig", "isAppBackground:" + z, "0");
        return z;
    }

    @Override // com.xunmeng.pinduoduo.l.b
    public boolean i(String str) {
        if (h() || com.xunmeng.pinduoduo.util.a.f().i() < 2) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.l.b
    public boolean k() {
        return AbTest.instance().isFlowControl("ab_catch_page_normal_exception_62500", true);
    }

    @Override // com.xunmeng.pinduoduo.l.b
    public boolean l(String str) {
        return AbTest.instance().isFlowControl(str, false);
    }

    @Override // com.xunmeng.pinduoduo.l.b
    public boolean j() {
        return true;
    }
}
