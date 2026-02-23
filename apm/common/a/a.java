package com.xunmeng.pinduoduo.apm.common.a;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.f;
import com.google.protobuf.h;
import com.google.protobuf.l;
import com.google.protobuf.q;
import com.google.protobuf.u;
import com.xunmeng.pinduoduo.apm.common.a.c;
import java.io.IOException;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public final class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.apm.common.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0358a extends GeneratedMessageLite<C0358a, C0359a> implements com.xunmeng.pinduoduo.apm.common.a.b {
        public static final C0358a H;
        private static volatile u<C0358a> R;
        private MapFieldLite<String, String> O = MapFieldLite.emptyMapField();
        private MapFieldLite<String, Float> P = MapFieldLite.emptyMapField();
        private MapFieldLite<String, String> Q = MapFieldLite.emptyMapField();
        private l.e<c.a> N = z();

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.apm.common.a.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0359a extends GeneratedMessageLite.a<C0358a, C0359a> implements com.xunmeng.pinduoduo.apm.common.a.b {
            private C0359a() {
                super(C0358a.H);
            }

            public int z() {
                return ((C0358a) this.m).K();
            }

            public C0359a A(c.a aVar) {
                p();
                ((C0358a) this.m).L(aVar);
                return this;
            }

            /* synthetic */ C0359a(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.apm.common.a.a$a$b */
        /* loaded from: classes.dex */
        private static final class b {

            /* renamed from: a  reason: collision with root package name */
            static final q<String, String> f6531a = q.a(WireFormat.FieldType.STRING, com.pushsdk.a.d, WireFormat.FieldType.STRING, com.pushsdk.a.d);
        }

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.apm.common.a.a$a$c */
        /* loaded from: classes.dex */
        private static final class c {

            /* renamed from: a  reason: collision with root package name */
            static final q<String, Float> f6532a = q.a(WireFormat.FieldType.STRING, com.pushsdk.a.d, WireFormat.FieldType.FLOAT, Float.valueOf(0.0f));
        }

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.apm.common.a.a$a$d */
        /* loaded from: classes.dex */
        private static final class d {

            /* renamed from: a  reason: collision with root package name */
            static final q<String, String> f6533a = q.a(WireFormat.FieldType.STRING, com.pushsdk.a.d, WireFormat.FieldType.STRING, com.pushsdk.a.d);
        }

        @Override // com.google.protobuf.r
        public void I(CodedOutputStream codedOutputStream) throws IOException {
            for (int i = 0; i < this.N.size(); i++) {
                codedOutputStream.r(1, this.N.get(i));
            }
            for (Map.Entry<String, String> entry : T().entrySet()) {
                d.f6533a.e(codedOutputStream, 2, entry.getKey(), entry.getValue());
            }
            for (Map.Entry<String, Float> entry2 : U().entrySet()) {
                c.f6532a.e(codedOutputStream, 3, entry2.getKey(), entry2.getValue());
            }
            for (Map.Entry<String, String> entry3 : V().entrySet()) {
                b.f6531a.e(codedOutputStream, 4, entry3.getKey(), entry3.getValue());
            }
        }

        static {
            C0358a c0358a = new C0358a();
            H = c0358a;
            c0358a.m();
        }

        public static C0359a M() {
            return H.E();
        }

        private void S() {
            if (!this.N.a()) {
                this.N = GeneratedMessageLite.A(this.N);
            }
        }

        @Override // com.google.protobuf.r
        public int J() {
            int i = this.g;
            if (i != -1) {
                return i;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < this.N.size(); i3++) {
                i2 += CodedOutputStream.T(1, this.N.get(i3));
            }
            for (Map.Entry<String, String> entry : T().entrySet()) {
                i2 += d.f6533a.f(2, entry.getKey(), entry.getValue());
            }
            for (Map.Entry<String, Float> entry2 : U().entrySet()) {
                i2 += c.f6532a.f(3, entry2.getKey(), entry2.getValue());
            }
            for (Map.Entry<String, String> entry3 : V().entrySet()) {
                i2 += b.f6531a.f(4, entry3.getKey(), entry3.getValue());
            }
            this.g = i2;
            return i2;
        }

        public int K() {
            return this.N.size();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass1.f6530a, methodToInvoke.ordinal())) {
                case 1:
                    return new C0358a();
                case 2:
                    return H;
                case 3:
                    this.N.b();
                    this.O.makeImmutable();
                    this.P.makeImmutable();
                    this.Q.makeImmutable();
                    return null;
                case 4:
                    return new C0359a(null);
                case 5:
                    GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
                    C0358a c0358a = (C0358a) obj2;
                    this.N = gVar.k(this.N, c0358a.N);
                    this.O = gVar.o(this.O, c0358a.T());
                    this.P = gVar.o(this.P, c0358a.U());
                    this.Q = gVar.o(this.Q, c0358a.V());
                    GeneratedMessageLite.f fVar = GeneratedMessageLite.f.f1645a;
                    return this;
                case 6:
                    f fVar2 = (f) obj;
                    h hVar = (h) obj2;
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int i = fVar2.i();
                                if (i != 0) {
                                    if (i != 10) {
                                        if (i != 18) {
                                            if (i != 26) {
                                                if (i != 34) {
                                                    if (!fVar2.k(i)) {
                                                    }
                                                } else {
                                                    if (!this.Q.isMutable()) {
                                                        this.Q = this.Q.mutableCopy();
                                                    }
                                                    b.f6531a.g(this.Q, fVar2, hVar);
                                                }
                                            } else {
                                                if (!this.P.isMutable()) {
                                                    this.P = this.P.mutableCopy();
                                                }
                                                c.f6532a.g(this.P, fVar2, hVar);
                                            }
                                        } else {
                                            if (!this.O.isMutable()) {
                                                this.O = this.O.mutableCopy();
                                            }
                                            d.f6533a.g(this.O, fVar2, hVar);
                                        }
                                    } else {
                                        if (!this.N.a()) {
                                            this.N = GeneratedMessageLite.A(this.N);
                                        }
                                        this.N.add((c.a) fVar2.x(c.a.S(), hVar));
                                    }
                                }
                                z = true;
                            } catch (IOException e) {
                                throw new RuntimeException(new InvalidProtocolBufferException(e.getMessage()).setUnfinishedMessage(this));
                            }
                        } catch (InvalidProtocolBufferException e2) {
                            throw new RuntimeException(e2.setUnfinishedMessage(this));
                        }
                    }
                    break;
                case 7:
                    break;
                case 8:
                    if (R == null) {
                        synchronized (C0358a.class) {
                            if (R == null) {
                                R = new GeneratedMessageLite.b(H);
                            }
                        }
                    }
                    return R;
                default:
                    throw new UnsupportedOperationException();
            }
            return H;
        }

        private C0358a() {
        }

        public void L(c.a aVar) {
            aVar.getClass();
            S();
            this.N.add(aVar);
        }

        private MapFieldLite<String, String> T() {
            return this.O;
        }

        private MapFieldLite<String, Float> U() {
            return this.P;
        }

        private MapFieldLite<String, String> V() {
            return this.Q;
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.apm.common.a.a$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6530a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f6530a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6530a[GeneratedMessageLite.MethodToInvoke.IS_INITIALIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6530a[GeneratedMessageLite.MethodToInvoke.MAKE_IMMUTABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6530a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6530a[GeneratedMessageLite.MethodToInvoke.VISIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6530a[GeneratedMessageLite.MethodToInvoke.MERGE_FROM_STREAM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6530a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6530a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }
}
