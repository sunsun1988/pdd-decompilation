package com.xunmeng.pinduoduo.sharecomment.a;

import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.efix.d;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.sharecomment.a.a;
import com.xunmeng.pinduoduo.sharecomment.entity.GroupFriendsResponse;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.r;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends RecyclerView.Adapter<C0854a> {

    /* renamed from: a  reason: collision with root package name */
    public b f20816a;
    private List<GroupFriendsResponse.a> g = new ArrayList();
    private boolean h = true;
    private int i = 0;
    private int j = 7;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sharecomment.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public class C0854a extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f20817a;
        private final ImageView e;
        private final TextView f;
        private final TextView g;

        public void c(final GroupFriendsResponse.a aVar, int i) {
            SpannableString spannableString;
            SpannableString spannableString2;
            if (d.c(new Object[]{aVar, new Integer(i)}, this, f20817a, false, 12049).f1422a) {
                return;
            }
            String c = aVar.c();
            if (c != null) {
                GlideUtils.with(this.itemView.getContext()).load(c).quality(GlideUtils.ImageQuality.FAST).build().into(this.e);
            }
            if (aVar.b() != null) {
                l.O(this.f, aVar.b());
            }
            int g = aVar.g();
            String str = com.pushsdk.a.d;
            if (g != 1) {
                if (g != 2) {
                    if (g != 3) {
                        spannableString2 = new SpannableString(com.pushsdk.a.d);
                    } else {
                        this.g.setBackgroundResource(0);
                        int d = aVar.d() / 100;
                        if (d >= 0) {
                            str = String.valueOf(d);
                        }
                        spannableString = new SpannableString(ImString.format(R.string.share_comment_group_has_earned, str));
                        spannableString.setSpan(new ForegroundColorSpan(r.b(ImString.get(R.string.share_comment_group_has_earned_color), -1)), 2, l.m(str) + 2, 33);
                        this.g.setTextColor(r.b(ImString.get(R.string.share_comment_group_has_share_color), -1));
                    }
                } else {
                    this.g.setBackgroundResource(0);
                    spannableString2 = new SpannableString(ImString.get(R.string.share_comment_group_has_share));
                    this.g.setTextColor(r.b(ImString.get(R.string.share_comment_group_has_share_color), -1));
                }
                l.O(this.g, spannableString2);
                this.itemView.setOnClickListener(new View.OnClickListener(this, aVar) { // from class: com.xunmeng.pinduoduo.sharecomment.a.b

                    /* renamed from: a  reason: collision with root package name */
                    private final a.C0854a f20818a;
                    private final GroupFriendsResponse.a b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f20818a.d(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f20818a = this;
                        this.b = aVar;
                    }
                });
            }
            int d2 = aVar.d() / 100;
            if (d2 >= 0) {
                str = String.valueOf(d2);
            }
            spannableString = new SpannableString(ImString.format(R.string.share_comment_group_share, str));
            spannableString.setSpan(new ForegroundColorSpan(r.b(ImString.get(R.string.share_comment_group_share_color), -1)), 1, l.m(str) + 1, 33);
            this.g.setTextColor(-1);
            this.g.setBackgroundResource(R.drawable.pdd_res_0x7f0703de);
            spannableString2 = spannableString;
            l.O(this.g, spannableString2);
            this.itemView.setOnClickListener(new View.OnClickListener(this, aVar) { // from class: com.xunmeng.pinduoduo.sharecomment.a.b

                /* renamed from: a  reason: collision with root package name */
                private final a.C0854a f20818a;
                private final GroupFriendsResponse.a b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f20818a.d(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20818a = this;
                    this.b = aVar;
                }
            });
        }

        public C0854a(View view) {
            super(view);
            this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f090acb);
            this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f0919bc);
            this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f0916d4);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(GroupFriendsResponse.a aVar, View view) {
            if (a.this.f20816a != null) {
                a.this.f20816a.d(aVar);
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface b {
        void d(GroupFriendsResponse.a aVar);

        void e();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: c */
    public void onBindViewHolder(C0854a c0854a, int i) {
        if (i < l.u(this.g)) {
            c0854a.c((GroupFriendsResponse.a) l.y(this.g, i), i);
        }
        if (this.h && this.i - i < this.j) {
            this.h = false;
            b bVar = this.f20816a;
            if (bVar != null) {
                bVar.e();
            }
        }
    }

    public void d(List<GroupFriendsResponse.a> list, boolean z) {
        if (list != null && !list.isEmpty()) {
            this.g.addAll(list);
            this.i = l.u(this.g);
        }
        this.h = z;
        notifyDataSetChanged();
    }

    public int e() {
        List<GroupFriendsResponse.a> list = this.g;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        List<GroupFriendsResponse.a> list2 = this.g;
        GroupFriendsResponse.a aVar = (GroupFriendsResponse.a) l.y(list2, l.u(list2) - 1);
        if (aVar == null) {
            return 0;
        }
        return aVar.e();
    }

    public void f(GroupFriendsResponse.a aVar) {
        if (this.g.contains(aVar) && aVar.g() == 1) {
            aVar.h(2);
            notifyDataSetChanged();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return l.u(this.g);
    }

    public a(b bVar) {
        this.f20816a = bVar;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: b */
    public C0854a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C0854a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c04f7, viewGroup, false));
    }
}
