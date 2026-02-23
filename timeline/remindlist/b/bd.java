package com.xunmeng.pinduoduo.timeline.remindlist.b;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.timeline.remindlist.RemindListFragment;
import com.xunmeng.pinduoduo.timeline.remindlist.constant.RemindListConsts;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class bd extends RecyclerView.ViewHolder {
    public static bd a(ViewGroup viewGroup, WeakReference<RemindListFragment> weakReference) {
        return new bd(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c06c2, viewGroup, false), weakReference);
    }

    public void b(int i) {
        if (i <= 0) {
            i = RemindListConsts.y;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) this.itemView.getLayoutParams();
        layoutParams.height = i;
        this.itemView.setBackgroundColor(-723724);
        this.itemView.setLayoutParams(layoutParams);
    }

    private bd(View view, WeakReference<RemindListFragment> weakReference) {
        super(view);
    }
}
