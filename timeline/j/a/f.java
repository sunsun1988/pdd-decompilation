package com.xunmeng.pinduoduo.timeline.j.a;

import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.social.common.entity.StarFriendEntity;
import com.xunmeng.pinduoduo.timeline.h.be;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class f extends be {

    /* renamed from: a  reason: collision with root package name */
    public final TextView f23414a;
    private final RoundedImageView h;
    private final RoundedImageView i;
    private StarFriendEntity j;

    public static f e(ViewGroup viewGroup) {
        return new f(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c067d, viewGroup, false));
    }

    public void f(StarFriendEntity starFriendEntity, boolean z) {
        StarFriendEntity starFriendEntity2;
        int i;
        if (starFriendEntity == null) {
            return;
        }
        this.j = starFriendEntity;
        View view = this.itemView;
        if (z) {
            starFriendEntity2 = starFriendEntity;
        } else {
            starFriendEntity2 = null;
        }
        view.setTag(starFriendEntity2);
        boolean z2 = !starFriendEntity.getUnReadBroadcastSnSet().isEmpty();
        String str = ImString.get(R.string.app_timeline_top_ugc_star_friend_unread_text);
        if (!z2) {
            str = starFriendEntity.getDisplayName();
        }
        RoundedImageView roundedImageView = this.i;
        if (z2) {
            i = 0;
        } else {
            i = 8;
        }
        roundedImageView.setVisibility(i);
        com.xunmeng.pinduoduo.social.common.util.e.e(this.itemView.getContext()).load(starFriendEntity.getAvatar()).centerCrop().into(this.h);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.f23414a, str);
    }

    public f(final View view) {
        super(view);
        this.h = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090c54);
        this.f23414a = (TextView) view.findViewById(R.id.pdd_res_0x7f091bfd);
        this.i = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f091eec);
        view.setOnTouchListener(new View.OnTouchListener(view) { // from class: com.xunmeng.pinduoduo.timeline.j.a.g

            /* renamed from: a  reason: collision with root package name */
            private final View f23415a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return f.g(this.f23415a, view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23415a = view;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean g(View view, View view2, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                view.setAlpha(1.0f);
                return false;
            }
            return false;
        }
        view.setAlpha(0.5f);
        return false;
    }
}
