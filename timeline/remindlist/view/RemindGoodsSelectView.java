package com.xunmeng.pinduoduo.timeline.remindlist.view;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.util.al;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.RecGoods;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.Remind;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class RemindGoodsSelectView extends ConstraintLayout {
    private RoundedImageView p;
    private TextView q;
    private IconSVGView r;
    private TextView s;
    private RecGoods t;

    public RemindGoodsSelectView(Context context) {
        this(context, null);
    }

    public RemindGoodsSelectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void v() {
        RecGoods recGoods = this.t;
        if (recGoods != null) {
            if (recGoods.isSelected()) {
                this.r.setVisibility(0);
                this.s.setVisibility(8);
                return;
            }
            this.r.setVisibility(8);
            this.s.setVisibility(0);
        }
    }

    public void n(final Remind remind, final RecGoods recGoods, int i, View.OnClickListener onClickListener) {
        this.t = recGoods;
        if (recGoods == null) {
            return;
        }
        setTag(remind);
        com.xunmeng.pinduoduo.social.common.util.e.a(getContext()).load(recGoods.getHdThumbUrl()).centerCrop().into(this.p);
        if (i == 1) {
            this.q.setVisibility(0);
            this.r.setVisibility(0);
            this.s.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, recGoods.getGoodsTagText());
            setOnClickListener(new View.OnClickListener(this, remind, recGoods) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.view.a

                /* renamed from: a  reason: collision with root package name */
                private final RemindGoodsSelectView f24662a;
                private final Remind b;
                private final RecGoods c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f24662a.o(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24662a = this;
                    this.b = remind;
                    this.c = recGoods;
                }
            });
            al.a(getContext()).g(R.color.pdd_res_0x7f060218).k(ScreenUtil.dip2px(2.0f)).l(ScreenUtil.dip2px(2.0f)).p(this.q);
            al.a(getContext()).m(ScreenUtil.dip2px(1.0f)).n(R.color.pdd_res_0x7f060089).g(R.color.pdd_res_0x7f060086).j(ScreenUtil.dip2px(7.0f)).p(this.r);
            al.a(getContext()).g(R.color.pdd_res_0x7f060218).m(ScreenUtil.dip2px(1.0f)).n(R.color.pdd_res_0x7f060086).j(ScreenUtil.dip2px(7.0f)).q(this.s);
            v();
            return;
        }
        this.q.setVisibility(8);
        this.r.setVisibility(8);
        this.s.setVisibility(8);
        setOnClickListener(onClickListener);
    }

    public RemindGoodsSelectView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        u();
    }

    private void u() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.pdd_res_0x7f0c06de, (ViewGroup) this, true);
        this.p = (RoundedImageView) inflate.findViewById(R.id.pdd_res_0x7f090aad);
        this.q = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0918ba);
        this.r = (IconSVGView) inflate.findViewById(R.id.pdd_res_0x7f091b2d);
        this.s = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091c31);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(Remind remind, RecGoods recGoods, View view) {
        com.xunmeng.pinduoduo.timeline.remindlist.d.c.a(getContext(), remind.getRemindSn(), remind.getInteractionStorageType()).pageElSn(7627942).append("goods_id", recGoods.getGoodsId()).click().track();
        recGoods.setSelected(!recGoods.isSelected());
        v();
    }
}
