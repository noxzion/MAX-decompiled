package defpackage;

import com.google.protobuf.nano.CodedOutputByteBufferNano$OutOfSpaceException;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import one.me.common.drawable.SavedMessagesIconDrawable;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class eib extends gr8 {
    public static volatile eib[] o;
    public long a = 0;
    public String b = "";
    public String c = "";
    public int d = 0;
    public long e = 0;
    public String f = "";
    public long g = 0;
    public String h = "";
    public int i = 0;
    public int[] j = iu7.k;
    public String k = "";
    public dib l = null;
    public bib m = null;
    public Protos.Attaches.Attach n = null;

    public eib() {
        this.cachedSize = -1;
    }

    @Override // defpackage.gr8
    public final int computeSerializedSize() {
        int[] iArr;
        long j = this.a;
        int i = 0;
        int iH = j != 0 ? o13.h(1, j) : 0;
        if (!this.b.equals("")) {
            iH += o13.l(2, this.b);
        }
        if (!this.c.equals("")) {
            iH += o13.l(3, this.c);
        }
        int i2 = this.d;
        if (i2 != 0) {
            iH += o13.f(4, i2);
        }
        long j2 = this.e;
        if (j2 != 0) {
            iH += o13.h(5, j2);
        }
        if (!this.f.equals("")) {
            iH += o13.l(6, this.f);
        }
        long j3 = this.g;
        if (j3 != 0) {
            iH += o13.h(7, j3);
        }
        if (!this.h.equals("")) {
            iH += o13.l(8, this.h);
        }
        int i3 = this.i;
        if (i3 != 0) {
            iH += o13.f(9, i3);
        }
        int[] iArr2 = this.j;
        if (iArr2 != null && iArr2.length > 0) {
            int iG = 0;
            while (true) {
                iArr = this.j;
                if (i >= iArr.length) {
                    break;
                }
                iG += o13.g(iArr[i]);
                i++;
            }
            iH = iH + iG + iArr.length;
        }
        if (!this.k.equals("")) {
            iH += o13.l(12, this.k);
        }
        dib dibVar = this.l;
        if (dibVar != null) {
            iH += o13.i(13, dibVar);
        }
        bib bibVar = this.m;
        if (bibVar != null) {
            iH += o13.i(14, bibVar);
        }
        Protos.Attaches.Attach attach = this.n;
        return attach != null ? iH + o13.i(15, attach) : iH;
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
                case 32:
                    this.d = n13Var.p();
                    break;
                case SavedMessagesIconDrawable.SMALL_SIZE /* 40 */:
                    this.e = n13Var.q();
                    break;
                case 50:
                    this.f = n13Var.r();
                    break;
                case 56:
                    this.g = n13Var.q();
                    break;
                case 66:
                    this.h = n13Var.r();
                    break;
                case 72:
                    this.i = n13Var.p();
                    break;
                case 88:
                    int iZ = iu7.z(n13Var, 88);
                    int[] iArr = this.j;
                    int length = iArr == null ? 0 : iArr.length;
                    int i = iZ + length;
                    int[] iArr2 = new int[i];
                    if (length != 0) {
                        System.arraycopy(iArr, 0, iArr2, 0, length);
                    }
                    while (length < i - 1) {
                        iArr2[length] = n13Var.p();
                        n13Var.s();
                        length++;
                    }
                    iArr2[length] = n13Var.p();
                    this.j = iArr2;
                    break;
                case 90:
                    int iE = n13Var.e(n13Var.p());
                    int iC = n13Var.c();
                    int i2 = 0;
                    while (n13Var.b() > 0) {
                        n13Var.p();
                        i2++;
                    }
                    n13Var.t(iC);
                    int[] iArr3 = this.j;
                    int length2 = iArr3 == null ? 0 : iArr3.length;
                    int i3 = i2 + length2;
                    int[] iArr4 = new int[i3];
                    if (length2 != 0) {
                        System.arraycopy(iArr3, 0, iArr4, 0, length2);
                    }
                    while (length2 < i3) {
                        iArr4[length2] = n13Var.p();
                        length2++;
                    }
                    this.j = iArr4;
                    n13Var.d(iE);
                    break;
                case 98:
                    this.k = n13Var.r();
                    break;
                case 106:
                    if (this.l == null) {
                        dib dibVar = new dib();
                        dibVar.a = 0.0f;
                        dibVar.b = 0.0f;
                        dibVar.c = 0;
                        dibVar.d = false;
                        dibVar.cachedSize = -1;
                        this.l = dibVar;
                    }
                    n13Var.j(this.l);
                    break;
                case 114:
                    if (this.m == null) {
                        bib bibVar = new bib();
                        bibVar.a = "";
                        bibVar.b = "";
                        bibVar.c = "";
                        bibVar.d = null;
                        bibVar.e = "";
                        bibVar.f = null;
                        bibVar.cachedSize = -1;
                        this.m = bibVar;
                    }
                    n13Var.j(this.m);
                    break;
                case 122:
                    if (this.n == null) {
                        this.n = new Protos.Attaches.Attach();
                    }
                    n13Var.j(this.n);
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
        int i = this.d;
        if (i != 0) {
            o13Var.w(4, i);
        }
        long j2 = this.e;
        if (j2 != 0) {
            o13Var.x(5, j2);
        }
        if (!this.f.equals("")) {
            o13Var.E(6, this.f);
        }
        long j3 = this.g;
        if (j3 != 0) {
            o13Var.x(7, j3);
        }
        if (!this.h.equals("")) {
            o13Var.E(8, this.h);
        }
        int i2 = this.i;
        if (i2 != 0) {
            o13Var.w(9, i2);
        }
        int[] iArr = this.j;
        if (iArr != null && iArr.length > 0) {
            int i3 = 0;
            while (true) {
                int[] iArr2 = this.j;
                if (i3 >= iArr2.length) {
                    break;
                }
                o13Var.w(11, iArr2[i3]);
                i3++;
            }
        }
        if (!this.k.equals("")) {
            o13Var.E(12, this.k);
        }
        dib dibVar = this.l;
        if (dibVar != null) {
            o13Var.y(13, dibVar);
        }
        bib bibVar = this.m;
        if (bibVar != null) {
            o13Var.y(14, bibVar);
        }
        Protos.Attaches.Attach attach = this.n;
        if (attach != null) {
            o13Var.y(15, attach);
        }
    }
}
