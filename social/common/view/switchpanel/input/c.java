package com.xunmeng.pinduoduo.social.common.view.switchpanel.input;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.social.common.entity.CommentPostcard;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends RecyclerView.Adapter<a> {
    private List<CommentPostcard> e = new ArrayList();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a extends RecyclerView.ViewHolder {
        private TextView d;
        private ImageView e;
        private TextView f;

        public static a a(ViewGroup viewGroup) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0557, viewGroup, false));
        }

        public void b(CommentPostcard commentPostcard) {
            if (commentPostcard == null) {
                return;
            }
            if (!TextUtils.isEmpty(commentPostcard.getGoodsId())) {
                l.O(this.d, commentPostcard.getGoodsName());
                com.xunmeng.pinduoduo.social.common.util.e.c(this.itemView.getContext()).load(com.xunmeng.pinduoduo.arch.foundation.b.f.c(commentPostcard.getThumbUrl()).j(com.pushsdk.a.d)).build().into(this.e);
            } else if (!TextUtils.isEmpty(commentPostcard.getMallId())) {
                l.O(this.d, commentPostcard.getMallName());
                com.xunmeng.pinduoduo.social.common.util.e.c(this.itemView.getContext()).load(com.xunmeng.pinduoduo.arch.foundation.b.f.c(commentPostcard.getMallLogo()).j(com.pushsdk.a.d)).build().into(this.e);
            }
            this.f.setTag(commentPostcard);
        }

        a(View view) {
            super(view);
            this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f0918c2);
            this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f090aa5);
            TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0917a5);
            this.f = textView;
            textView.setOnClickListener(d.f22201a);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void c(View view) {
            if (view.getTag() instanceof CommentPostcard) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000751V", "0");
                Message0 message0 = new Message0("moments_comment_selected_postcard_delete_changed");
                message0.put("comment_goods", view.getTag());
                MessageCenter.getInstance().send(message0);
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: b */
    public void onBindViewHolder(a aVar, int i) {
        aVar.b((CommentPostcard) l.y(this.e, i));
    }

    public void c(List<CommentPostcard> list) {
        if (list != null) {
            this.e.clear();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                CommentPostcard commentPostcard = (CommentPostcard) V.next();
                if (commentPostcard != null && TextUtils.isEmpty(commentPostcard.getGoodsId()) && TextUtils.isEmpty(commentPostcard.getMallId())) {
                    V.remove();
                }
            }
            this.e.addAll(list);
            notifyDataSetChanged();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return l.u(this.e);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: a */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return a.a(viewGroup);
    }

    public List<CommentPostcard> d() {
        return this.e;
    }
}
