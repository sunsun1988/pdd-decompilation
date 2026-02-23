package com.xunmeng.pinduoduo.app_search_common.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_search_common.g.s;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class CommonSearchEntranceLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    protected Context f7842a;
    protected IconSVGView b;
    protected TextView c;
    protected View d;

    public void setSearchHintText(CharSequence charSequence) {
        TextView textView = this.c;
        if (textView != null) {
            l.O(textView, charSequence);
        }
    }

    public void setSearchHintText(String str) {
        TextView textView = this.c;
        if (textView != null) {
            l.O(textView, str);
        }
    }

    public CommonSearchEntranceLayout(Context context) {
        super(context);
        this.f7842a = context;
        e(context);
    }

    public CommonSearchEntranceLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7842a = context;
        e(context);
    }

    public CommonSearchEntranceLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f7842a = context;
        e(context);
    }

    protected void e(Context context) {
        View inflate = LayoutInflater.from(context).inflate(getLayoutResId(), (ViewGroup) this, true);
        this.b = (IconSVGView) inflate.findViewById(R.id.pdd_res_0x7f0908f2);
        this.c = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091b1f);
        this.d = inflate.findViewById(R.id.pdd_res_0x7f0914cd);
        if (this.c != null && this.b != null) {
            if (s.a()) {
                this.c.setTextSize(1, 18.0f);
                this.b.setFontSize(ScreenUtil.dip2px(16.0f));
                return;
            }
            this.c.setTextSize(1, 16.0f);
            this.b.setFontSize(ScreenUtil.dip2px(14.0f));
        }
    }

    public void setSearchBoxContainerClickListener(View.OnClickListener onClickListener) {
        View searchBoxContainer = getSearchBoxContainer();
        if (searchBoxContainer != null) {
            searchBoxContainer.setOnClickListener(onClickListener);
        }
    }

    public IconSVGView getIconSearchView() {
        return this.b;
    }

    public int getLayoutResId() {
        return R.layout.pdd_res_0x7f0c046e;
    }

    public View getSearchBoxContainer() {
        return this.d;
    }

    public TextView getSearchHintView() {
        return this.c;
    }
}
