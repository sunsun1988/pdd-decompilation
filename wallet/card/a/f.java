package com.xunmeng.pinduoduo.wallet.card.a;

import android.support.v7.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.accountbiz.i;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class f extends RecyclerView.ViewHolder {
    private final TextView c;
    private final TextView d;

    public void b(com.xunmeng.pinduoduo.wallet.a.c cVar, int i) {
        if (cVar == null) {
            l.T(this.itemView, 8);
            return;
        }
        l.T(this.itemView, 0);
        if (i != 1) {
            if (i != 4) {
                if (i == 7) {
                    if (TextUtils.isEmpty(cVar.i) && TextUtils.isEmpty(cVar.j)) {
                        l.T(this.itemView, 8);
                        return;
                    }
                    l.O(this.c, cVar.i);
                    l.O(this.d, cVar.j);
                    this.d.setVisibility(0);
                    return;
                }
                return;
            } else if (cVar.h != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                i.a(spannableStringBuilder, this.c, cVar.h);
                l.O(this.c, spannableStringBuilder);
                this.d.setVisibility(8);
                return;
            } else {
                l.T(this.itemView, 8);
                return;
            }
        }
        l.O(this.c, ImString.get(R.string.app_wallet_bank_card_list_title));
        this.d.setVisibility(8);
    }

    public f(View view) {
        super(view);
        this.c = (TextView) view.findViewById(R.id.tv_title);
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091bbe);
    }

    public static f a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new f(layoutInflater.inflate(R.layout.pdd_res_0x7f0c06f2, viewGroup, false));
    }
}
