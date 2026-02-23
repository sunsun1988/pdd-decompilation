package com.xunmeng.pinduoduo.timeline.j.a;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.StarFriendEntity;
import com.xunmeng.pinduoduo.timeline.h.be;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class k extends be {
    private final RoundedImageView g;
    private final TextView h;
    private StarFriendEntity i;
    private final RoundedImageView j;
    private final FlexibleIconView k;

    public static k a(ViewGroup viewGroup) {
        return new k(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c067e, viewGroup, false));
    }

    private void l() {
        int i;
        StarFriendEntity starFriendEntity = this.i;
        if (starFriendEntity == null) {
            return;
        }
        boolean isSelected = starFriendEntity.isSelected();
        FlexibleIconView flexibleIconView = this.k;
        int i2 = 0;
        if (isSelected) {
            i = 0;
        } else {
            i = 8;
        }
        flexibleIconView.setVisibility(i);
        RoundedImageView roundedImageView = this.j;
        if (isSelected) {
            i2 = 8;
        }
        roundedImageView.setVisibility(i2);
    }

    public void e(StarFriendEntity starFriendEntity, boolean z) {
        StarFriendEntity starFriendEntity2;
        if (starFriendEntity == null) {
            return;
        }
        this.i = starFriendEntity;
        View view = this.itemView;
        if (z) {
            starFriendEntity2 = starFriendEntity;
        } else {
            starFriendEntity2 = null;
        }
        view.setTag(starFriendEntity2);
        com.xunmeng.pinduoduo.social.common.util.e.e(this.itemView.getContext()).load(starFriendEntity.getAvatar()).centerCrop().into(this.g);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, starFriendEntity.getDisplayName());
        l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view, View view2) {
        StarFriendEntity starFriendEntity = this.i;
        if (starFriendEntity != null && !TextUtils.isEmpty(starFriendEntity.getScid())) {
            EventTrackSafetyUtils.with(view.getContext()).pageElSn(5651064).appendSafely("scid", this.i.getScid()).click().track();
            PLog.logI("TopUgc.StarFriendItemHolder", "changeSelectStatus:old status=" + this.i.isSelected(), "0");
            StarFriendEntity starFriendEntity2 = this.i;
            starFriendEntity2.setSelected(starFriendEntity2.isSelected() ^ true);
            l();
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075dR", "0");
    }

    public k(final View view) {
        super(view);
        this.g = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090c54);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f091bfd);
        this.k = (FlexibleIconView) view.findViewById(R.id.pdd_res_0x7f090bf7);
        this.j = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f091eed);
        view.setOnClickListener(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.timeline.j.a.l

            /* renamed from: a  reason: collision with root package name */
            private final k f23416a;
            private final View b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f23416a.f(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23416a = this;
                this.b = view;
            }
        });
    }
}
