package com.xunmeng.pinduoduo.timeline.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class FriendSelectView extends LinearLayout {
    private final RoundedImageView c;
    private final FlexibleTextView d;
    private final FlexibleTextView e;
    private final FlexibleView f;
    private final FlexibleView g;
    private final IconSVGView h;
    private FriendInfo i;

    public FriendSelectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setFriendRecInfo(FriendInfo friendInfo) {
        if (friendInfo == null) {
            setVisibility(4);
            return;
        }
        setVisibility(0);
        this.i = friendInfo;
        if (!TextUtils.isEmpty(friendInfo.getAvatar())) {
            com.xunmeng.pinduoduo.social.common.util.e.c(getContext()).diskCacheStrategy(DiskCacheStrategy.SOURCE).load(friendInfo.getAvatar()).centerCrop().into(this.c);
        }
        this.d.setText(com.xunmeng.pinduoduo.social.common.util.as.a(friendInfo.getDisplayName(), 4));
        this.e.setText(friendInfo.getReason());
        j();
    }

    private void j() {
        int i;
        int i2;
        int i3 = 0;
        boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.i).h(at.f24983a).j(false));
        IconSVGView iconSVGView = this.h;
        if (g) {
            i = 0;
        } else {
            i = 8;
        }
        iconSVGView.setVisibility(i);
        FlexibleView flexibleView = this.f;
        if (g) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        flexibleView.setVisibility(i2);
        FlexibleView flexibleView2 = this.g;
        if (g) {
            i3 = 8;
        }
        flexibleView2.setVisibility(i3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a(View view) {
        boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.i).h(au.f24984a).j(false));
        PLog.logI("FriendSelectView", "changeSelectStatus:old status=" + g, "0");
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.i).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.view.av
            private final FriendSelectView b;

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

    public FriendSelectView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0671, this);
        this.c = (RoundedImageView) inflate.findViewById(R.id.pdd_res_0x7f090bbe);
        this.d = (FlexibleTextView) inflate.findViewById(R.id.pdd_res_0x7f091ab4);
        this.e = (FlexibleTextView) inflate.findViewById(R.id.pdd_res_0x7f091ab6);
        this.h = (IconSVGView) inflate.findViewById(R.id.pdd_res_0x7f090bf7);
        this.f = (FlexibleView) inflate.findViewById(R.id.pdd_res_0x7f091eea);
        this.g = (FlexibleView) inflate.findViewById(R.id.pdd_res_0x7f091eed);
        inflate.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.view.as

            /* renamed from: a  reason: collision with root package name */
            private final FriendSelectView f24982a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f24982a.a(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24982a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(FriendInfo friendInfo) {
        friendInfo.setSelected(!friendInfo.isSelected());
        j();
    }
}
