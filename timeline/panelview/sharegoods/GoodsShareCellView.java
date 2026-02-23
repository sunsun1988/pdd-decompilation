package com.xunmeng.pinduoduo.timeline.panelview.sharegoods;

import android.content.Context;
import android.view.View;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.util.aj;
import com.xunmeng.pinduoduo.timeline.panelview.BasePanelCellView;
import com.xunmeng.pinduoduo.timeline.panelview.g;
import com.xunmeng.pinduoduo.util.aa;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class GoodsShareCellView extends BasePanelCellView {
    @Override // com.xunmeng.pinduoduo.timeline.panelview.BasePanelCellView, android.view.View.OnClickListener
    public void onClick(View view) {
        if (!aa.a() && this.r != null) {
            RouterService.getInstance().go(view.getContext(), g.a(this.r.getJumpUrl(), this.s), EventTrackSafetyUtils.with(view.getContext()).pageElSn(7022833).click().track());
            aj.a(this.r.getType(), 1);
        }
    }

    public GoodsShareCellView(Context context) {
        super(context);
    }
}
