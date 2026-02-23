package com.xunmeng.pinduoduo.timeline.new_moments.d;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.social.common.ugc.UgcOutBean;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;
import com.xunmeng.pinduoduo.timeline.extension.badge.entity.EntranceInteraction;
import com.xunmeng.pinduoduo.timeline.service.da;
import com.xunmeng.pinduoduo.timeline.work.room.WorkSpec;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class r extends ag {
    private final boolean O;
    private final List<WorkSpec> P = new ArrayList(0);
    private final List<UgcOutBean> Q = new ArrayList(0);
    private final List<com.xunmeng.pinduoduo.social.common.comment.u> R = new ArrayList(0);
    private boolean S;

    public boolean G(com.xunmeng.pinduoduo.social.common.comment.u uVar) {
        if (uVar == null || this.R.contains(uVar)) {
            return false;
        }
        this.R.add(uVar);
        return true;
    }

    public boolean q(WorkSpec workSpec) {
        if (workSpec == null || this.P.contains(workSpec)) {
            return false;
        }
        this.P.add(workSpec);
        return true;
    }

    public void C(WorkSpec workSpec) {
        if (workSpec == null) {
            return;
        }
        this.P.remove(workSpec);
    }

    public void E(List<UgcOutBean> list) {
        this.Q.clear();
        if (list != null) {
            this.Q.addAll(list);
        }
    }

    public void F(List<com.xunmeng.pinduoduo.social.common.comment.u> list) {
        this.R.clear();
        if (list != null) {
            this.R.addAll(list);
        }
    }

    public void H(com.xunmeng.pinduoduo.social.common.comment.u uVar) {
        if (uVar == null) {
            return;
        }
        this.R.remove(uVar);
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<com.xunmeng.pinduoduo.social.new_moments.a.ab> h() {
        ArrayList arrayList = new ArrayList(0);
        if (!r()) {
            return arrayList;
        }
        if (this.O) {
            arrayList.add(new com.xunmeng.pinduoduo.social.new_moments.a.ap());
        }
        com.xunmeng.pinduoduo.timeline.new_moments.b.i iVar = new com.xunmeng.pinduoduo.timeline.new_moments.b.i();
        iVar.c(this.P);
        iVar.e(this.Q);
        iVar.g(this.R);
        iVar.f23871a = this.S;
        arrayList.add(iVar);
        arrayList.add(new com.xunmeng.pinduoduo.social.new_moments.a.ap());
        return arrayList;
    }

    public void p(List<WorkSpec> list) {
        this.P.clear();
        if (list != null) {
            this.P.addAll(list);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    protected void z(final MomentModuleData momentModuleData) {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, momentModuleData) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.d.s
            private final r b;
            private final MomentModuleData c;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.J(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = momentModuleData;
            }
        }).c("InteractionEntrySectionModel");
    }

    public r(boolean z) {
        this.O = z;
        p(da.z().T());
        E(da.z().R());
        F(da.z().X());
    }

    private int T() {
        EntranceInteraction entranceInteraction = (EntranceInteraction) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.timeline.badge.a.m().e).h(t.f24304a).j(null);
        if (entranceInteraction != null) {
            return entranceInteraction.getRemindCount();
        }
        return 0;
    }

    public boolean I(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.R);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.social.common.comment.u uVar = (com.xunmeng.pinduoduo.social.common.comment.u) V.next();
            if (uVar != null && uVar.f != null && TextUtils.equals(uVar.f.getCommentSn(), str)) {
                da.z().aa(uVar);
                V.remove();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void J(MomentModuleData momentModuleData) {
        JsonElement data = momentModuleData.getData();
        if (data != null && data.isJsonObject()) {
            this.S = com.xunmeng.pinduoduo.social.common.util.c.i((JsonObject) data, ImString.get(R.string.app_timeline_interaction_entry_to_popup));
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    public boolean r() {
        if (T() <= 0 && this.P.isEmpty() && this.Q.isEmpty() && this.R.isEmpty()) {
            return false;
        }
        return true;
    }

    public List<UgcOutBean> D() {
        return this.Q;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        return 14;
    }
}
