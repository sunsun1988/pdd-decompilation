package com.xunmeng.pinduoduo.social.topic.guidance.a;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.social.common.util.e;
import com.xunmeng.pinduoduo.social.common.view.RefreshRecyclerView;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends com.xunmeng.pinduoduo.timeline.guidance.base.c {

    /* renamed from: a  reason: collision with root package name */
    public TopicMoment f22604a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(RecyclerView recyclerView, int i) {
        if (!recyclerView.canScrollVertically(-1) && this.o != null && (this.n instanceof FrameLayout)) {
            C();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.guidance.base.c
    public int f(View view) {
        if (this.o != null && this.n != null) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int[] iArr2 = new int[2];
            this.n.getLocationOnScreen(iArr2);
            return (iArr[1] - iArr2[1]) - ScreenUtil.dip2px(41.0f);
        }
        return 0;
    }

    public a() {
        this.m = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("timeline.topic_like_guide_tip_duration", "3000"));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.guidance.base.c
    public boolean b(View view, com.xunmeng.pinduoduo.amui.popupwindow.c cVar) {
        super.b(view, cVar);
        cVar.d = -ScreenUtil.dip2px(30.0f);
        return true;
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.base.c
    protected View d(Context context) {
        return LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c05ba, (ViewGroup) null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.base.c
    protected boolean e(Context context, View view, View view2, CharSequence charSequence, Object obj) {
        g.b(charSequence).c().q((TextView) view.findViewById(R.id.pdd_res_0x7f091c12));
        e.a(context).load(f.c(this.f22604a).h(b.f22605a).h(c.f22606a).j(com.pushsdk.a.d)).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into((RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909c6));
        view.setPadding(ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(6.0f), ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(11.0f));
        view.setTag(view2.getTag());
        return true;
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.base.c
    public void g(final RecyclerView recyclerView) {
        super.g(recyclerView);
        if (recyclerView instanceof RefreshRecyclerView) {
            ((RefreshRecyclerView) recyclerView).setOnResizeAnimationChangedListener(new RefreshRecyclerView.b(this, recyclerView) { // from class: com.xunmeng.pinduoduo.social.topic.guidance.a.d
                private final a b;
                private final RecyclerView c;

                @Override // com.xunmeng.pinduoduo.social.common.view.RefreshRecyclerView.b
                public void a(int i) {
                    this.b.h(this.c, i);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = recyclerView;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.base.c
    protected int c() {
        return 1;
    }
}
