package com.xunmeng.pinduoduo.search.holder.a;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.xunmeng.android_ui.transforms.CircleAvatarTransform;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends RecyclerView.ViewHolder {
    private final ImageView b;

    public b(View view, ImageView imageView) {
        super(view);
        this.b = imageView;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            l.U(this.b, 8);
            return;
        }
        l.U(this.b, 0);
        GlideUtils.with(this.itemView.getContext()).load(str).transform(new CircleAvatarTransform(this.itemView.getContext(), ScreenUtil.dip2px(0.5f), -1184275)).into(this.b);
    }
}
