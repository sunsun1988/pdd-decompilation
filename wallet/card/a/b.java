package com.xunmeng.pinduoduo.wallet.card.a;

import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.wallet.card.BankListFragment;
import com.xunmeng.pinduoduo.wallet.common.accountbiz.j;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends a implements View.OnClickListener {
    private final int c;
    private final ImageView d;
    private final ImageView e;
    private final TextView f;
    private final TextView g;
    private com.xunmeng.pinduoduo.wallet.a.a h;

    public void b(com.xunmeng.pinduoduo.wallet.a.a aVar) {
        this.h = aVar;
        if (aVar == null) {
            l.T(this.itemView, 8);
            return;
        }
        l.T(this.itemView, 0);
        GlideUtils.with(this.itemView.getContext()).load(aVar.f25288a).into(this.d);
        GlideUtils.with(this.itemView.getContext()).load(aVar.f25288a).into(this.e);
        String str = aVar.m;
        String str2 = aVar.d;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String a2 = com.xunmeng.pinduoduo.wallet.common.a.a.a(com.xunmeng.pinduoduo.basekit.commonutil.b.a(str2), aVar.e, aVar.f());
            TextPaint paint = this.f.getPaint();
            CharSequence d = j.d(str, paint, this.c - paint.measureText(a2));
            TextView textView = this.f;
            l.O(textView, ((Object) d) + a2);
        } else {
            l.O(this.f, com.pushsdk.a.d);
        }
        l.O(this.g, aVar.b);
    }

    public b(View view, WeakReference<BankListFragment> weakReference) {
        super(view, weakReference);
        this.c = (ScreenUtil.getDisplayWidth(view.getContext()) / 2) - ScreenUtil.dip2px(43.5f);
        FlexibleTextView flexibleTextView = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f0918a7);
        this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909de);
        this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909df);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f09173f);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f091802);
        this.itemView.setOnClickListener(this);
        if (flexibleTextView != null) {
            flexibleTextView.setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        BankListFragment bankListFragment;
        if (aa.a() || this.h == null || (bankListFragment = this.f25308a.get()) == null) {
            return;
        }
        if (this.h.c) {
            bankListFragment.a(this.h);
        } else {
            com.xunmeng.pinduoduo.wallet.card.f.b(bankListFragment, true, bankListFragment.d());
        }
    }
}
