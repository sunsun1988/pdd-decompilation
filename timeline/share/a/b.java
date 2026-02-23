package com.xunmeng.pinduoduo.timeline.share.a;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends RecyclerView.Adapter {
    private Context b;
    private a c;
    private List<String> d = new ArrayList();

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a(String str);
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.share.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0916b extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public a f24862a;
        public String b;
        private TextView e;
        private final View.OnClickListener f;

        public static C0916b c(ViewGroup viewGroup) {
            return new C0916b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c067a, viewGroup, false));
        }

        public void d(String str, a aVar, boolean z) {
            int i;
            l.O(this.e, str);
            this.b = str;
            this.f24862a = aVar;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
            if (z) {
                i = ScreenUtil.dip2px(20.0f);
            } else {
                i = 0;
            }
            marginLayoutParams.rightMargin = i;
        }

        private C0916b(View view) {
            super(view);
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.timeline.share.a.b.b.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (C0916b.this.f24862a != null && !TextUtils.isEmpty(C0916b.this.b)) {
                        C0916b.this.f24862a.a(C0916b.this.b);
                    }
                }
            };
            this.f = onClickListener;
            this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091c78);
            view.setOnClickListener(onClickListener);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 1) {
            return C0916b.c(viewGroup);
        }
        TextView textView = new TextView(this.b);
        textView.setTextColor(-6513508);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        l.O(textView, ImString.getString((int) R.string.app_timeline_share_selected_words_header));
        textView.setPadding(ScreenUtil.dip2px(20.0f), 0, 0, 0);
        textView.setLayoutParams(new RecyclerView.LayoutParams(-2, ScreenUtil.dip2px(28.0f)));
        return new RecyclerView.ViewHolder(textView) { // from class: com.xunmeng.pinduoduo.timeline.share.a.b.1
        };
    }

    public void a(List<String> list) {
        if (list != null) {
            this.d.clear();
            this.d.addAll(list);
            notifyDataSetChanged();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return l.u(this.d) + 1;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i == 0) {
            return 1;
        }
        return 2;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        if (viewHolder instanceof C0916b) {
            C0916b c0916b = (C0916b) viewHolder;
            String str = (String) l.y(this.d, i - 1);
            a aVar = this.c;
            if (i == l.u(this.d)) {
                z = true;
            } else {
                z = false;
            }
            c0916b.d(str, aVar, z);
        }
    }

    public b(Context context, a aVar) {
        this.b = context;
        this.c = aVar;
    }
}
