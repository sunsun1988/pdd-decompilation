package com.xunmeng.pinduoduo.lego.v8.node;

import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.lego.v8.parser.a;
import com.xunmeng.pinduoduo.lego.v8.utils.StyleTextEntityV8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class Node implements Cloneable {
    public static final int CUSTOM_OP = -1;
    a attributeModel;
    public short childLength;
    private final String customType;
    private boolean dirty;
    public short id;
    public List<Node> mElements;
    private final int op;
    public Object tag;

    public void clearDirty() {
        this.dirty = false;
    }

    public void renewRp(float f) {
        this.dirty = true;
        this.attributeModel.gb(f);
        if (this.attributeModel.f16929a != null) {
            Iterator V = l.V(this.attributeModel.f16929a);
            while (V.hasNext()) {
                ((Node) V.next()).renewRp(f);
            }
            ArrayList arrayList = new ArrayList(l.u(this.attributeModel.f16929a));
            arrayList.addAll(this.attributeModel.f16929a);
            this.attributeModel.f16929a = arrayList;
        }
        if (this.attributeModel.b != null) {
            Iterator V2 = l.V(this.attributeModel.b);
            while (V2.hasNext()) {
                ((StyleTextEntityV8) V2.next()).renewRp(f);
            }
        }
        List<Node> list = this.mElements;
        if (list != null) {
            Iterator V3 = l.V(list);
            while (V3.hasNext()) {
                Object next = V3.next();
                if (next instanceof Node) {
                    ((Node) next).renewRp(f);
                } else if (next instanceof Parser.Node) {
                    Parser.Node node = (Parser.Node) next;
                    if (node.t == 9 && (node.l instanceof Node)) {
                        ((Node) node.l).renewRp(f);
                    }
                }
            }
        }
    }

    public void setDirty() {
        this.dirty = true;
    }

    public List<Node> getElements() {
        if (this.mElements == null) {
            this.mElements = new ArrayList();
        }
        return this.mElements;
    }

    public List<JSONObject> getImprTrackList() {
        ArrayList arrayList = new ArrayList();
        a aVar = this.attributeModel;
        if (aVar != null && aVar.s != 0) {
            return arrayList;
        }
        a aVar2 = this.attributeModel;
        if (aVar2 != null && aVar2.gi() != null && (this.attributeModel.f == 0 || this.attributeModel.f == 2)) {
            arrayList.add(this.attributeModel.gi());
        }
        List<Node> list = this.mElements;
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                List<JSONObject> imprTrackList = ((Node) V.next()).getImprTrackList();
                if (imprTrackList != null) {
                    arrayList.addAll(imprTrackList);
                }
            }
        }
        return arrayList;
    }

    public boolean hasChild() {
        List<Node> list = this.mElements;
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    public Node(int i, a aVar) {
        this.op = i;
        this.customType = null;
        this.attributeModel = aVar;
    }

    public Node(String str, a aVar) {
        this.op = -1;
        this.customType = str;
        this.attributeModel = aVar;
    }

    public void addElement(Node node) {
        getElements().add(node);
    }

    public void setAttributeModel(a aVar) {
        this.attributeModel = aVar;
    }

    public a getAttributeModel() {
        return this.attributeModel;
    }

    public String getCustomType() {
        return this.customType;
    }

    public int getOp() {
        return this.op;
    }

    public boolean isDirty() {
        return this.dirty;
    }
}
