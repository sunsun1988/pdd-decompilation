package com.xunmeng.pinduoduo.goods.holder;

import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f15896a;
    private MergeChildGroupView f;
    private MergeChildGroupView g;
    private MergeChildGroupView h;
    private FrameLayout i;

    public void b(FrameLayout frameLayout) {
        if (com.android.efix.d.c(new Object[]{frameLayout}, this, f15896a, false, 7534).f1422a) {
            return;
        }
        this.g.setParentContainer(frameLayout);
        this.f.setParentContainer(frameLayout);
        this.h.setParentContainer(frameLayout);
        this.i = frameLayout;
    }

    public void c() {
        if (com.android.efix.d.c(new Object[0], this, f15896a, false, 7539).f1422a) {
            return;
        }
        this.g.stopView();
        this.f.stopView();
        this.h.stopView();
    }

    public boolean d(CombineGroup combineGroup, com.xunmeng.pinduoduo.goods.model.m mVar, m mVar2, boolean z, boolean z2, com.xunmeng.pinduoduo.goods.model.ad adVar) {
        int i;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{combineGroup, mVar, mVar2, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), adVar}, this, f15896a, false, 7542);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (combineGroup == null || mVar == null) {
            return false;
        }
        if (adVar.m()) {
            this.f.setGroupHeight(com.xunmeng.pinduoduo.goods.utils.a.W);
            this.h.setGroupHeight(com.xunmeng.pinduoduo.goods.utils.a.W);
            this.g.setGroupHeight(com.xunmeng.pinduoduo.goods.utils.a.W);
        } else {
            this.f.setGroupHeight(com.xunmeng.pinduoduo.goods.utils.a.ak);
            this.h.setGroupHeight(com.xunmeng.pinduoduo.goods.utils.a.ak);
            this.g.setGroupHeight(com.xunmeng.pinduoduo.goods.utils.a.ak);
        }
        if (com.xunmeng.pinduoduo.goods.util.j.cE() && this.i != null) {
            if (adVar.m()) {
                i = com.xunmeng.pinduoduo.goods.utils.a.W;
            } else {
                i = com.xunmeng.pinduoduo.goods.utils.a.ak;
            }
            ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
            layoutParams.height = i;
            this.i.setLayoutParams(layoutParams);
        }
        int groupType = combineGroup.getGroupType();
        if (groupType != 0) {
            if (groupType != 1) {
                if (groupType == 2) {
                    this.g.hideView();
                    this.f.hideView();
                    this.h.showView(combineGroup, mVar, adVar, mVar2, z, z2);
                }
            } else {
                this.g.hideView();
                this.h.hideView();
                this.f.showView(combineGroup, mVar, adVar, mVar2, z, z2);
            }
        } else {
            this.f.hideView();
            this.h.hideView();
            this.g.showView(combineGroup, mVar, adVar, mVar2, z, z2);
        }
        return true;
    }

    public void e() {
        if (com.android.efix.d.c(new Object[0], this, f15896a, false, 7557).f1422a) {
            return;
        }
        this.h.hideView();
        this.g.hideView();
        this.f.hideView();
    }

    public a(ViewStub viewStub, ViewStub viewStub2, ViewStub viewStub3) {
        this.g = new MergeChildLocalView(viewStub);
        this.f = new MergeChildHistoryView(viewStub2);
        this.h = new MergeChildVisitedView(viewStub3);
    }
}
