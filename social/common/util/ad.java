package com.xunmeng.pinduoduo.social.common.util;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.social.common.entity.UserTag;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ad {
    private static final String g = com.xunmeng.pinduoduo.social.common.e.a.b.u();

    public static void a(TagCloudLayout tagCloudLayout, List<UserTag> list) {
        if (tagCloudLayout == null) {
            return;
        }
        if (list != null && !list.isEmpty()) {
            tagCloudLayout.setVisibility(0);
            tagCloudLayout.removeAllViews();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                UserTag userTag = (UserTag) V.next();
                if (!TextUtils.isEmpty(userTag.text)) {
                    FlexibleTextView flexibleTextView = new FlexibleTextView(tagCloudLayout.getContext());
                    flexibleTextView.setTextSize(1, 13.0f);
                    flexibleTextView.setIncludeFontPadding(false);
                    flexibleTextView.setSingleLine(true);
                    flexibleTextView.setEllipsize(TextUtils.TruncateAt.END);
                    flexibleTextView.setPadding(ScreenUtil.dip2px(3.0f), ScreenUtil.dip2px(2.0f), ScreenUtil.dip2px(3.0f), ScreenUtil.dip2px(2.0f));
                    flexibleTextView.setGravity(19);
                    flexibleTextView.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a(userTag.color));
                    flexibleTextView.setText(userTag.text);
                    flexibleTextView.getRender().as().i(ScreenUtil.dip2px(0.5f)).h(com.xunmeng.pinduoduo.aop_defensor.h.a(userTag.color)).a(ScreenUtil.dip2px(2.0f)).o();
                    tagCloudLayout.addView(flexibleTextView);
                }
            }
            return;
        }
        tagCloudLayout.setVisibility(8);
    }

    public static int c(IconTag iconTag) {
        if (iconTag == null) {
            return 14;
        }
        return ((iconTag.getTagSeries() == 2 && iconTag.getId() == 6) || TextUtils.equals(iconTag.getUrl(), g)) ? 15 : 14;
    }

    public static int d(String str) {
        if (TextUtils.equals(str, g)) {
            return 15;
        }
        return 14;
    }

    public static boolean e(String str) {
        if (str == null) {
            return false;
        }
        return str.endsWith(".gif");
    }

    public static void f(LinearLayout linearLayout, List<IconTag> list) {
        int dip2px;
        linearLayout.setVisibility(8);
        linearLayout.removeAllViews();
        if (list.isEmpty()) {
            return;
        }
        linearLayout.setVisibility(0);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            IconTag iconTag = (IconTag) V.next();
            if (IconTag.validIconTag(iconTag)) {
                ImageView imageView = new ImageView(linearLayout.getContext());
                int width = iconTag.getWidth();
                int height = iconTag.getHeight();
                int c = c(iconTag);
                int ceil = (int) Math.ceil(((width * c) * 1.0f) / height);
                if (!e(iconTag.getUrl())) {
                    dip2px = -2;
                } else {
                    dip2px = ScreenUtil.dip2px(ceil);
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dip2px, ScreenUtil.dip2px(c));
                layoutParams.rightMargin = ScreenUtil.dip2px(3.0f);
                imageView.setLayoutParams(layoutParams);
                e.c(linearLayout.getContext()).load(iconTag.getUrl()).into(imageView);
                linearLayout.addView(imageView);
            }
        }
    }

    public static int b() {
        return 12;
    }
}
