package com.xunmeng.pinduoduo.favbase.holder;

import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ap extends SimpleHolder<Integer> {
    private TextView b;

    public void a(int i) {
        if (i != 1) {
            if (i == 3) {
                this.b.setText(R.string.app_favorite_common_no_search_goods);
                return;
            }
            return;
        }
        this.b.setText(R.string.app_favorite_common_no_collection_goods);
    }

    public ap(View view) {
        super(view);
        this.b = (TextView) findById(R.id.pdd_res_0x7f0919df);
    }
}
