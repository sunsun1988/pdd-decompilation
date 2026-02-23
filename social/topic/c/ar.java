package com.xunmeng.pinduoduo.social.topic.c;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.topic.entity.TopicAdditionRankModule;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ar extends a {

    /* renamed from: a  reason: collision with root package name */
    public TopicAdditionRankModule f22426a;
    private final TextView p;
    private final TextView q;
    private final RelativeLayout r;
    private IconSVGView s;
    private final com.xunmeng.pinduoduo.social.common.view.q t;

    public static ar m(ViewGroup viewGroup) {
        return new ar(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05ab, viewGroup, false));
    }

    private void u() {
        EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(6867005).click().track();
    }

    public void n(TopicAdditionRankModule topicAdditionRankModule) {
        if (topicAdditionRankModule == null) {
            return;
        }
        this.f22426a = topicAdditionRankModule;
        IconSVGView iconSVGView = this.s;
        if (iconSVGView != null) {
            iconSVGView.setVisibility(0);
        }
        this.r.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.p, topicAdditionRankModule.getTitle());
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, topicAdditionRankModule.getSubTitle());
        com.xunmeng.pinduoduo.social.common.util.al.a(this.itemView.getContext()).g(R.color.pdd_res_0x7f060086).h(R.color.pdd_res_0x7f0602a9).p(this.r);
    }

    private ar(View view) {
        super(view);
        this.t = new com.xunmeng.pinduoduo.social.common.view.q() { // from class: com.xunmeng.pinduoduo.social.topic.c.ar.1
            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                if (ar.this.f22426a != null) {
                    RouterService.getInstance().builder(ar.this.itemView.getContext(), ar.this.f22426a.getLinkUrl()).r();
                }
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return com.xunmeng.pinduoduo.social.common.view.r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
            }
        };
        this.p = (TextView) view.findViewById(R.id.tv_title);
        this.s = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090ad4);
        this.q = (TextView) view.findViewById(R.id.pdd_res_0x7f091bbe);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f091409);
        this.r = relativeLayout;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.social.topic.c.as

                /* renamed from: a  reason: collision with root package name */
                private final ar f22427a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f22427a.o(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22427a = this;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(View view) {
        u();
        this.t.onClick(view);
    }
}
