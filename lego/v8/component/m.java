package com.xunmeng.pinduoduo.lego.v8.component;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.lego.v8.view.LegoAbsoluteLayout;
import com.xunmeng.pinduoduo.lego.v8.yoga.YogaLayoutV8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class m<T extends ViewGroup, L extends ViewGroup.LayoutParams> extends a<T> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View] */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void addChildComponentBatch(a<?>[] aVarArr) {
        for (int i = 0; i < aVarArr.length; i++) {
            a<?> aVar = aVarArr[i];
            aVar.setParent(this);
            this.mChildren.add(aVar);
            p().addView((View) aVar.getView(), i, i(aVar));
        }
        m();
    }

    abstract L g();

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public a insertBefore(a aVar, a aVar2) {
        if (aVar2 == null) {
            addChildComponent(aVar, true);
        } else {
            int i = 0;
            while (true) {
                if (i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.mChildren)) {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.y(this.mChildren, i) == aVar2) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i != -1) {
                l(aVar, i, true);
            }
        }
        return aVar;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public a removeChild(a aVar) {
        if (aVar != null && this.mChildren.contains(aVar)) {
            n(aVar);
            try {
                getOriginNode().getElements().remove(aVar.getOriginNode());
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
            return aVar;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void detachAllComFromParent() {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.mChildren);
        while (V.hasNext()) {
            ((a) V.next()).setParent(null);
        }
        this.mChildren.clear();
        if (p() instanceof YogaLayoutV8) {
            ((YogaLayoutV8) p()).detachAllViewsFromParent();
        } else if (p() instanceof LegoAbsoluteLayout) {
            ((LegoAbsoluteLayout) p()).detachAllViewsFromParent();
        }
    }

    public void l(a aVar, int i, boolean z) {
        if (i >= 0 && i <= com.xunmeng.pinduoduo.aop_defensor.l.u(this.mChildren)) {
            aVar.setParent(this);
            com.xunmeng.pinduoduo.aop_defensor.l.C(this.mChildren, i, aVar);
            p().addView(aVar.getView(), i, i(aVar));
            if (z) {
                try {
                    getOriginNode().getElements().add(i, aVar.getOriginNode());
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
            m();
        }
    }

    public void m() {
        if (this.mChildren == null) {
            return;
        }
        boolean z = false;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.mChildren);
        while (true) {
            if (!V.hasNext()) {
                break;
            } else if (((a) V.next()).getZIndex() != 0) {
                z = true;
                break;
            }
        }
        if (!z) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.mChildren);
        Collections.sort(arrayList, new Comparator<a>() { // from class: com.xunmeng.pinduoduo.lego.v8.component.m.1
            @Override // java.util.Comparator
            /* renamed from: b */
            public int compare(a aVar, a aVar2) {
                return aVar.getZIndex() - aVar2.getZIndex();
            }
        });
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
        while (V2.hasNext()) {
            ((a) V2.next()).mView.bringToFront();
        }
        p().invalidate();
    }

    public void n(a aVar) {
        this.mChildren.remove(aVar);
        p().removeView(aVar.getView());
        aVar.setParent(null);
        aVar.onComRemoved();
    }

    public void o(a aVar, a aVar2) {
        if (this.mChildren.contains(aVar)) {
            int indexOf = this.mChildren.indexOf(aVar);
            aVar.setParent(null);
            this.mChildren.remove(aVar);
            p().removeView(aVar.getView());
            aVar.onComRemoved();
            l(aVar2, indexOf, false);
            return;
        }
        com.xunmeng.pinduoduo.lego.log.d.f("BaseComponentGroup", "replaceComponent originComponent not found");
    }

    ViewGroup p() {
        return (ViewGroup) this.mView;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void addChildComponent(a aVar, boolean z) {
        j(aVar);
        if (z) {
            try {
                getOriginNode().addElement(aVar.getOriginNode());
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        m();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void append(List<a> list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            addChildComponent((a) V.next(), true);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void attachComToParent(a aVar, int i) {
        aVar.setParent(this);
        com.xunmeng.pinduoduo.aop_defensor.l.C(this.mChildren, i, aVar);
        if (p() instanceof YogaLayoutV8) {
            ((YogaLayoutV8) p()).attachViewToParent(aVar.getView(), i, i(aVar));
        } else if (p() instanceof LegoAbsoluteLayout) {
            ((LegoAbsoluteLayout) p()).attachViewToParent(aVar.getView(), i, i(aVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public L i(a aVar) {
        return g();
    }

    public void j(a aVar) {
        aVar.setParent(this);
        this.mChildren.add(aVar);
        p().addView(aVar.getView(), i(aVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void onComRemoved() {
        super.onComRemoved();
        try {
            for (a aVar : this.mChildren) {
                aVar.onComRemoved();
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void prepend(List<a> list) {
        for (int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1; u >= 0; u--) {
            l((a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, u), 0, true);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void removeAllComponent() {
        p().removeAllViews();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.mChildren);
        while (V.hasNext()) {
            a aVar = (a) V.next();
            aVar.setParent(null);
            aVar.onComRemoved();
        }
        this.mChildren.clear();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void removeDetachedCom(a aVar) {
        if (p() instanceof YogaLayoutV8) {
            ((YogaLayoutV8) p()).removeDetachedView(aVar.mView, false);
        } else if (p() instanceof LegoAbsoluteLayout) {
            ((LegoAbsoluteLayout) p()).removeDetachedView(aVar.mView, false);
        }
        aVar.onComRemoved();
    }

    public m(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        super(cVar, node);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void applyAttribute(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        super.applyAttribute(aVar, acVar);
    }
}
