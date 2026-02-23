package com.xunmeng.pinduoduo.app_lego.v8;

import android.view.View;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.model.MenuEntity;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g extends com.xunmeng.pinduoduo.web.meepo.ui.g {

    /* renamed from: a  reason: collision with root package name */
    View f7529a;

    @Override // com.xunmeng.pinduoduo.web.meepo.ui.g, com.xunmeng.pinduoduo.meepo.core.base.m
    public void b(List<MenuEntity> list, com.aimi.android.hybrid.b.i iVar) {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.f7529a.findViewById(R.id.pdd_res_0x7f090eb0), 0);
        super.b(list, iVar);
    }

    @Override // com.xunmeng.pinduoduo.web.meepo.ui.g, com.xunmeng.pinduoduo.meepo.core.base.m
    public void c(List<MenuEntity> list, com.aimi.android.hybrid.b.i iVar) {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.f7529a.findViewById(R.id.pdd_res_0x7f090f41), 0);
        super.c(list, iVar);
    }

    public g(View view, Page page) {
        super(view, page);
        this.f7529a = view;
    }
}
