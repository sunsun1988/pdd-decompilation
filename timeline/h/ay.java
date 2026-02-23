package com.xunmeng.pinduoduo.timeline.h;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.timeline.entity.LittleFriendRecInfo;
import com.xunmeng.pinduoduo.timeline.h.ay;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ay extends be {

    /* renamed from: a  reason: collision with root package name */
    public LittleFriendRecInfo f23356a;
    private final RoundedImageView h;
    private final FlexibleTextView i;
    private final FlexibleTextView j;
    private final FlexibleView k;
    private final FlexibleView l;
    private final IconSVGView m;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.h.ay$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f23357a;

        AnonymousClass1(View view) {
            this.f23357a = view;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(ay.this.f23356a).h(ba.f23360a).j(false));
            PLog.logI("MomentsFriendsRecLittleItemHolder", "changeSelectStatus:old status=" + g, "0");
            EventTrackSafetyUtils.with(this.f23357a.getContext()).pageElSn(5180552).append("scid", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(ay.this.f23356a).h(bb.f23361a).j(com.pushsdk.a.d)).append("select_state", g ? 1 : 0).append(BaseFragment.EXTRA_KEY_SCENE, com.xunmeng.pinduoduo.arch.foundation.b.f.c(ay.this.f23356a).h(bc.f23362a).j(0)).click().track();
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(ay.this.f23356a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.h.bd
                private final ay.AnonymousClass1 b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.c((LittleFriendRecInfo) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(LittleFriendRecInfo littleFriendRecInfo) {
            littleFriendRecInfo.setSelected(!littleFriendRecInfo.isSelected());
            ay.this.g();
        }
    }

    public static ay e(ViewGroup viewGroup) {
        return new ay(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0671, viewGroup, false));
    }

    public void f(LittleFriendRecInfo littleFriendRecInfo) {
        if (littleFriendRecInfo == null) {
            return;
        }
        this.f23356a = littleFriendRecInfo;
        if (littleFriendRecInfo.getAvatar() != null && !TextUtils.isEmpty(littleFriendRecInfo.getAvatar())) {
            com.xunmeng.pinduoduo.social.common.util.e.c(this.itemView.getContext()).diskCacheStrategy(DiskCacheStrategy.SOURCE).load(littleFriendRecInfo.getAvatar()).centerCrop().into(this.h);
        }
        this.i.setText(com.xunmeng.pinduoduo.social.common.util.as.a(littleFriendRecInfo.getDisplayName(), 4));
        this.j.setText(littleFriendRecInfo.getReason());
        g();
    }

    public void g() {
        int i;
        int i2;
        int i3 = 0;
        boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f23356a).h(az.f23358a).j(false));
        IconSVGView iconSVGView = this.m;
        if (g) {
            i = 0;
        } else {
            i = 8;
        }
        iconSVGView.setVisibility(i);
        FlexibleView flexibleView = this.k;
        if (g) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        flexibleView.setVisibility(i2);
        FlexibleView flexibleView2 = this.l;
        if (g) {
            i3 = 8;
        }
        flexibleView2.setVisibility(i3);
    }

    protected ay(View view) {
        super(view);
        this.h = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090bbe);
        this.i = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091ab4);
        this.j = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091ab6);
        this.m = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090bf7);
        this.k = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091eea);
        this.l = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091eed);
        view.setOnClickListener(new AnonymousClass1(view));
    }
}
