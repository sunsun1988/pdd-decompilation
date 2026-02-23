package com.xunmeng.pinduoduo.social.topic.c;

import android.support.v4.content.ContextCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class at extends au implements com.xunmeng.pinduoduo.social.common.view.q {
    private final TextView u;
    private final ImageView v;

    private String x(int i) {
        if (i == 1) {
            return "https://commimg.pddpic.com/upload/pxq/a742625e-f3c7-47ce-a7f6-721c3236c6fd.png.slim.png";
        }
        if (i == 2) {
            return "https://commimg.pddpic.com/upload/pxq/cfc2739f-56f1-4b29-8c65-72bc6e40a7aa.png.slim.png";
        }
        if (i == 3) {
            return "https://commimg.pddpic.com/upload/pxq/f5167de4-bf7d-4642-9114-801ab8b06fdb.png.slim.png";
        }
        return "https://commimg.pddpic.com/upload/pxq/13041f6e-c03e-4333-8e3f-8d08db34493c.png.slim.png";
    }

    public static at m(ViewGroup viewGroup) {
        return new at(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05c3, viewGroup, false));
    }

    private int w(int i) {
        if (i < 10) {
            return 14;
        }
        if (i < 100) {
            return 13;
        }
        return 12;
    }

    @Override // com.xunmeng.pinduoduo.social.topic.c.au
    protected void o() {
        if (this.r != null && this.p != null) {
            this.r.setText(this.p.getDescRank());
        }
    }

    public at(View view) {
        super(view);
        this.u = (TextView) view.findViewById(R.id.pdd_res_0x7f091aac);
        this.v = (ImageView) view.findViewById(R.id.pdd_res_0x7f090bbb);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090754);
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        View findViewById = view.findViewById(R.id.pdd_res_0x7f091b61);
        if (findViewById != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 8);
        }
        if (this.q != null) {
            this.q.setVisibility(0);
            this.q.setClickable(false);
        }
        if (this.r != null) {
            this.r.setVisibility(0);
            this.r.getRender().aI(ContextCompat.getColor(view.getContext(), R.color.pdd_res_0x7f06024d));
        }
    }

    @Override // com.xunmeng.pinduoduo.social.topic.c.au
    public void n(TopicMoment topicMoment, UniversalDetailConDef universalDetailConDef, int i) {
        int i2;
        int i3;
        super.n(topicMoment, universalDetailConDef, i);
        if (topicMoment != null) {
            TextView textView = this.u;
            if (textView != null) {
                if (topicMoment.getItemPosition() + 1 > 3) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                textView.setVisibility(i3);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.u, String.valueOf(topicMoment.getItemPosition() + 1));
                this.u.setTextSize(1, w((topicMoment.getItemPosition() + 1) * 10));
            }
            com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(x(topicMoment.getItemPosition() + 1)).into(this.v);
            int dip2px = ScreenUtil.dip2px(12.0f);
            if (topicMoment.getItemPosition() == 0) {
                i2 = ScreenUtil.dip2px(37.0f);
            } else {
                i2 = dip2px;
            }
            this.itemView.setPadding(dip2px, i2, dip2px, 0);
        }
    }
}
