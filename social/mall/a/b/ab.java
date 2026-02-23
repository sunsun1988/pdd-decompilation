package com.xunmeng.pinduoduo.social.mall.a.b;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.social.mall.entity.MallInfo;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ab extends com.xunmeng.pinduoduo.social.mall.base.a.a.c<com.xunmeng.pinduoduo.social.mall.a.c.g> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22260a;
    private final RoundedImageView f;
    private final TextView g;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void e(View view) {
        MallInfo mallInfo;
        if (!com.android.efix.d.c(new Object[]{view}, this, f22260a, false, 14173).f1422a && this.s != null && (mallInfo = this.s.getMallInfo()) != null && !TextUtils.isEmpty(mallInfo.getLinkUrl()) && !q()) {
            RouterService.getInstance().go(view.getContext(), mallInfo.getLinkUrl(), com.xunmeng.pinduoduo.social.mall.c.c.b(view.getContext(), this.s, this.o).pageElSn(8609705).click().track());
        }
    }

    @Override // com.xunmeng.pinduoduo.social.mall.base.a.a.c, com.xunmeng.pinduoduo.social.mall.base.a.a.a
    /* renamed from: b */
    public void d(com.xunmeng.pinduoduo.social.mall.a.c.g gVar) {
        if (com.android.efix.d.c(new Object[]{gVar}, this, f22260a, false, 14170).f1422a) {
            return;
        }
        super.d(gVar);
        MallInfo mallInfo = gVar.f22282a;
        com.xunmeng.pinduoduo.social.common.util.e.e(this.itemView.getContext()).load(mallInfo.getAvatar()).centerCrop().into(this.f);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, mallInfo.getDisplayName());
    }

    public ab(View view, RecyclerView recyclerView) {
        super(view, recyclerView);
        RoundedImageView roundedImageView = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f091388);
        this.f = roundedImageView;
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0919bc);
        this.g = textView;
        roundedImageView.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.social.mall.a.b.ac
            private final ab b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.e(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return com.xunmeng.pinduoduo.social.common.view.r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
            }
        });
        textView.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.social.mall.a.b.ad
            private final ab b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.e(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return com.xunmeng.pinduoduo.social.common.view.r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
            }
        });
    }
}
