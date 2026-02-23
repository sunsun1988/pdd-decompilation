package com.xunmeng.pinduoduo.friend.j;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h extends RecyclerView.ViewHolder {
    private boolean d;
    private com.xunmeng.pinduoduo.friend.adapter.aq e;
    private ImageView f;
    private TextView g;
    private View h;
    private View i;
    private View j;
    private View k;

    public static h a(ViewGroup viewGroup) {
        return new h(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c027b, viewGroup, false));
    }

    private void l() {
        ImageView imageView = this.f;
        if (imageView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 0);
            Animation animation = this.f.getAnimation();
            if (animation == null) {
                try {
                    animation = AnimationUtils.loadAnimation(this.itemView.getContext(), R.anim.pdd_res_0x7f01002c);
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
            if (animation != null) {
                this.f.startAnimation(animation);
            }
        }
    }

    private void m() {
        ImageView imageView = this.f;
        if (imageView != null && imageView.getVisibility() == 0) {
            Animation animation = this.f.getAnimation();
            if (animation != null) {
                animation.cancel();
            }
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.f, 8);
        }
    }

    public void b(com.xunmeng.pinduoduo.friend.adapter.aq aqVar, int i, boolean z, boolean z2, boolean z3) {
        int i2;
        this.e = aqVar;
        this.d = z;
        int i3 = 8;
        if (i > 0) {
            View view = this.k;
            if (z3) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i2);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.j, 0);
            if (z) {
                l();
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 8);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, ImString.getString((int) R.string.app_friend_un_handled_loading));
                this.itemView.setEnabled(false);
            } else {
                m();
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, ImString.getString(R.string.app_friend_un_handled_load_more, Integer.valueOf(i)));
                this.itemView.setEnabled(true);
            }
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.k, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.j, 8);
        }
        View view2 = this.i;
        if (z2) {
            i3 = 0;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view2, i3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(View view) {
        com.xunmeng.pinduoduo.friend.adapter.aq aqVar;
        if (!this.d && (aqVar = this.e) != null) {
            aqVar.a();
        }
    }

    private h(View view) {
        super(view);
        this.f = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b19);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f0918f2);
        this.h = view.findViewById(R.id.pdd_res_0x7f090b18);
        this.i = view.findViewById(R.id.pdd_res_0x7f09107a);
        this.j = view.findViewById(R.id.pdd_res_0x7f090de3);
        this.k = view.findViewById(R.id.pdd_res_0x7f09167b);
        view.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.friend.j.i
            private final h b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.c(view2);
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
        com.xunmeng.pinduoduo.social.common.util.al.a(view.getContext()).c(R.color.pdd_res_0x7f060363).e(R.color.pdd_res_0x7f060362).q(this.g);
    }
}
