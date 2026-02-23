package com.xunmeng.pinduoduo.social.mall.a.b;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.entity.MallFeedVideo;
import com.xunmeng.pinduoduo.ui.widget.RatioRoundedImageView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class aq extends com.xunmeng.pinduoduo.social.mall.base.a.a.c<com.xunmeng.pinduoduo.social.mall.a.c.l> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22267a;
    private final RatioRoundedImageView f;

    @Override // com.xunmeng.pinduoduo.social.mall.base.a.a.c, com.xunmeng.pinduoduo.social.mall.base.a.a.a
    /* renamed from: b */
    public void d(com.xunmeng.pinduoduo.social.mall.a.c.l lVar) {
        if (com.android.efix.d.c(new Object[]{lVar}, this, f22267a, false, 14191).f1422a) {
            return;
        }
        super.d(lVar);
        MallFeedVideo mallFeedVideo = lVar.f22283a;
        if (!TextUtils.isEmpty(mallFeedVideo.getCoverImageUrl())) {
            com.xunmeng.pinduoduo.social.common.util.e.c(this.itemView.getContext()).load(mallFeedVideo.getCoverImageUrl()).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).centerCrop().into(this.f);
        }
    }

    public aq(View view, RecyclerView recyclerView) {
        super(view, recyclerView);
        RatioRoundedImageView ratioRoundedImageView = (RatioRoundedImageView) view.findViewById(R.id.pdd_res_0x7f091399);
        this.f = ratioRoundedImageView;
        ratioRoundedImageView.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.social.mall.a.b.ar
            private final aq b;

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

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(View view) {
        v(view, com.xunmeng.pinduoduo.social.mall.c.c.b(view.getContext(), this.s, this.o).pageElSn(8590634).click().track());
    }
}
