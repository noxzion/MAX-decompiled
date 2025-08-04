package ru.ok.tamtam.nano;

import com.google.protobuf.nano.CodedOutputByteBufferNano$OutOfSpaceException;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import defpackage.gr8;
import defpackage.gt5;
import defpackage.iu7;
import defpackage.n13;
import defpackage.o13;
import one.me.common.drawable.SavedMessagesIconDrawable;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class a extends gr8 {
    public static volatile a[] m;
    public String a = "";
    public String b = "";
    public String c = "";
    public long[] d;
    public long[] e;
    public String[] f;
    public boolean g;
    public Protos.MessageElements h;
    public long i;
    public gt5 j;
    public gt5 k;
    public gt5 l;

    public a() {
        long[] jArr = iu7.l;
        this.d = jArr;
        this.e = jArr;
        this.f = iu7.n;
        this.g = false;
        this.h = null;
        this.i = 0L;
        this.j = null;
        this.k = null;
        this.l = null;
        this.cachedSize = -1;
    }

    @Override // defpackage.gr8
    public final int computeSerializedSize() {
        long[] jArr;
        long[] jArr2;
        int i = 0;
        int iL = !this.a.equals("") ? o13.l(1, this.a) : 0;
        if (!this.b.equals("")) {
            iL += o13.l(2, this.b);
        }
        if (!this.c.equals("")) {
            iL += o13.l(3, this.c);
        }
        long[] jArr3 = this.d;
        if (jArr3 != null && jArr3.length > 0) {
            int i2 = 0;
            int iK = 0;
            while (true) {
                jArr2 = this.d;
                if (i2 >= jArr2.length) {
                    break;
                }
                iK += o13.k(jArr2[i2]);
                i2++;
            }
            iL = iL + iK + jArr2.length;
        }
        long[] jArr4 = this.e;
        if (jArr4 != null && jArr4.length > 0) {
            int i3 = 0;
            int iK2 = 0;
            while (true) {
                jArr = this.e;
                if (i3 >= jArr.length) {
                    break;
                }
                iK2 += o13.k(jArr[i3]);
                i3++;
            }
            iL = iL + iK2 + jArr.length;
        }
        String[] strArr = this.f;
        if (strArr != null && strArr.length > 0) {
            int iJ = 0;
            int i4 = 0;
            while (true) {
                String[] strArr2 = this.f;
                if (i >= strArr2.length) {
                    break;
                }
                String str = strArr2[i];
                if (str != null) {
                    i4++;
                    int iQ = o13.q(str);
                    iJ = o13.j(iQ) + iQ + iJ;
                }
                i++;
            }
            iL = iL + iJ + i4;
        }
        if (this.g) {
            iL += o13.a(7);
        }
        Protos.MessageElements messageElements = this.h;
        if (messageElements != null) {
            iL += o13.i(8, messageElements);
        }
        long j = this.i;
        if (j != 0) {
            iL += o13.h(9, j);
        }
        gt5 gt5Var = this.j;
        if (gt5Var != null) {
            iL += o13.i(10, gt5Var);
        }
        gt5 gt5Var2 = this.k;
        if (gt5Var2 != null) {
            iL += o13.i(11, gt5Var2);
        }
        gt5 gt5Var3 = this.l;
        return gt5Var3 != null ? iL + o13.i(12, gt5Var3) : iL;
    }

    @Override // defpackage.gr8
    public final gr8 mergeFrom(n13 n13Var) throws InvalidProtocolBufferNanoException {
        while (true) {
            int iS = n13Var.s();
            switch (iS) {
                case 0:
                    break;
                case 10:
                    this.a = n13Var.r();
                    break;
                case 18:
                    this.b = n13Var.r();
                    break;
                case 26:
                    this.c = n13Var.r();
                    break;
                case 32:
                    int iZ = iu7.z(n13Var, 32);
                    long[] jArr = this.d;
                    int length = jArr == null ? 0 : jArr.length;
                    int i = iZ + length;
                    long[] jArr2 = new long[i];
                    if (length != 0) {
                        System.arraycopy(jArr, 0, jArr2, 0, length);
                    }
                    while (length < i - 1) {
                        jArr2[length] = n13Var.q();
                        n13Var.s();
                        length++;
                    }
                    jArr2[length] = n13Var.q();
                    this.d = jArr2;
                    break;
                case 34:
                    int iE = n13Var.e(n13Var.p());
                    int iC = n13Var.c();
                    int i2 = 0;
                    while (n13Var.b() > 0) {
                        n13Var.q();
                        i2++;
                    }
                    n13Var.t(iC);
                    long[] jArr3 = this.d;
                    int length2 = jArr3 == null ? 0 : jArr3.length;
                    int i3 = i2 + length2;
                    long[] jArr4 = new long[i3];
                    if (length2 != 0) {
                        System.arraycopy(jArr3, 0, jArr4, 0, length2);
                    }
                    while (length2 < i3) {
                        jArr4[length2] = n13Var.q();
                        length2++;
                    }
                    this.d = jArr4;
                    n13Var.d(iE);
                    break;
                case SavedMessagesIconDrawable.SMALL_SIZE /* 40 */:
                    int iZ2 = iu7.z(n13Var, 40);
                    long[] jArr5 = this.e;
                    int length3 = jArr5 == null ? 0 : jArr5.length;
                    int i4 = iZ2 + length3;
                    long[] jArr6 = new long[i4];
                    if (length3 != 0) {
                        System.arraycopy(jArr5, 0, jArr6, 0, length3);
                    }
                    while (length3 < i4 - 1) {
                        jArr6[length3] = n13Var.q();
                        n13Var.s();
                        length3++;
                    }
                    jArr6[length3] = n13Var.q();
                    this.e = jArr6;
                    break;
                case 42:
                    int iE2 = n13Var.e(n13Var.p());
                    int iC2 = n13Var.c();
                    int i5 = 0;
                    while (n13Var.b() > 0) {
                        n13Var.q();
                        i5++;
                    }
                    n13Var.t(iC2);
                    long[] jArr7 = this.e;
                    int length4 = jArr7 == null ? 0 : jArr7.length;
                    int i6 = i5 + length4;
                    long[] jArr8 = new long[i6];
                    if (length4 != 0) {
                        System.arraycopy(jArr7, 0, jArr8, 0, length4);
                    }
                    while (length4 < i6) {
                        jArr8[length4] = n13Var.q();
                        length4++;
                    }
                    this.e = jArr8;
                    n13Var.d(iE2);
                    break;
                case 50:
                    int iZ3 = iu7.z(n13Var, 50);
                    String[] strArr = this.f;
                    int length5 = strArr == null ? 0 : strArr.length;
                    int i7 = iZ3 + length5;
                    String[] strArr2 = new String[i7];
                    if (length5 != 0) {
                        System.arraycopy(strArr, 0, strArr2, 0, length5);
                    }
                    while (length5 < i7 - 1) {
                        strArr2[length5] = n13Var.r();
                        n13Var.s();
                        length5++;
                    }
                    strArr2[length5] = n13Var.r();
                    this.f = strArr2;
                    break;
                case 56:
                    this.g = n13Var.f();
                    break;
                case 66:
                    if (this.h == null) {
                        this.h = new Protos.MessageElements();
                    }
                    n13Var.j(this.h);
                    break;
                case 72:
                    this.i = n13Var.q();
                    break;
                case 82:
                    if (this.j == null) {
                        this.j = new gt5(0);
                    }
                    n13Var.j(this.j);
                    break;
                case 90:
                    if (this.k == null) {
                        this.k = new gt5(2);
                    }
                    n13Var.j(this.k);
                    break;
                case 98:
                    if (this.l == null) {
                        this.l = new gt5(1);
                    }
                    n13Var.j(this.l);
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
        if (!this.a.equals("")) {
            o13Var.E(1, this.a);
        }
        if (!this.b.equals("")) {
            o13Var.E(2, this.b);
        }
        if (!this.c.equals("")) {
            o13Var.E(3, this.c);
        }
        long[] jArr = this.d;
        int i = 0;
        if (jArr != null && jArr.length > 0) {
            int i2 = 0;
            while (true) {
                long[] jArr2 = this.d;
                if (i2 >= jArr2.length) {
                    break;
                }
                o13Var.x(4, jArr2[i2]);
                i2++;
            }
        }
        long[] jArr3 = this.e;
        if (jArr3 != null && jArr3.length > 0) {
            int i3 = 0;
            while (true) {
                long[] jArr4 = this.e;
                if (i3 >= jArr4.length) {
                    break;
                }
                o13Var.x(5, jArr4[i3]);
                i3++;
            }
        }
        String[] strArr = this.f;
        if (strArr != null && strArr.length > 0) {
            while (true) {
                String[] strArr2 = this.f;
                if (i >= strArr2.length) {
                    break;
                }
                String str = strArr2[i];
                if (str != null) {
                    o13Var.E(6, str);
                }
                i++;
            }
        }
        boolean z = this.g;
        if (z) {
            o13Var.r(7, z);
        }
        Protos.MessageElements messageElements = this.h;
        if (messageElements != null) {
            o13Var.y(8, messageElements);
        }
        long j = this.i;
        if (j != 0) {
            o13Var.x(9, j);
        }
        gt5 gt5Var = this.j;
        if (gt5Var != null) {
            o13Var.y(10, gt5Var);
        }
        gt5 gt5Var2 = this.k;
        if (gt5Var2 != null) {
            o13Var.y(11, gt5Var2);
        }
        gt5 gt5Var3 = this.l;
        if (gt5Var3 != null) {
            o13Var.y(12, gt5Var3);
        }
    }
}
