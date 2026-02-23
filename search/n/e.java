package com.xunmeng.pinduoduo.search.n;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.search.entity.l;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends SimpleHolder<Object> implements TagCloudLayout.TagItemClickListener {
    private LayoutInflater e;
    private Context f;
    private TextView g;
    private TagCloudLayout h;
    private List<l> i;
    private JsonElement j;
    private b k;
    private com.xunmeng.pinduoduo.search.k.l l;

    public void c(boolean z, String str) {
        int i;
        TextPaint paint = this.g.getPaint();
        int i2 = R.string.app_search_sensitive_query_no_result_hint_with_rec;
        if (z) {
            i = R.string.app_search_sensitive_query_no_result_hint_with_rec;
        } else {
            i = R.string.app_search_no_result_hint_with_rec;
        }
        String charSequence = TextUtils.ellipsize(str, this.g.getPaint(), (this.itemView.getWidth() - paint.measureText(ImString.getString(i))) - ScreenUtil.dip2px(32.0f), TextUtils.TruncateAt.END).toString();
        if (!z) {
            i2 = R.string.app_search_no_result_hint_with_rec;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, ImString.format(i2, charSequence));
        List<l> list = this.i;
        if (list != null && !list.isEmpty()) {
            this.h.setVisibility(0);
            this.k.a(this.i);
            return;
        }
        this.h.setVisibility(8);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout.TagItemClickListener
    public void onItemClick(int i) {
        String item = this.k.getItem(i);
        if (!TextUtils.isEmpty(item)) {
            EventTrackSafetyUtils.with(this.f).pageElSn(1173119).appendSafely("p_search", (Object) this.j).idx(i).append("target_query", item).click().track();
            com.xunmeng.pinduoduo.search.k.l lVar = this.l;
            if (lVar != null) {
                lVar.c(i - 1, this.k.getItem(i));
            }
        }
    }

    private e(LayoutInflater layoutInflater, View view) {
        super(view);
        this.f = view.getContext();
        this.g = (TextView) findById(R.id.pdd_res_0x7f0919dc);
        this.h = (TagCloudLayout) findById(R.id.pdd_res_0x7f091634);
        this.e = layoutInflater;
        b bVar = new b(this.e, false);
        this.k = bVar;
        this.h.setAdapter(bVar);
        this.h.setItemClickListener(this);
    }

    public static e a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new e(layoutInflater, layoutInflater.inflate(R.layout.pdd_res_0x7f0c049c, viewGroup, false));
    }

    public void b(com.xunmeng.pinduoduo.search.viewmodel.a aVar) {
        this.i = aVar.ab();
        this.j = aVar.aJ();
        final boolean x = aVar.x();
        final String E = aVar.E();
        if (this.itemView.getMeasuredWidth() == 0) {
            this.itemView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.xunmeng.pinduoduo.search.n.e.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    e.this.itemView.removeOnLayoutChangeListener(this);
                    e.this.c(x, E);
                }
            });
        } else {
            c(x, E);
        }
    }

    public void d(com.xunmeng.pinduoduo.search.k.l lVar) {
        this.l = lVar;
    }
}
