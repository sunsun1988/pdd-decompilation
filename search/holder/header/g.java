package com.xunmeng.pinduoduo.search.holder.header;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.search.entity.s;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g extends SimpleHolder<s> {

    /* renamed from: a  reason: collision with root package name */
    TextView f20304a;
    TextView b;
    String c;

    public g(final View view) {
        super(view);
        this.f20304a = (TextView) view.findViewById(R.id.pdd_res_0x7f091b5e);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f09197f);
        this.b = textView;
        textView.setOnClickListener(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.search.holder.header.h

            /* renamed from: a  reason: collision with root package name */
            private final g f20305a;
            private final View b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f20305a.f(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20305a = this;
                this.b = view;
            }
        });
    }

    public static g d(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new g(layoutInflater.inflate(R.layout.pdd_res_0x7f0c04ae, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: e */
    public void bindData(s sVar) {
        super.bindData(sVar);
        if (sVar == null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
            this.itemView.getLayoutParams().height = 0;
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
        this.itemView.getLayoutParams().height = -2;
        this.c = sVar.c();
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.f20304a, sVar.a());
        String b = sVar.b();
        if (!TextUtils.isEmpty(b)) {
            SpannableString spannableString = new SpannableString(b);
            spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 17);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, spannableString);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view, View view2) {
        com.xunmeng.pinduoduo.search.s.j.g(view.getContext(), this.c, EventTrackSafetyUtils.with(view.getContext()).pageElSn(2660594).click().track());
    }
}
