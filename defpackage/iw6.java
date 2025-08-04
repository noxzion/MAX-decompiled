package defpackage;

import com.google.protobuf.nano.CodedOutputByteBufferNano$OutOfSpaceException;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import java.util.Arrays;
import org.webrtc.EglBase;

/* loaded from: classes.dex */
public final class iw6 extends gr8 {
    public static volatile iw6[] u;
    public long a = 0;
    public String b = "";
    public String c = "";
    public String d = "";
    public String e = "";
    public long f = 0;
    public int g = 0;
    public int h = 0;
    public boolean i = false;
    public boolean j = false;
    public boolean k = false;
    public long l = 0;
    public long m = 0;
    public String n = "";
    public byte[] o = iu7.o;
    public String p = "";
    public mw6[] q = mw6.a();
    public long r = 0;
    public String s = "";
    public boolean t = false;

    public iw6() {
        this.cachedSize = -1;
    }

    @Override // defpackage.gr8
    public final int computeSerializedSize() {
        long j = this.a;
        int i = 0;
        int iH = j != 0 ? o13.h(1, j) : 0;
        if (!this.b.equals("")) {
            iH += o13.l(2, this.b);
        }
        if (!this.c.equals("")) {
            iH += o13.l(3, this.c);
        }
        if (!this.d.equals("")) {
            iH += o13.l(4, this.d);
        }
        if (!this.e.equals("")) {
            iH += o13.l(5, this.e);
        }
        long j2 = this.f;
        if (j2 != 0) {
            iH += o13.k(j2) + o13.m(6);
        }
        int i2 = this.g;
        if (i2 != 0) {
            iH += o13.f(7, i2);
        }
        int i3 = this.h;
        if (i3 != 0) {
            iH += o13.f(8, i3);
        }
        if (this.i) {
            iH += o13.a(9);
        }
        if (this.j) {
            iH += o13.a(10);
        }
        if (this.k) {
            iH += o13.a(11);
        }
        long j3 = this.l;
        if (j3 != 0) {
            iH += o13.k(j3) + o13.m(12);
        }
        long j4 = this.m;
        if (j4 != 0) {
            iH += o13.h(13, j4);
        }
        if (!this.n.equals("")) {
            iH += o13.l(14, this.n);
        }
        if (!Arrays.equals(this.o, iu7.o)) {
            iH += o13.b(15, this.o);
        }
        if (!this.p.equals("")) {
            iH += o13.l(16, this.p);
        }
        mw6[] mw6VarArr = this.q;
        if (mw6VarArr != null && mw6VarArr.length > 0) {
            while (true) {
                mw6[] mw6VarArr2 = this.q;
                if (i >= mw6VarArr2.length) {
                    break;
                }
                mw6 mw6Var = mw6VarArr2[i];
                if (mw6Var != null) {
                    iH = o13.i(17, mw6Var) + iH;
                }
                i++;
            }
        }
        long j5 = this.r;
        if (j5 != 0) {
            iH += o13.h(18, j5);
        }
        if (!this.s.equals("")) {
            iH += o13.l(19, this.s);
        }
        return this.t ? iH + o13.a(20) : iH;
    }

