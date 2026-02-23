package com.xunmeng.pinduoduo.comment.b;

import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class m extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public TextView f13440a;

    public void c(int i, int i2) {
        String string;
        if (i == i2) {
            string = ImString.getString((int) R.string.app_comment_photo_pick_add_image);
        } else {
            string = ImString.getString(R.string.app_comment_photo_pick_add_image_remain, Integer.valueOf(i2));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.f13440a, string);
    }

    private m(View view, Pair<Integer, Integer> pair) {
        super(view);
        this.f13440a = (TextView) view.findViewById(R.id.pdd_res_0x7f091a52);
        int b = (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) pair.first) - com.xunmeng.pinduoduo.comment.a.f.f13375a) / 3;
        GridLayoutManager.b bVar = new GridLayoutManager.b(-2, -2);
        bVar.width = b;
        bVar.height = b;
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913fe);
        if (relativeLayout != null) {
            relativeLayout.setLayoutParams(bVar);
        }
    }

    public static m b(ViewGroup viewGroup, LayoutInflater layoutInflater, Pair<Integer, Integer> pair) {
        return new m(layoutInflater.inflate(R.layout.pdd_res_0x7f0c01ac, viewGroup, false), pair);
    }
}
