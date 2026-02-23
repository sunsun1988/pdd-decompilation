package com.xunmeng.pinduoduo.app_address;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.support.v4.view.PagerAdapter;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.AreaNewEntity;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e extends PagerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public a f6800a;
    public List<AreaNewEntity> b;
    public List<AreaNewEntity> c;
    public AreaNewEntity d;
    public AreaNewEntity e;
    public AreaNewEntity f;
    private List<AreaNewEntity> l;
    private final boolean m = b.d();

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void k(AreaNewEntity areaNewEntity, int i);
    }

    private List<AreaNewEntity> n(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return this.c;
            }
            return this.b;
        }
        return this.l;
    }

    public AreaNewEntity h(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return this.f;
            }
            return this.e;
        }
        return this.d;
    }

    private void o(RecyclerView recyclerView, final int i) {
        com.xunmeng.pinduoduo.b.d<AreaNewEntity> dVar = new com.xunmeng.pinduoduo.b.d<AreaNewEntity>() { // from class: com.xunmeng.pinduoduo.app_address.e.1
            @Override // com.xunmeng.pinduoduo.b.d
            public SimpleHolder<AreaNewEntity> e(ViewGroup viewGroup) {
                View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0085, viewGroup, false);
                inflate.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.app_address.e.1.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        Object tag = view.getTag();
                        if (tag == null) {
                            return;
                        }
                        AreaNewEntity areaNewEntity = (AreaNewEntity) tag;
                        int i2 = i;
                        int i3 = i;
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    e.this.f = areaNewEntity;
                                }
                            } else {
                                e.this.e = areaNewEntity;
                                e.this.f = null;
                                e.this.c = areaNewEntity.getChildren();
                                e.this.notifyDataSetChanged();
                            }
                        } else {
                            e.this.d = areaNewEntity;
                            e.this.b = areaNewEntity.getChildren();
                            if (l.u(e.this.b) == 1) {
                                e.this.e = (AreaNewEntity) l.y(e.this.b, 0);
                                e.this.c = e.this.e.getChildren();
                                i2++;
                            } else {
                                e.this.e = null;
                                e.this.c = null;
                            }
                            e.this.f = null;
                            e.this.notifyDataSetChanged();
                        }
                        if (e.this.f6800a != null) {
                            e.this.f6800a.k(areaNewEntity, i2);
                        }
                    }
                });
                return new SimpleHolder<>(inflate);
            }

            @Override // com.xunmeng.pinduoduo.b.d
            /* renamed from: h */
            public void d(SimpleHolder<AreaNewEntity> simpleHolder, AreaNewEntity areaNewEntity) {
                super.d(simpleHolder, areaNewEntity);
                if (areaNewEntity == null) {
                    return;
                }
                TextView textView = (TextView) simpleHolder.findById(R.id.pdd_res_0x7f091722);
                l.O(textView, areaNewEntity.getRegion_name());
                textView.setSelected(areaNewEntity.equals(e.this.h(i)));
                simpleHolder.itemView.setTag(areaNewEntity);
            }
        };
        dVar.b(n(i));
        recyclerView.setAdapter(dVar);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        final ShapeDrawable shapeDrawable = new ShapeDrawable(new RectShape());
        shapeDrawable.setIntrinsicHeight(ScreenUtil.dip2px(0.5f));
        shapeDrawable.getPaint().setColor(201326592);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.app_address.e.2
            protected void c(Canvas canvas, RecyclerView recyclerView2) {
                int paddingLeft = recyclerView2.getPaddingLeft();
                int width = recyclerView2.getWidth() - recyclerView2.getPaddingRight();
                int childCount = recyclerView2.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = recyclerView2.getChildAt(i2);
                    if (i2 != 0 || childAt.getHeight() >= 2) {
                        int bottom = childAt.getBottom() + ((RecyclerView.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                        shapeDrawable.setBounds(paddingLeft, bottom, width, shapeDrawable.getIntrinsicHeight() + bottom);
                        shapeDrawable.draw(canvas);
                    }
                }
            }

            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, int i2, RecyclerView recyclerView2) {
                int i3;
                super.getItemOffsets(rect, i2, recyclerView2);
                if (i2 != 0) {
                    i3 = ScreenUtil.dip2px(0.5f);
                } else {
                    i3 = 0;
                }
                rect.set(0, i3, 0, 0);
            }

            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void onDraw(Canvas canvas, RecyclerView recyclerView2, RecyclerView.State state) {
                super.onDraw(canvas, recyclerView2, state);
                c(canvas, recyclerView2);
            }
        });
        List<AreaNewEntity> n = n(i);
        AreaNewEntity h = h(i);
        if (n != null && h != null) {
            recyclerView.scrollToPosition(Math.max(0, n.indexOf(h(i))));
        }
    }

    @Override // android.support.v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        List<AreaNewEntity> list = this.c;
        if (list != null && (!this.m || !list.isEmpty())) {
            return 3;
        }
        if (this.b != null) {
            return 2;
        }
        if (this.l != null) {
            return 1;
        }
        return 0;
    }

    public List<String> i() {
        String str;
        ArrayList arrayList = new ArrayList();
        int count = getCount();
        String str2 = "请选择";
        if (count != 1) {
            String str3 = com.pushsdk.a.d;
            if (count != 2) {
                if (count != 3) {
                    arrayList.add("请选择");
                } else {
                    AreaNewEntity areaNewEntity = this.d;
                    if (areaNewEntity != null) {
                        str = areaNewEntity.getRegion_name();
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    arrayList.add(str);
                    AreaNewEntity areaNewEntity2 = this.e;
                    if (areaNewEntity2 != null) {
                        str3 = areaNewEntity2.getRegion_name();
                    }
                    arrayList.add(str3);
                    AreaNewEntity areaNewEntity3 = this.f;
                    if (areaNewEntity3 != null) {
                        str2 = areaNewEntity3.getRegion_name();
                    }
                    arrayList.add(str2);
                }
            } else {
                AreaNewEntity areaNewEntity4 = this.d;
                if (areaNewEntity4 != null) {
                    str3 = areaNewEntity4.getRegion_name();
                }
                arrayList.add(str3);
                AreaNewEntity areaNewEntity5 = this.e;
                if (areaNewEntity5 != null) {
                    str2 = areaNewEntity5.getRegion_name();
                }
                arrayList.add(str2);
            }
        } else {
            AreaNewEntity areaNewEntity6 = this.d;
            if (areaNewEntity6 != null) {
                str2 = areaNewEntity6.getRegion_name();
            }
            arrayList.add(str2);
        }
        return arrayList;
    }

    @Override // android.support.v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }

    public void j(AreaNewEntity areaNewEntity, AreaNewEntity areaNewEntity2, AreaNewEntity areaNewEntity3) {
        List<AreaNewEntity> list = this.l;
        if (list != null && areaNewEntity != null) {
            Iterator V = l.V(list);
            while (true) {
                if (!V.hasNext()) {
                    break;
                }
                AreaNewEntity areaNewEntity4 = (AreaNewEntity) V.next();
                if (areaNewEntity4 != null && TextUtils.equals(areaNewEntity4.getId(), areaNewEntity.getId())) {
                    this.d = areaNewEntity4;
                    this.b = areaNewEntity4.getChildren();
                    break;
                }
            }
        }
        List<AreaNewEntity> list2 = this.b;
        if (list2 != null && areaNewEntity2 != null) {
            Iterator V2 = l.V(list2);
            while (true) {
                if (!V2.hasNext()) {
                    break;
                }
                AreaNewEntity areaNewEntity5 = (AreaNewEntity) V2.next();
                if (areaNewEntity5 != null && TextUtils.equals(areaNewEntity5.getId(), areaNewEntity2.getId())) {
                    this.e = areaNewEntity5;
                    this.c = areaNewEntity5.getChildren();
                    break;
                }
            }
            if (this.m && this.e == null) {
                Iterator V3 = l.V(this.b);
                while (true) {
                    if (!V3.hasNext()) {
                        break;
                    }
                    AreaNewEntity areaNewEntity6 = (AreaNewEntity) V3.next();
                    if (areaNewEntity6 != null && TextUtils.equals(areaNewEntity6.getId(), areaNewEntity3.getId())) {
                        this.e = areaNewEntity6;
                        this.c = null;
                        break;
                    }
                }
            }
        }
        List<AreaNewEntity> list3 = this.c;
        if (list3 != null && areaNewEntity3 != null) {
            Iterator V4 = l.V(list3);
            while (true) {
                if (!V4.hasNext()) {
                    break;
                }
                AreaNewEntity areaNewEntity7 = (AreaNewEntity) V4.next();
                if (areaNewEntity7 != null && TextUtils.equals(areaNewEntity7.getId(), areaNewEntity3.getId())) {
                    this.f = areaNewEntity7;
                    break;
                }
            }
        }
        notifyDataSetChanged();
    }

    @Override // android.support.v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0087, (ViewGroup) null);
        viewGroup.addView(inflate, -1, -1);
        o((RecyclerView) inflate.findViewById(R.id.pdd_res_0x7f091328), i + 1);
        return inflate;
    }

    public void g(List<AreaNewEntity> list) {
        this.l = list;
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getItemPosition(Object obj) {
        return -2;
    }

    public void k(a aVar) {
        this.f6800a = aVar;
    }
}
