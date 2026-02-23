package com.xunmeng.pinduoduo.timeline.at_friends.b;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.social.common.entity.TransparentInfo;
import com.xunmeng.pinduoduo.social.common.util.e;
import com.xunmeng.pinduoduo.social.common.view.q;
import com.xunmeng.pinduoduo.social.common.view.r;
import com.xunmeng.pinduoduo.timeline.h.be;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends be {
    private RoundedImageView g;
    private TextView h;
    private FlexibleTextView i;
    private TransparentInfo.RemindUser j;

    public void e(TransparentInfo.RemindUser remindUser) {
        if (remindUser != null && this.h != null && this.i != null && this.g != null) {
            this.j = remindUser;
            z(true);
            l.O(this.h, remindUser.getDisplayName());
            if (TextUtils.isEmpty(remindUser.getReasonRemind())) {
                this.i.setVisibility(8);
            } else {
                this.i.setText(remindUser.getReasonRemind());
                this.i.setVisibility(0);
            }
            e.e(this.itemView.getContext()).centerCrop().load(remindUser.getAvatar()).into(this.g);
            return;
        }
        z(false);
    }

    public static a a(ViewGroup viewGroup) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05d0, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view, View view2) {
        if (this.j == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("other_scid", this.j.getScid());
            jSONObject.put("display_name", this.j.getDisplayName());
            jSONObject.put("avatar", this.j.getAvatar());
            com.xunmeng.pinduoduo.social.common.b.f(view.getContext(), jSONObject);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        NewEventTrackerUtils.with(view.getContext()).pageElSn(6519711).append("friend_scid", this.j.getScid()).click().track();
    }

    protected a(final View view) {
        super(view);
        this.g = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f0919c8);
        this.i = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091ae0);
        view.setOnClickListener(new q(this, view) { // from class: com.xunmeng.pinduoduo.timeline.at_friends.b.b
            private final a b;
            private final View c;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.f(this.c, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = view;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                r.a(this, view2);
            }
        });
    }
}