    @Override // defpackage.gr8
    public final gr8 mergeFrom(n13 n13Var) throws InvalidProtocolBufferNanoException {
        while (true) {
            int iS = n13Var.s();
            switch (iS) {
                case 0:
                    break;
                case 8:
                    this.a = n13Var.q();
                    break;
                case 18:
                    this.b = n13Var.r();
                    break;
                case 26:
                    this.c = n13Var.r();
                    break;
                case 34:
                    this.d = n13Var.r();
                    break;
                case 42:
                    this.e = n13Var.r();
                    break;
                case 48:
                    this.f = n13Var.q();
                    break;
                case 56:
                    this.g = n13Var.p();
                    break;
                case EglBase.EGL_OPENGL_ES3_BIT /* 64 */:
                    this.h = n13Var.p();
                    break;
                case 72:
                    this.i = n13Var.f();
                    break;
                case 80:
                    this.j = n13Var.f();
                    break;
                case 88:
                    this.k = n13Var.f();
                    break;
                case 96:
                    this.l = n13Var.q();
                    break;
                case 104:
                    this.m = n13Var.q();
                    break;
                case 114:
                    this.n = n13Var.r();
                    break;
                case 122:
                    this.o = n13Var.g();
                    break;
                case 130:
                    this.p = n13Var.r();
                    break;
                case 138:
                    int iZ = iu7.z(n13Var, 138);
                    mw6[] mw6VarArr = this.q;
                    int length = mw6VarArr == null ? 0 : mw6VarArr.length;
                    int i = iZ + length;
                    mw6[] mw6VarArr2 = new mw6[i];
                    if (length != 0) {
                        System.arraycopy(mw6VarArr, 0, mw6VarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        mw6 mw6Var = new mw6();
                        mw6VarArr2[length] = mw6Var;
                        n13Var.j(mw6Var);
                        n13Var.s();
                        length++;
                    }
                    mw6 mw6Var2 = new mw6();
                    mw6VarArr2[length] = mw6Var2;
                    n13Var.j(mw6Var2);
                    this.q = mw6VarArr2;
                    break;
                case 144:
                    this.r = n13Var.q();
                    break;
                case 154:
                    this.s = n13Var.r();
                    break;
                case 160:
                    this.t = n13Var.f();
                    break;
                default:
                    if (!n13Var.u(iS)) {
                        break;
                    } else {
                        break;
                    }
            }
        }
        return this;
    }

    @Override // defpackage.gr8
    public final void writeTo(o13 o13Var) throws CodedOutputByteBufferNano$OutOfSpaceException {
        long j = this.a;
        if (j != 0) {
            o13Var.x(1, j);
        }
        if (!this.b.equals("")) {
            o13Var.E(2, this.b);
        }
        if (!this.c.equals("")) {
            o13Var.E(3, this.c);
        }
        if (!this.d.equals("")) {
            o13Var.E(4, this.d);
        }
        if (!this.e.equals("")) {
            o13Var.E(5, this.e);
        }
        long j2 = this.f;
        int i = 0;
        if (j2 != 0) {
            o13Var.F(6, 0);
            o13Var.D(j2);
        }
        int i2 = this.g;
        if (i2 != 0) {
            o13Var.w(7, i2);
        }
        int i3 = this.h;
        if (i3 != 0) {
            o13Var.w(8, i3);
        }
        boolean z = this.i;
        if (z) {
            o13Var.r(9, z);
        }
        boolean z2 = this.j;
        if (z2) {
            o13Var.r(10, z2);
        }
        boolean z3 = this.k;
        if (z3) {
            o13Var.r(11, z3);
        }
        long j3 = this.l;
        if (j3 != 0) {
            o13Var.F(12, 0);
            o13Var.D(j3);
        }
        long j4 = this.m;
        if (j4 != 0) {
            o13Var.x(13, j4);
        }
        if (!this.n.equals("")) {
            o13Var.E(14, this.n);
        }
        if (!Arrays.equals(this.o, iu7.o)) {
            o13Var.s(15, this.o);
        }
        if (!this.p.equals("")) {
            o13Var.E(16, this.p);
        }
        mw6[] mw6VarArr = this.q;
        if (mw6VarArr != null && mw6VarArr.length > 0) {
            while (true) {
                mw6[] mw6VarArr2 = this.q;
                if (i >= mw6VarArr2.length) {
                    break;
                }
                mw6 mw6Var = mw6VarArr2[i];
                if (mw6Var != null) {
                    o13Var.y(17, mw6Var);
                }
                i++;
            }
        }
        long j5 = this.r;
        if (j5 != 0) {
            o13Var.x(18, j5);
        }
        if (!this.s.equals("")) {
            o13Var.E(19, this.s);
        }
        boolean z4 = this.t;
        if (z4) {
            o13Var.r(20, z4);
        }
    }
}
