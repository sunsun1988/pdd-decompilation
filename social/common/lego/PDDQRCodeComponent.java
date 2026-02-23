package com.xunmeng.pinduoduo.social.common.lego;

import android.graphics.Bitmap;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.component.e;
import com.xunmeng.pinduoduo.lego.v8.core.c;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.qrcode.api.EccLevel;
import com.xunmeng.pinduoduo.qrcode.api.QRCodeService;
import com.xunmeng.pinduoduo.qrcode.api.c;
import com.xunmeng.router.Router;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PDDQRCodeComponent extends e<FrameLayout> {
    private static final String TAG = "PDDQRCodeComponent";
    static final a.b nodeDescription = new a.b("com.xunmeng.pinduoduo.social.common.lego.PDDQRCodeComponent", -1);
    private ImageView ivQrCode;

    public static e.a createComponentBuilder() {
        return new e.a() { // from class: com.xunmeng.pinduoduo.social.common.lego.PDDQRCodeComponent.1
            @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
            public a<?> b(c cVar, Node node) {
                return new PDDQRCodeComponent(cVar, node);
            }

            @Override // com.xunmeng.pinduoduo.lego.v8.component.e.a
            public Class<?> a() {
                return PDDQRCodeComponent.class;
            }
        };
    }

    private static Bitmap makeTintBitmap(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        for (int i3 = 0; i3 < width; i3++) {
            for (int i4 = 0; i4 < height; i4++) {
                if (bitmap.getPixel(i3, i4) == -16777216) {
                    createBitmap.setPixel(i3, i4, i);
                } else {
                    createBitmap.setPixel(i3, i4, i2);
                }
            }
        }
        return createBitmap;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.e
    protected void applyCustomProperty(JSONObject jSONObject, com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        int i;
        int i2;
        String str = com.pushsdk.a.d;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074Yr", "0");
        if (jSONObject == null) {
            return;
        }
        int i3 = 0;
        if (jSONObject.has("size")) {
            i3 = ScreenUtil.dip2px(jSONObject.optInt("size", 0));
        }
        if (jSONObject.has(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA)) {
            str = jSONObject.optString(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, com.pushsdk.a.d);
        }
        if (jSONObject.has("color")) {
            i = jSONObject.optInt("color", -16777216);
        } else {
            i = -16777216;
        }
        if (jSONObject.has("backgroundColor")) {
            i2 = jSONObject.optInt("backgroundColor", -1);
        } else {
            i2 = -1;
        }
        PLog.logI(TAG, "applyCustomProperty size = " + i3 + ", data = " + str, "0");
        Bitmap encodeQRImage = ((QRCodeService) Router.build("router_qrcode_service").getModuleService(QRCodeService.class)).encodeQRImage(new c.a().a(str).b(i3).c(i3).d(EccLevel.L).e());
        if (encodeQRImage != null) {
            if (i != -16777216 || i2 != -1) {
                encodeQRImage = makeTintBitmap(encodeQRImage, i, i2);
            }
            this.ivQrCode.setImageBitmap(encodeQRImage);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public FrameLayout createView(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        int i;
        float gd = node.getAttributeModel().gd();
        float ge = node.getAttributeModel().ge();
        PLog.logI(TAG, "createView: width = " + gd + ", height = " + ge, "0");
        FrameLayout frameLayout = new FrameLayout(cVar.bI());
        int i2 = -2;
        if (gd > 0.0f) {
            i = (int) gd;
        } else {
            i = -2;
        }
        if (ge > 0.0f) {
            i2 = (int) ge;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i2);
        layoutParams.gravity = 17;
        ImageView imageView = new ImageView(cVar.bI());
        this.ivQrCode = imageView;
        frameLayout.addView(imageView, layoutParams);
        return frameLayout;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.e
    public Parser.Node onDomAction(String str, List<Parser.Node> list) {
        return Parser.Node.undefinedNode();
    }

    public PDDQRCodeComponent(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        super(cVar, node);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    protected a.b getNodeDescription() {
        return nodeDescription;
    }
}
