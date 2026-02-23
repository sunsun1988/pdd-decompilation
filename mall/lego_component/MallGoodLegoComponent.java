package com.xunmeng.pinduoduo.mall.lego_component;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.component.e;
import com.xunmeng.pinduoduo.lego.v8.core.c;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.mall.entity.MallGoods;
import com.xunmeng.pinduoduo.mall.holder.cz;
import com.xunmeng.pinduoduo.mall.holder.n;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallGoodLegoComponent extends e<View> {
    private n holder;
    private View rootView;
    private static final String NODE_NAME = "com.xunmeng.pinduoduo.mall.lego_component.MallGoodLegoComponent";
    private static final a.b nodeDescription = new a.b(NODE_NAME, -1);
    private static final e.a iComponentBuilder = new e.a() { // from class: com.xunmeng.pinduoduo.mall.lego_component.MallGoodLegoComponent.1
        @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
        public com.xunmeng.pinduoduo.lego.v8.component.a b(c cVar, Node node) {
            return new MallGoodLegoComponent(cVar, node);
        }

        @Override // com.xunmeng.pinduoduo.lego.v8.component.e.a
        public Class a() {
            return MallGoodLegoComponent.class;
        }
    };

    private void bindData(MallGoods mallGoods) {
        n nVar;
        if (mallGoods != null && (nVar = this.holder) != null) {
            cz.e(nVar, 0, Collections.singletonList(mallGoods), false, false, false, false, false, null, false);
            View findViewById = this.holder.itemView.findViewById(R.id.pdd_res_0x7f091098);
            if (findViewById != null) {
                l.T(findViewById, 8);
            }
            TextView textView = (TextView) this.holder.itemView.findViewById(R.id.pdd_res_0x7f091a79);
            if (textView != null && l.R("券后", textView.getText())) {
                textView.setText(R.string.app_mall_new_customer);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.e
    protected void applyCustomProperty(JSONObject jSONObject, com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        if (jSONObject != null) {
            View view = this.rootView;
            double displayWidth = ScreenUtil.getDisplayWidth();
            Double.isNaN(displayWidth);
            this.holder = new n(view, (int) (displayWidth / 3.0d), null, null, null);
            JSONObject optJSONObject = jSONObject.optJSONObject("goods_model");
            if (optJSONObject != null) {
                bindData((MallGoods) JSONFormatUtils.fromJson(optJSONObject, MallGoods.class));
            }
            final Object opt = jSONObject.opt("on_tap_native_action");
            if (opt instanceof Parser.Node) {
                this.holder.itemView.setOnClickListener(new View.OnClickListener(this, opt) { // from class: com.xunmeng.pinduoduo.mall.lego_component.a

                    /* renamed from: a  reason: collision with root package name */
                    private final MallGoodLegoComponent f17785a;
                    private final Object b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        this.f17785a.lambda$applyCustomProperty$0$MallGoodLegoComponent(this.b, view2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f17785a = this;
                        this.b = opt;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$applyCustomProperty$0$MallGoodLegoComponent(Object obj, View view) {
        try {
            this.legoContext.cf().r((Parser.Node) obj);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            this.legoContext.bz().h(this.legoContext.bI(), 1002, "mall on_tap_native_action fail");
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    protected View createView(c cVar, Node node) {
        View inflate = LayoutInflater.from(cVar.bI()).inflate(R.layout.pdd_res_0x7f0c0318, (ViewGroup) null);
        this.rootView = inflate;
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.e
    public Parser.Node onDomAction(String str, List<Parser.Node> list) {
        return Parser.Node.undefinedNode();
    }

    public MallGoodLegoComponent(c cVar, Node node) {
        super(cVar, node);
    }

    public static e.a createComponentBuilder() {
        return iComponentBuilder;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    protected a.b getNodeDescription() {
        return nodeDescription;
    }
}
