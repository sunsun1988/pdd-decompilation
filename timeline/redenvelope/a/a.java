package com.xunmeng.pinduoduo.timeline.redenvelope.a;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.util.e;
import com.xunmeng.pinduoduo.social.common.view.q;
import com.xunmeng.pinduoduo.social.common.view.r;
import com.xunmeng.pinduoduo.timeline.entity.FriendOpRedEnvelopeModuleData;
import com.xunmeng.pinduoduo.timeline.redenvelope.a.a;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends RecyclerView.Adapter<C0913a> {

    /* renamed from: a  reason: collision with root package name */
    public boolean f24439a;
    private final List<FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo> f;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.redenvelope.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0913a extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        ImageView f24440a;
        FlexibleTextView b;
        FlexibleTextView c;
        FlexibleIconView d;
        View e;
        View f;

        public C0913a(View view) {
            super(view);
            this.f24440a = (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f090a97);
            this.b = (FlexibleTextView) this.itemView.findViewById(R.id.pdd_res_0x7f0907dd);
            this.c = (FlexibleTextView) this.itemView.findViewById(R.id.pdd_res_0x7f0907de);
            this.d = (FlexibleIconView) this.itemView.findViewById(R.id.pdd_res_0x7f090673);
            this.e = this.itemView.findViewById(R.id.pdd_res_0x7f0907d0);
            this.f = this.itemView.findViewById(R.id.pdd_res_0x7f0905d8);
        }
    }

    private String g(boolean z) {
        int i;
        if (z) {
            i = R.string.app_timeline_friend_op_packet_checkmark_v2;
        } else {
            i = R.string.app_timeline_friend_op_packet_checkmark_v3;
        }
        return ImString.getString(i);
    }

    private int h(boolean z) {
        if (z) {
            return -6984;
        }
        return -70219;
    }

    private void i(FlexibleIconView flexibleIconView, boolean z) {
        if (flexibleIconView != null) {
            flexibleIconView.setText(g(z));
            flexibleIconView.setTextColor(h(z));
        }
    }

    private void j(C0913a c0913a, FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo redEnvelopeItemInfo) {
        if (redEnvelopeItemInfo != null && !TextUtils.isEmpty(redEnvelopeItemInfo.getUser().getScid())) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("other_scid", redEnvelopeItemInfo.getUser().getScid());
                jSONObject.put("display_name", redEnvelopeItemInfo.getUser().getDisplayName());
                jSONObject.put("avatar", redEnvelopeItemInfo.getUser().getAvatar());
                com.xunmeng.pinduoduo.social.common.b.g(c0913a.itemView.getContext(), jSONObject, null);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: c */
    public void onBindViewHolder(final C0913a c0913a, int i) {
        final FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo redEnvelopeItemInfo;
        boolean z;
        if (i >= 0 && i < getItemCount() && (redEnvelopeItemInfo = (FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo) l.y(this.f, i)) != null) {
            User user = redEnvelopeItemInfo.getUser();
            c0913a.b.setText(user.getDisplayName());
            int i2 = 0;
            e.e(c0913a.itemView.getContext()).load(user.getAvatar()).centerCrop().transform(new com.xunmeng.pinduoduo.glide.a(c0913a.itemView.getContext())).into(c0913a.f24440a);
            c0913a.f24440a.setOnClickListener(new q(this, c0913a, redEnvelopeItemInfo) { // from class: com.xunmeng.pinduoduo.timeline.redenvelope.a.b
                private final a b;
                private final a.C0913a c;
                private final FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo d;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view) {
                    this.b.e(this.c, this.d, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = c0913a;
                    this.d = redEnvelopeItemInfo;
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public long getFastClickInterval() {
                    return r.b(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
                public void onClick(View view) {
                    r.a(this, view);
                }
            });
            c0913a.c.setText(redEnvelopeItemInfo.getRecReason());
            i(c0913a.d, redEnvelopeItemInfo.isSelected());
            c0913a.e.setOnClickListener(new View.OnClickListener(this, redEnvelopeItemInfo, c0913a) { // from class: com.xunmeng.pinduoduo.timeline.redenvelope.a.c

                /* renamed from: a  reason: collision with root package name */
                private final a f24441a;
                private final FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo b;
                private final a.C0913a c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f24441a.d(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24441a = this;
                    this.b = redEnvelopeItemInfo;
                    this.c = c0913a;
                }
            });
            if (i == getItemCount() - 1) {
                z = true;
            } else {
                z = false;
            }
            View view = c0913a.f;
            if (z) {
                i2 = 8;
            }
            l.T(view, i2);
            c0913a.d.setTextSize(1, 20.0f);
            c0913a.e.getLayoutParams().height = ScreenUtil.dip2px(60.0f);
            ((ViewGroup.MarginLayoutParams) c0913a.f24440a.getLayoutParams()).leftMargin = ScreenUtil.dip2px(12.0f);
            ((ViewGroup.MarginLayoutParams) c0913a.d.getLayoutParams()).rightMargin = ScreenUtil.dip2px(12.0f);
            ((ViewGroup.MarginLayoutParams) c0913a.f.getLayoutParams()).rightMargin = ScreenUtil.dip2px(12.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo redEnvelopeItemInfo, C0913a c0913a, View view) {
        if (!this.f24439a) {
            redEnvelopeItemInfo.setSelected(!redEnvelopeItemInfo.isSelected());
            i(c0913a.d, redEnvelopeItemInfo.isSelected());
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return l.u(this.f);
    }

    public a(List<FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo> list) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        arrayList.addAll(list);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: b */
    public C0913a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C0913a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c06bc, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(C0913a c0913a, FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo redEnvelopeItemInfo, View view) {
        j(c0913a, redEnvelopeItemInfo);
    }
}
