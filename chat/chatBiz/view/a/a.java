package com.xunmeng.pinduoduo.chat.chatBiz.view.a;

import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class a<T> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public View f10452a;
    public View b;
    public b c;
    private List<T> j = new ArrayList();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.chatBiz.view.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    class C0526a extends RecyclerView.ViewHolder {
        public C0526a(View view) {
            super(view);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface b<T> {
        void a(int i, T t);

        void b(int i, T t);
    }

    public abstract RecyclerView.ViewHolder f(ViewGroup viewGroup, int i);

    public abstract void g(RecyclerView.ViewHolder viewHolder, int i, T t);

    public void d(List<T> list) {
        if (list == null) {
            return;
        }
        this.j.clear();
        this.j.addAll(list);
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.f10452a == null) {
            if (this.b == null) {
                return l.u(this.j);
            }
            return l.u(this.j) + 1;
        } else if (this.b == null) {
            return l.u(this.j) + 1;
        } else {
            return l.u(this.j) + 2;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (this.f10452a == null) {
            if (this.b != null && i == l.u(this.j)) {
                return 1;
            }
            return 2;
        } else if (i == 0) {
            return 0;
        } else {
            if (this.b != null && i == l.u(this.j) + 1) {
                return 1;
            }
            return 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean h(int i, Object obj, View view) {
        this.c.b(i, obj);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(int i, Object obj, View view) {
        this.c.a(i, obj);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (this.f10452a != null && i == 0) {
            return new C0526a(this.f10452a);
        }
        if (this.b != null && i == 1) {
            return new C0526a(this.b);
        }
        return f(viewGroup, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int e(RecyclerView.ViewHolder viewHolder) {
        int layoutPosition = viewHolder.getLayoutPosition();
        if (this.f10452a != null) {
            return layoutPosition - 1;
        }
        return layoutPosition;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.a.a.1
                @Override // android.support.v7.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int i) {
                    if (a.this.getItemViewType(i) != 0 && a.this.getItemViewType(i) != 1) {
                        return 1;
                    }
                    return gridLayoutManager.getSpanCount();
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (getItemViewType(i) != 0 && getItemViewType(i) != 1) {
            final int e = e(viewHolder);
            final Object y = l.y(this.j, e);
            g(viewHolder, e, y);
            if (this.c != null) {
                viewHolder.itemView.setOnClickListener(new View.OnClickListener(this, e, y) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.a.b

                    /* renamed from: a  reason: collision with root package name */
                    private final a f10454a;
                    private final int b;
                    private final Object c;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f10454a.i(this.b, this.c, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10454a = this;
                        this.b = e;
                        this.c = y;
                    }
                });
                viewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener(this, e, y) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.a.c

                    /* renamed from: a  reason: collision with root package name */
                    private final a f10455a;
                    private final int b;
                    private final Object c;

                    @Override // android.view.View.OnLongClickListener
                    public boolean onLongClick(View view) {
                        return this.f10455a.h(this.b, this.c, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10455a = this;
                        this.b = e;
                        this.c = y;
                    }
                });
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
        if (layoutParams != null && (layoutParams instanceof StaggeredGridLayoutManager.b)) {
            StaggeredGridLayoutManager.b bVar = (StaggeredGridLayoutManager.b) layoutParams;
            boolean z = true;
            if (getItemViewType(viewHolder.getLayoutPosition()) != 0 && getItemViewType(viewHolder.getLayoutPosition()) != 1) {
                z = false;
            }
            bVar.c(z);
        }
    }
}
