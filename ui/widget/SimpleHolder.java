package com.xunmeng.pinduoduo.ui.widget;

import android.support.v7.widget.RecyclerView;
import android.util.SparseArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SimpleHolder<T> extends RecyclerView.ViewHolder {
    private SparseArray<View> views;

    public <V extends View> V findById(int i) {
        if (this.views == null) {
            this.views = new SparseArray<>();
        }
        V v = (V) this.views.get(i);
        if (v == null) {
            V v2 = (V) this.itemView.findViewById(i);
            this.views.put(i, v2);
            return v2;
        }
        return v;
    }

    public View findViewById(int i) {
        return findById(i);
    }

    public View setBackgroundResource(int i, int i2) {
        View findById = findById(i);
        findById.setBackgroundResource(i2);
        return findById;
    }

    public ImageView setImage(int i, int i2) {
        ImageView imageView = (ImageView) findById(i);
        imageView.setImageResource(i2);
        return imageView;
    }

    public ImageView setImage(int i, String str, int i2) {
        ImageView imageView = (ImageView) findById(i);
        GlideUtils.with(this.itemView.getContext()).load(str).placeHolder(i2).error(i2).build().into(imageView);
        return imageView;
    }

    public ImageView setImageWithHd(int i, String str, int i2, int i3) {
        ImageView imageView = (ImageView) findById(i);
        GlideUtils.with(this.itemView.getContext()).load(str).isWebp(true).hd(true).width(ScreenUtil.getDisplayWidth()).placeHolder(i2).error(i3).build().into(imageView);
        return imageView;
    }

    public View setOnClickListener(int i, View.OnClickListener onClickListener) {
        View findById = findById(i);
        findById.setOnClickListener(onClickListener);
        return findById;
    }

    public TextView setText(int i, CharSequence charSequence) {
        TextView textView = (TextView) findById(i);
        l.O(textView, charSequence);
        return textView;
    }

    public TextView setTextColor(int i, int i2) {
        TextView textView = (TextView) findById(i);
        textView.setTextColor(i2);
        return textView;
    }

    public View setVisibility(int i, int i2) {
        View findById = findById(i);
        l.T(findById, i2);
        return findById;
    }

    public SimpleHolder(View view) {
        super(view);
    }

    public void bindData(T t) {
    }
}
