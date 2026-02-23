package com.xunmeng.pinduoduo.friend.j;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView;
import com.xunmeng.pinduoduo.friend.j.u;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.util.as;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class u extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public FriendInfo f15501a;
    private final RoundedImageView e;
    private final FlexibleTextView f;
    private final FlexibleTextView g;
    private final FlexibleView h;
    private final FlexibleView i;
    private final IconSVGView j;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.friend.j.u$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements View.OnClickListener {
        AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(u.this.f15501a).h(w.f15504a).j(false));
            PLog.logI("Pdd.FriendRecItemHolderV2", "changeSelectStatus:old status=" + g, "0");
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(u.this.f15501a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.friend.j.x
                private final u.AnonymousClass1 b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.b((FriendInfo) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b(FriendInfo friendInfo) {
            friendInfo.setSelected(!friendInfo.isSelected());
            u.this.d();
        }
    }

    public static u b(ViewGroup viewGroup) {
        return new u(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0665, viewGroup, false));
    }

    public void c(FriendInfo friendInfo) {
        if (friendInfo == null) {
            return;
        }
        this.f15501a = friendInfo;
        if (friendInfo.getAvatar() != null && !TextUtils.isEmpty(friendInfo.getAvatar())) {
            com.xunmeng.pinduoduo.social.common.util.e.c(this.itemView.getContext()).diskCacheStrategy(DiskCacheStrategy.SOURCE).load(friendInfo.getAvatar()).centerCrop().into(this.e);
        }
        this.f.setText(as.a(friendInfo.getDisplayName(), 4));
        g.l(this.f15501a, this.g);
        d();
    }

    public void d() {
        int i;
        int i2;
        int i3 = 0;
        boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f15501a).h(v.f15503a).j(false));
        IconSVGView iconSVGView = this.j;
        if (g) {
            i = 0;
        } else {
            i = 8;
        }
        iconSVGView.setVisibility(i);
        FlexibleView flexibleView = this.h;
        if (g) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        flexibleView.setVisibility(i2);
        FlexibleView flexibleView2 = this.i;
        if (g) {
            i3 = 8;
        }
        flexibleView2.setVisibility(i3);
    }

    protected u(View view) {
        super(view);
        this.e = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090bbe);
        this.f = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091ab4);
        this.g = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091ab6);
        this.j = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090bf7);
        this.h = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091eea);
        this.i = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091eed);
        view.setOnClickListener(new AnonymousClass1());
    }
}
