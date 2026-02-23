package com.xunmeng.pinduoduo.timeline.moment_detail.cell;

import android.view.View;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView;
import com.xunmeng.pinduoduo.timeline.entity.BottomRecModel;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class x extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.moment_detail.b.d> {
    private final TextAreaTypeView f;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: a */
    public void e(com.xunmeng.pinduoduo.timeline.moment_detail.b.d dVar) {
        BottomRecModel bottomRecModel = dVar.f23645a;
        if (bottomRecModel == null) {
            return;
        }
        this.f.setVisibility(0);
        UniversalDetailConDef universalDetailConDef = new UniversalDetailConDef();
        universalDetailConDef.setType("text_area");
        universalDetailConDef.setContent(bottomRecModel.getBottomRecommendTitle().getContent());
        this.f.getTextViewRender().c(universalDetailConDef).i(17).j();
    }

    public x(View view) {
        super(view);
        this.f = (TextAreaTypeView) view.findViewById(R.id.pdd_res_0x7f09162b);
    }
}
