package com.xunmeng.pinduoduo.social.common.looper;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.User;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends RecyclerView.Adapter<a> {
    private final List<User> d = new LinkedList();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a extends RecyclerView.ViewHolder {
        private final RoundedImageView b;
        private final TextView c;

        public void a(User user) {
            if (user == null) {
                return;
            }
            if (this.b != null) {
                com.xunmeng.pinduoduo.social.common.util.e.e(this.itemView.getContext()).load(user.getAvatar()).centerCrop().transform(new com.xunmeng.pinduoduo.glide.a(this.itemView.getContext(), ScreenUtil.dip2px(0.5f), 167772160)).into(this.b);
            }
            TextView textView = this.c;
            if (textView != null) {
                l.O(textView, user.getDisplayName());
            }
        }

        public a(View view) {
            super(view);
            this.b = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090ace);
            this.c = (TextView) view.findViewById(R.id.tv_content);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: b */
    public void onBindViewHolder(a aVar, int i) {
        aVar.a((User) l.y(this.d, i));
    }

    public void c(List<User> list) {
        if (list != null) {
            this.d.clear();
            this.d.addAll(list);
            notifyDataSetChanged();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return l.u(this.d);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: a */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0561, viewGroup, false));
    }
}
