package com.xunmeng.pinduoduo.express.c;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends RecyclerView.ViewHolder implements View.OnClickListener {
    private View b;
    private String c;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!TextUtils.isEmpty(this.c)) {
            RouterService.getInstance().go(this.itemView.getContext(), this.c, null);
        }
    }

    public a(View view) {
        super(view);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090425);
        this.b = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
    }

    public void a(String str) {
        this.c = str;
    }
}
