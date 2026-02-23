package com.xunmeng.pinduoduo.review.f;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class an {

    /* renamed from: a  reason: collision with root package name */
    public View f19798a;
    private LayoutInflater c;
    private TagCloudLayout d;
    private ao e;
    private ViewStub f;

    public void b(final List<com.xunmeng.pinduoduo.review.entity.m> list, final PDDFragment pDDFragment) {
        if (list != null && !list.isEmpty()) {
            if (this.f.getParent() != null) {
                View inflate = this.f.inflate();
                this.f19798a = inflate;
                this.d = (TagCloudLayout) inflate.findViewById(R.id.pdd_res_0x7f090c96);
                ao aoVar = new ao(this.c);
                this.e = aoVar;
                this.d.setAdapter(aoVar);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.f19798a, 0);
            this.e.a(list);
            this.d.setItemClickListener(new TagCloudLayout.TagItemClickListener() { // from class: com.xunmeng.pinduoduo.review.f.an.1
                @Override // com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout.TagItemClickListener
                public void onItemClick(int i) {
                    com.xunmeng.pinduoduo.review.entity.m mVar;
                    if (com.xunmeng.pinduoduo.util.aa.a() || i < 0 || i >= com.xunmeng.pinduoduo.aop_defensor.l.u(list) || (mVar = (com.xunmeng.pinduoduo.review.entity.m) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)) == null) {
                        return;
                    }
                    EventTrackSafetyUtils.with(pDDFragment).pageElSn(4122134).appendSafely("theme_id", mVar.f19787a).click().track();
                    RouterService.getInstance().go(an.this.f19798a.getContext(), mVar.c, null);
                }
            });
            this.e.notifyDataSetChanged();
        } else if (this.f.getParent() == null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.f19798a, 8);
        }
    }

    public an(View view, LayoutInflater layoutInflater) {
        this.f = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091ec0);
        this.c = layoutInflater;
    }
}
