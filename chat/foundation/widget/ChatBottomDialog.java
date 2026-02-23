package com.xunmeng.pinduoduo.chat.foundation.widget;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ChatBottomDialog extends LinearLayout {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class DialogDivider extends View {

        /* renamed from: a  reason: collision with root package name */
        private static final int f11389a = ScreenUtil.dip2px(8.0f);
        private static final int b = com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#f4f4f4");

        public DialogDivider(Context context) {
            super(context);
            setLayoutParams(new ViewGroup.LayoutParams(-2, f11389a));
            setBackgroundColor(b);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class DialogTextDivider extends View {

        /* renamed from: a  reason: collision with root package name */
        private static final int f11390a = ScreenUtil.dip2px(0.5f);
        private static final int b = com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#f4f4f4");

        public DialogTextDivider(Context context) {
            super(context);
            setLayoutParams(new ViewGroup.LayoutParams(-1, f11390a));
            setBackgroundColor(b);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class DialogTextView extends TextView {

        /* renamed from: a  reason: collision with root package name */
        private static final int f11391a = ScreenUtil.dip2px(48.0f);
        private static final int b = com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#151516");

        public DialogTextView(Context context, String str, View.OnClickListener onClickListener) {
            super(context);
            setText(str);
            setLayoutParams(new ViewGroup.LayoutParams(-1, f11391a));
            setGravity(17);
            setTextColor(b);
            setTextSize(1, 17.0f);
            if (Build.VERSION.SDK_INT >= 23) {
                setForeground(context.getDrawable(R.drawable.pdd_res_0x7f07016e));
            }
            setOnClickListener(onClickListener);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class DialogTitleView extends TextView {

        /* renamed from: a  reason: collision with root package name */
        private static final int f11392a = ScreenUtil.dip2px(35.0f);
        private static final int b = com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#9c9c9c");

        public DialogTitleView(Context context, String str) {
            super(context);
            setText(str);
            setLayoutParams(new ViewGroup.LayoutParams(-1, f11392a));
            setGravity(17);
            setTextColor(b);
            setTextSize(1, 12.0f);
        }
    }

    private void b() {
        setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        setBackgroundColor(-1);
        setOrientation(1);
    }

    public ChatBottomDialog(Context context) {
        super(context);
        b();
    }

    public ChatBottomDialog a(View view) {
        addView(view);
        return this;
    }
}
