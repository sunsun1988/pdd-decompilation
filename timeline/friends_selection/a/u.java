package com.xunmeng.pinduoduo.timeline.friends_selection.a;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.timeline.friends_selection.FriendsSelectorViewModel;
import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class u extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<FriendInfo> e;
    private Context f;
    private FriendsSelectorViewModel g;
    private boolean i;
    private FriendInfo j;
    private ItemFlex h = new ItemFlex();
    private a k = new a(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.a.v
        private final u b;

        @Override // com.xunmeng.pinduoduo.timeline.friends_selection.a.u.a
        public void a() {
            this.b.c();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.b = this;
        }
    };

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a();
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    static class b extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public FlexibleView f23158a;
        public FlexibleView b;
        private ImageView e;

        public void d(FriendInfo friendInfo, FriendInfo friendInfo2, View.OnClickListener onClickListener) {
            if (friendInfo == null) {
                return;
            }
            this.itemView.setTag(friendInfo);
            if (friendInfo.equals(friendInfo2)) {
                this.b.setVisibility(0);
            } else {
                this.b.setVisibility(8);
            }
            com.xunmeng.pinduoduo.social.common.util.e.e(this.itemView.getContext()).load(friendInfo.getAvatar()).transform(new CenterCrop(this.itemView.getContext()), new com.xunmeng.pinduoduo.glide.a(this.itemView.getContext(), ScreenUtil.dip2px(0.5f), 167772160)).build().into(this.e);
            if (onClickListener != null) {
                this.f23158a.setVisibility(8);
                this.e.setOnClickListener(onClickListener);
                return;
            }
            this.f23158a.setVisibility(8);
            this.f23158a.setClickable(false);
            this.e.setOnClickListener(null);
        }

        public b(View view) {
            super(view);
            this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f090bf5);
            this.f23158a = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f0909d7);
            this.b = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f0909d6);
        }

        public static b c(ViewGroup viewGroup) {
            return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0658, viewGroup, false));
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return b.c(viewGroup);
        }
        return com.xunmeng.pinduoduo.timeline.friends_selection.d.b.e(viewGroup, this.k);
    }

    public void a(final boolean z, final int i) {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, z, i) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.a.w
            private final u b;
            private final boolean c;
            private final int d;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.d(this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = z;
                this.d = i;
            }
        }).c("Pdd.SelectedAvatarAdapter");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(FriendInfo friendInfo, View view) {
        if (this.g.g().contains(friendInfo)) {
            this.g.c().setValue(friendInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c() {
        if (this.j != null && this.g.g().contains(this.j)) {
            this.g.c().setValue(this.j);
        } else if (!this.e.isEmpty()) {
            List<FriendInfo> list = this.e;
            FriendInfo friendInfo = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1);
            if (!this.g.n().contains(friendInfo)) {
                this.j = friendInfo;
            }
            notifyItemChanged(com.xunmeng.pinduoduo.aop_defensor.l.u(this.e) - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(boolean z, int i) {
        int indexOf = this.e.indexOf(this.j);
        this.j = null;
        if (indexOf >= 0) {
            notifyItemChanged(indexOf);
        }
        if (z) {
            if (!TextUtils.isEmpty(this.g.v())) {
                this.g.w(null);
                this.i = true;
            }
            notifyItemInserted(i);
        } else {
            notifyItemRemoved(i);
        }
        notifyItemRangeChanged(i, getItemCount() - i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.h.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.h.getItemViewType(i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof b) {
            final FriendInfo friendInfo = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.e, i);
            View.OnClickListener onClickListener = null;
            if (!this.g.n().contains(friendInfo)) {
                onClickListener = new View.OnClickListener(this, friendInfo) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.a.x

                    /* renamed from: a  reason: collision with root package name */
                    private final u f23159a;
                    private final FriendInfo b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f23159a.b(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f23159a = this;
                        this.b = friendInfo;
                    }
                };
            }
            ((b) viewHolder).d(friendInfo, this.j, onClickListener);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.timeline.friends_selection.d.b) {
            int displayWidth = (ScreenUtil.getDisplayWidth(viewHolder.itemView.getContext()) - (ScreenUtil.dip2px(48.0f) * com.xunmeng.pinduoduo.aop_defensor.l.u(this.e))) - ScreenUtil.dip2px(8.0f);
            if (displayWidth < ScreenUtil.dip2px(66.0f)) {
                displayWidth = ScreenUtil.dip2px(66.0f);
            }
            viewHolder.itemView.getLayoutParams().width = displayWidth;
            ((com.xunmeng.pinduoduo.timeline.friends_selection.d.b) viewHolder).f(this.e.isEmpty(), this.i);
            this.i = false;
        }
    }

    public u(Context context, FriendsSelectorViewModel friendsSelectorViewModel) {
        this.f = context;
        if (friendsSelectorViewModel != null) {
            this.e = friendsSelectorViewModel.g();
            this.g = friendsSelectorViewModel;
        } else {
            this.e = new ArrayList();
            this.g = new FriendsSelectorViewModel();
        }
        this.h.add(1, this.e).add(2).build();
    }
}
