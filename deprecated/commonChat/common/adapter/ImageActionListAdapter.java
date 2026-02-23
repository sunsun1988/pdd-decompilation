package com.xunmeng.pinduoduo.deprecated.commonChat.common.adapter;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apollo.a;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ImageAction;
import com.xunmeng.pinduoduo.deprecated.commonChat.common.viewholder.ImageActionViewHolder;
import com.xunmeng.pinduoduo.deprecated.commonChat.common.viewholder.OnImageActionClickListener;
import com.xunmeng.pinduoduo.util.aa;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ImageActionListAdapter extends BaseLoadingListAdapter {
    private static final int ITEM_VIEW_WIDTH = ScreenUtil.dip2px(90.0f);
    private static final int SPACE_VIEW_PADDING = ScreenUtil.dip2px(18.0f);
    private final int mItemResId;
    private final List<ImageAction> mItems = new ArrayList(0);
    private OnImageActionClickListener mListener;

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        int u = l.u(this.mItems);
        if (u == 0) {
            return 0;
        }
        return u;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        if (viewHolder instanceof ImageActionViewHolder) {
            ImageActionViewHolder imageActionViewHolder = (ImageActionViewHolder) viewHolder;
            final ImageAction imageAction = (ImageAction) l.y(this.mItems, getDataPos(i));
            imageActionViewHolder.bindData(imageAction);
            if (this.mListener != null) {
                imageActionViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.deprecated.commonChat.common.adapter.ImageActionListAdapter.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (aa.a()) {
                            return;
                        }
                        ImageActionListAdapter.this.mListener.onClick(imageAction, i);
                    }
                });
            }
            if (getItemCount() >= 4) {
                int displayWidth = ScreenUtil.getDisplayWidth(viewHolder.itemView.getContext()) - SPACE_VIEW_PADDING;
                int i2 = ITEM_VIEW_WIDTH;
                if (displayWidth >= i2 * 4) {
                    if (a.l().s("ab_chat_fix_xiaomi_pad_ui_5780", true)) {
                        imageActionViewHolder.itemView.getLayoutParams().width = (int) (displayWidth / 4.0f);
                        return;
                    }
                    int i3 = (int) ((displayWidth - (i2 * 4)) / 12.0f);
                    int i4 = i3 * 3;
                    imageActionViewHolder.itemView.getLayoutParams().width = i2 + i4;
                    int i5 = (i + 1) % 4;
                    if (i5 == 1) {
                        imageActionViewHolder.itemView.setPadding(0, 0, i4, 0);
                    } else if (i5 == 2) {
                        imageActionViewHolder.itemView.setPadding(i3, 0, i3 * 2, 0);
                    } else if (i5 == 3) {
                        imageActionViewHolder.itemView.setPadding(i3 * 2, 0, i3, 0);
                    } else {
                        imageActionViewHolder.itemView.setPadding(i4, 0, 0, 0);
                    }
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i == 916) {
            return ImageActionViewHolder.create(viewGroup, this.mItemResId);
        }
        return null;
    }

    public void setData(List<ImageAction> list) {
        if (list != null && l.u(list) > 0) {
            this.mItems.clear();
            this.mItems.addAll(list);
            notifyDataSetChanged();
        }
    }

    public ImageActionListAdapter(int i) {
        this.mItemResId = i;
    }

    private int getDataPos(int i) {
        return i;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return 916;
    }

    public void setListener(OnImageActionClickListener onImageActionClickListener) {
        this.mListener = onImageActionClickListener;
    }

    public List<ImageAction> getData() {
        return this.mItems;
    }
}
