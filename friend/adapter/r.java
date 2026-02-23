package com.xunmeng.pinduoduo.friend.adapter;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class r extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final List<FriendInfo> e = new ArrayList();
    private ap f;

    public void a(List<FriendInfo> list, ap apVar) {
        if (list != null) {
            this.f = apVar;
            this.e.clear();
            this.e.addAll(list);
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(FriendInfo friendInfo, View view) {
        ap apVar = this.f;
        if (apVar != null) {
            apVar.b(friendInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(FriendInfo friendInfo, View view) {
        ap apVar = this.f;
        if (apVar != null) {
            apVar.c(friendInfo);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.e);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        com.xunmeng.pinduoduo.friend.j.g gVar = (com.xunmeng.pinduoduo.friend.j.g) viewHolder;
        final FriendInfo friendInfo = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.e, i);
        if (friendInfo == null) {
            return;
        }
        if (i == getItemCount() - 1) {
            z = true;
        } else {
            z = false;
        }
        gVar.i(z, friendInfo, true);
        gVar.c.setOnClickListener(new View.OnClickListener(this, friendInfo) { // from class: com.xunmeng.pinduoduo.friend.adapter.s

            /* renamed from: a  reason: collision with root package name */
            private final r f15368a;
            private final FriendInfo b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15368a.d(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15368a = this;
                this.b = friendInfo;
            }
        });
        gVar.e.setOnClickListener(new View.OnClickListener(friendInfo) { // from class: com.xunmeng.pinduoduo.friend.adapter.t

            /* renamed from: a  reason: collision with root package name */
            private final FriendInfo f15369a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                com.xunmeng.pinduoduo.social.common.b.f(view.getContext(), com.xunmeng.pinduoduo.friend.i.f.f(this.f15369a, false));
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15369a = friendInfo;
            }
        });
        gVar.f.setOnClickListener(new View.OnClickListener(this, friendInfo) { // from class: com.xunmeng.pinduoduo.friend.adapter.u

            /* renamed from: a  reason: collision with root package name */
            private final r f15370a;
            private final FriendInfo b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15370a.b(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15370a = this;
                this.b = friendInfo;
            }
        });
        gVar.b.setTextSize(1, 17.0f);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return com.xunmeng.pinduoduo.friend.j.g.g(viewGroup);
    }
}
