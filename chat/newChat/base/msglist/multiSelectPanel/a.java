package com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends RecyclerView.Adapter<C0551a> {

    /* renamed from: a  reason: collision with root package name */
    public b f12666a;
    private List<MultiSelectBottomEntity> f;
    private Context g;
    private boolean h = false;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void a(int i);
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0551a extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public ImageView f12667a;
        public TextView b;

        public C0551a(View view) {
            super(view);
            this.f12667a = (ImageView) view.findViewById(R.id.pdd_res_0x7f09098c);
            this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f0916aa);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: b */
    public C0551a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C0551a(LayoutInflater.from(this.g).inflate(R.layout.pdd_res_0x7f0c0129, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: c */
    public void onBindViewHolder(C0551a c0551a, final int i) {
        com.xunmeng.pinduoduo.aop_defensor.l.O(c0551a.b, ((MultiSelectBottomEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f, i)).getContent());
        if (this.h) {
            c0551a.b.setTextColor(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#FF9C9C9C"));
        } else {
            c0551a.b.setTextColor(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#FF58595B"));
        }
        int type = ((MultiSelectBottomEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f, i)).getType();
        if (type != 0) {
            if (type != 1) {
                if (type == 2) {
                    if (this.h) {
                        c0551a.f12667a.setImageResource(R.drawable.pdd_res_0x7f070167);
                    } else {
                        c0551a.f12667a.setImageResource(R.drawable.pdd_res_0x7f070166);
                    }
                }
            } else if (this.h) {
                c0551a.f12667a.setImageResource(R.drawable.pdd_res_0x7f070165);
            } else {
                c0551a.f12667a.setImageResource(R.drawable.pdd_res_0x7f070164);
            }
        } else if (this.h) {
            c0551a.f12667a.setImageResource(R.drawable.pdd_res_0x7f070169);
        } else {
            c0551a.f12667a.setImageResource(R.drawable.pdd_res_0x7f070168);
        }
        c0551a.itemView.setOnClickListener(new View.OnClickListener(this, i) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.b

            /* renamed from: a  reason: collision with root package name */
            private final a f12668a;
            private final int b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f12668a.e(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12668a = this;
                this.b = i;
            }
        });
    }

    public void d(boolean z) {
        this.h = z;
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(int i, View view) {
        b bVar = this.f12666a;
        if (bVar != null) {
            bVar.a(((MultiSelectBottomEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f, i)).getType());
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.f);
    }

    public a(Context context, List<MultiSelectBottomEntity> list) {
        this.g = context;
        this.f = list;
    }
}
