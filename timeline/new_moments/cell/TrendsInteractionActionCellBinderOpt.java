package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TrendsInteractionActionCellBinderOpt implements com.xunmeng.pinduoduo.timeline.new_moments.base.h<com.xunmeng.pinduoduo.social.new_moments.a.ay, dy> {
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public dy onCreateCell(Fragment fragment, ViewGroup viewGroup, int i) {
        View inflate;
        if (com.xunmeng.pinduoduo.social.common.n.a.d().j()) {
            inflate = com.xunmeng.pinduoduo.social.common.b.b.a().d(viewGroup.getContext(), R.layout.pdd_res_0x7f0c05f4, "app_timeline_cell_interaction_action_brief", new ViewGroup.LayoutParams(-1, ScreenUtil.dip2px(50.0f)), new com.xunmeng.pinduoduo.social.common.b.c(viewGroup.getContext()), viewGroup);
        } else {
            inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05f4, viewGroup, false);
        }
        if (inflate != null) {
            inflate.setTag(R.id.pdd_res_0x7f0902b0, fragment);
        }
        return new dy(inflate);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public void a(dy dyVar, com.xunmeng.pinduoduo.social.new_moments.a.ay ayVar, int i) {
        com.xunmeng.pinduoduo.timeline.new_moments.base.i.a(this, dyVar, ayVar, i);
    }

    public void a(com.xunmeng.pinduoduo.timeline.new_moments.base.a aVar, List list, int i) {
        com.xunmeng.pinduoduo.timeline.new_moments.base.i.b(this, aVar, list, i);
    }
}
