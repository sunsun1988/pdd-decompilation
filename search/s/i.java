package com.xunmeng.pinduoduo.search.s;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.glide.GlideUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i {
    public static int a(IconTag iconTag, ImageView imageView, int i) {
        if (IconTag.validIconTag(iconTag) && imageView != null && i > 0) {
            int width = (iconTag.getWidth() * i) / iconTag.getHeight();
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = width;
                imageView.setLayoutParams(layoutParams);
            }
            GlideUtils.with(imageView.getContext()).load(iconTag.getUrl()).into(imageView);
            return width;
        }
        return 0;
    }
}
