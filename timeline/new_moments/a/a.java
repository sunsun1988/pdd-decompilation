package com.xunmeng.pinduoduo.timeline.new_moments.a;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.timeline.entity.Friend;
import com.xunmeng.pinduoduo.timeline.h.be;
import com.xunmeng.pinduoduo.timeline.new_moments.a.a;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends BaseLoadingListAdapter {
    private final List<Friend> c;
    private final ItemFlex d;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.new_moments.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0909a extends be {
        private final RoundedImageView h;
        private final FlexibleTextView i;
        private final FlexibleTextView j;
        private final FlexibleView k;
        private final FlexibleView l;
        private final IconSVGView m;
        private final LinearLayout n;
        private Friend o;

        public static C0909a a(ViewGroup viewGroup) {
            return new C0909a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0671, viewGroup, false));
        }

        private void p() {
            int i;
            int i2;
            int i3 = 0;
            boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.o).h(c.f23848a).j(false));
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

        public void e(Friend friend, boolean z, boolean z2) {
            boolean z3;
            float f;
            if (friend == null) {
                return;
            }
            this.o = friend;
            if (ScreenUtil.getDisplayWidth(this.itemView.getContext()) < ScreenUtil.dip2px(360.0f)) {
                z3 = true;
            } else {
                z3 = false;
            }
            int dip2px = ScreenUtil.dip2px(62.0f);
            float f2 = 12.0f;
            int dip2px2 = ScreenUtil.dip2px(12.0f);
            if (z3) {
                f = 75.0f;
            } else {
                f = 81.0f;
            }
            int dip2px3 = ScreenUtil.dip2px(f);
            int displayWidth = (((ScreenUtil.getDisplayWidth(this.itemView.getContext()) - dip2px) - dip2px2) - (dip2px3 * 3)) / 2;
            this.n.getLayoutParams().width = dip2px3;
            if (!z) {
                dip2px = displayWidth;
            }
            if (!z2) {
                dip2px2 = 0;
            }
            this.itemView.setPadding(dip2px, 0, dip2px2, 0);
            if (friend.getAvatar() != null && !TextUtils.isEmpty(friend.getAvatar())) {
                com.xunmeng.pinduoduo.social.common.util.e.c(this.itemView.getContext()).diskCacheStrategy(DiskCacheStrategy.SOURCE).load(friend.getAvatar()).centerCrop().into(this.h);
            }
            this.i.setText(friend.getDisplayName());
            this.j.setText(friend.getReason());
            FlexibleTextView flexibleTextView = this.j;
            if (!z3) {
                f2 = 13.0f;
            }
            flexibleTextView.setTextSize(1, f2);
            p();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(View view, View view2) {
            boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.o).h(d.f23849a).j(false));
            PLog.logI("MomentsFriendSubstitutionModuleItemHolder", "changeSelectStatus:old status=" + g, "0");
            EventTrackSafetyUtils.with(view.getContext()).pageElSn(7513292).append("impr_scid_list", "[]").append("scid", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.o).h(e.f23850a).j(com.pushsdk.a.d)).append("is_selected", !g ? 1 : 0).click().track();
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.o).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.a.f
                private final a.C0909a b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.g((Friend) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }

        protected C0909a(final View view) {
            super(view);
            this.h = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090bbe);
            this.i = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091ab4);
            this.j = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091ab6);
            this.m = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090bf7);
            this.k = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091eea);
            this.l = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091eed);
            this.n = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090ea9);
            view.setOnClickListener(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.a.b

                /* renamed from: a  reason: collision with root package name */
                private final a.C0909a f23843a;
                private final View b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f23843a.f(this.b, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23843a = this;
                    this.b = view;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g(Friend friend) {
            friend.setSelected(!friend.isSelected());
            p();
        }
    }

    public void a(List<Friend> list) {
        if (list != null) {
            this.c.clear();
            this.c.addAll(list);
            notifyDataSetChanged();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.d.getCount();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        if (viewHolder instanceof C0909a) {
            C0909a c0909a = (C0909a) viewHolder;
            Friend friend = (Friend) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i);
            boolean z2 = false;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            if (i == com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) - 1) {
                z2 = true;
            }
            c0909a.e(friend, z, z2);
        }
    }

    public a() {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        ItemFlex itemFlex = new ItemFlex();
        this.d = itemFlex;
        itemFlex.add(1, arrayList).build();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        return C0909a.a(viewGroup);
    }

    public List<Friend> b() {
        return this.c;
    }
}
