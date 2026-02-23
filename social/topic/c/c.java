package com.xunmeng.pinduoduo.social.topic.c;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.topic.entity.TopicBanner;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c extends a {
    private final RoundedImageView o;
    private final TextView p;
    private String q;

    public static c a(ViewGroup viewGroup, com.xunmeng.pinduoduo.social.topic.service.o oVar) {
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05a8, viewGroup, false), oVar);
    }

    public void m(TopicBanner topicBanner, String str) {
        if (topicBanner == null) {
            return;
        }
        this.q = str;
        this.itemView.setTag(topicBanner);
        com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(topicBanner.getImageUrl()).placeHolder(R.color.pdd_res_0x7f060086).error(R.color.pdd_res_0x7f060086).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).into(this.o);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.p, topicBanner.getDesc());
    }

    protected c(final View view, final com.xunmeng.pinduoduo.social.topic.service.o oVar) {
        super(view);
        this.o = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090b1f);
        this.p = (TextView) view.findViewById(R.id.pdd_res_0x7f091811);
        IconSVGView iconSVGView = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090032);
        if (iconSVGView != null) {
            iconSVGView.setOnClickListener(new View.OnClickListener(this, view, oVar) { // from class: com.xunmeng.pinduoduo.social.topic.c.d

                /* renamed from: a  reason: collision with root package name */
                private final c f22443a;
                private final View b;
                private final com.xunmeng.pinduoduo.social.topic.service.o c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f22443a.n(this.b, this.c, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22443a = this;
                    this.b = view;
                    this.c = oVar;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(View view, com.xunmeng.pinduoduo.social.topic.service.o oVar, View view2) {
        if (view.getTag() instanceof TopicBanner) {
            TopicBanner topicBanner = (TopicBanner) view.getTag();
            if (oVar != null) {
                oVar.P(topicBanner, (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(topicBanner.getActivityId()).j(com.pushsdk.a.d), "close", this.q);
            }
            EventTrackSafetyUtils.with(view.getContext()).pageElSn(6565109).click().track();
        }
    }
}
