package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class bh extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.b> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f23917a;
    private final TagCloudLayout h;

    private void l(TagCloudLayout tagCloudLayout, String str, List<User> list, final Moment moment) {
        if (com.android.efix.d.c(new Object[]{tagCloudLayout, str, list, moment}, this, f23917a, false, 23600).f1422a) {
            return;
        }
        tagCloudLayout.removeAllViews();
        tagCloudLayout.setMaxLines(Integer.MAX_VALUE);
        TextView textView = (TextView) LayoutInflater.from(tagCloudLayout.getContext()).inflate(R.layout.pdd_res_0x7f0c06d5, (ViewGroup) tagCloudLayout, false);
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
        tagCloudLayout.addView(textView);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            final User user = (User) V.next();
            if (user != null && !TextUtils.isEmpty(user.getAvatar())) {
                RoundedImageView roundedImageView = (RoundedImageView) LayoutInflater.from(tagCloudLayout.getContext()).inflate(R.layout.pdd_res_0x7f0c06d4, (ViewGroup) tagCloudLayout, false);
                com.xunmeng.pinduoduo.social.common.util.e.e(roundedImageView.getContext()).load(user.getAvatar()).centerCrop().into(roundedImageView);
                tagCloudLayout.addView(roundedImageView);
                roundedImageView.setOnClickListener(new View.OnClickListener(moment, user) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.bi

                    /* renamed from: a  reason: collision with root package name */
                    private final Moment f23918a;
                    private final User b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        com.xunmeng.pinduoduo.social.common.b.h(view, this.f23918a, this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f23918a = moment;
                        this.b = user;
                    }
                });
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, f23917a, false, 23588).f1422a) {
            return;
        }
        if (bVar.f() == null) {
            this.h.setVisibility(8);
        } else if (!com.xunmeng.pinduoduo.social.common.util.a.c(bVar.f())) {
            this.h.setVisibility(0);
            l(this.h, ImString.format(R.string.app_timeline_follow_buy_friend_v3, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(bVar.f()))), bVar.f(), bVar.f22316a);
        }
    }

    public bh(View view) {
        super(view);
        this.h = (TagCloudLayout) view.findViewById(R.id.pdd_res_0x7f091d65);
    }
}
