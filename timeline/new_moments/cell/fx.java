package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class fx extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.ap> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24022a;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.ap apVar) {
        int i = 0;
        if (com.android.efix.d.c(new Object[]{apVar}, this, f24022a, false, 23691).f1422a) {
            return;
        }
        int i2 = apVar.b;
        if (!apVar.f22319a) {
            if (i2 <= 0) {
                i = 8;
            } else {
                i = i2;
            }
        }
        this.itemView.setBackgroundColor(com.xunmeng.pinduoduo.social.common.util.m.a(apVar.c, -723724));
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) this.itemView.getLayoutParams();
        layoutParams.height = ScreenUtil.dip2px(i);
        this.itemView.setLayoutParams(layoutParams);
    }

    public fx(View view) {
        super(view);
    }
}
