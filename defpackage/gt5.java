package defpackage;

import com.google.protobuf.nano.CodedOutputByteBufferNano$OutOfSpaceException;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class gt5 extends gr8 {
    public final /* synthetic */ int a;
    public Serializable b;

    /* JADX WARN: Type inference failed for: r2v1, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r2v4, types: [ht5[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.io.Serializable, long[]] */
    public gt5(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = iu7.k;
                this.cachedSize = -1;
                return;
            case 2:
                if (ht5.i == null) {
                    synchronized (tz6.b) {
                        try {
                            if (ht5.i == null) {
                                ht5.i = new ht5[0];
                            }
                        } finally {
                        }
                    }
                }
                this.b = ht5.i;
                this.cachedSize = -1;
                return;
            case 3:
                this.b = "";
                this.cachedSize = -1;
                return;
            default:
                this.b = iu7.l;
                this.cachedSize = -1;
                return;
        }
    }

    @Override // defpackage.gr8
    public final int computeSerializedSize() {
        switch (this.a) {
            case 0:
                long[] jArr = (long[]) this.b;
                int i = 0;
                if (jArr == null || jArr.length <= 0) {
                    return 0;
                }
                int iK = 0;
                while (true) {
                    long[] jArr2 = (long[]) this.b;
                    if (i >= jArr2.length) {
                        return iK + jArr2.length;
                    }
                    iK += o13.k(jArr2[i]);
                    i++;
                }
                break;
            case 1:
                int[] iArr = (int[]) this.b;
                int i2 = 0;
                if (iArr == null || iArr.length <= 0) {
                    return 0;
                }
                int iG = 0;
                while (true) {
                    int[] iArr2 = (int[]) this.b;
                    if (i2 >= iArr2.length) {
                        return iG + iArr2.length;
                    }
                    iG += o13.g(iArr2[i2]);
                    i2++;
                }
                break;
            case 2:
                ht5[] ht5VarArr = (ht5[]) this.b;
                int i3 = 0;
                if (ht5VarArr == null || ht5VarArr.length <= 0) {
                    return 0;
                }
                int i4 = 0;
                while (true) {
                    ht5[] ht5VarArr2 = (ht5[]) this.b;
                    if (i3 >= ht5VarArr2.length) {
                        return i4;
                    }
                    ht5 ht5Var = ht5VarArr2[i3];
                    if (ht5Var != null) {
                        i4 = o13.i(1, ht5Var) + i4;
                    }
                    i3++;
                }
                break;
            default:
                if (((String) this.b).equals("")) {
                    return 0;
                }
                return o13.l(1, (String) this.b);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Type inference failed for: r4v13, types: [int[], java.io.Serializable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v14, types: [ht5[], java.io.Serializable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.io.Serializable, java.lang.Object, long[]] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.io.Serializable, java.lang.Object, long[]] */
    /* JADX WARN: Type inference failed for: r5v1, types: [int[], java.io.Serializable, java.lang.Object] */
    @Override // defpackage.gr8
    public final gr8 mergeFrom(n13 n13Var) throws InvalidProtocolBufferNanoException {
        switch (this.a) {
            case 0:
                while (true) {
                    int iS = n13Var.s();
                    if (iS == 0) {
                        break;
                    } else if (iS == 8) {
                        int iZ = iu7.z(n13Var, 8);
                        long[] jArr = (long[]) this.b;
                        int length = jArr == null ? 0 : jArr.length;
                        int i = iZ + length;
                        ?? r4 = new long[i];
                        if (length != 0) {
                            System.arraycopy(jArr, 0, r4, 0, length);
                        }
                        while (length < i - 1) {
                            r4[length] = n13Var.q();
                            n13Var.s();
                            length++;
                        }
                        r4[length] = n13Var.q();
                        this.b = r4;
                    } else if (iS == 10) {
                        int iE = n13Var.e(n13Var.p());
                        int iC = n13Var.c();
                        int i2 = 0;
                        while (n13Var.b() > 0) {
                            n13Var.q();
                            i2++;
                        }
                        n13Var.t(iC);
                        long[] jArr2 = (long[]) this.b;
                        int length2 = jArr2 == null ? 0 : jArr2.length;
                        int i3 = i2 + length2;
                        ?? r5 = new long[i3];
                        if (length2 != 0) {
                            System.arraycopy(jArr2, 0, r5, 0, length2);
                        }
                        while (length2 < i3) {
                            r5[length2] = n13Var.q();
                            length2++;
                        }
                        this.b = r5;
                        n13Var.d(iE);
                    } else if (!n13Var.u(iS)) {
                        break;
                    }
                }
            case 1:
                while (true) {
                    int iS2 = n13Var.s();
                    if (iS2 == 0) {
                        break;
                    } else if (iS2 == 8) {
                        int iZ2 = iu7.z(n13Var, 8);
                        int[] iArr = (int[]) this.b;
                        int length3 = iArr == null ? 0 : iArr.length;
                        int i4 = iZ2 + length3;
                        ?? r42 = new int[i4];
                        if (length3 != 0) {
                            System.arraycopy(iArr, 0, r42, 0, length3);
                        }
                        while (length3 < i4 - 1) {
                            r42[length3] = n13Var.p();
                            n13Var.s();
                            length3++;
                        }
                        r42[length3] = n13Var.p();
                        this.b = r42;
                    } else if (iS2 == 10) {
                        int iE2 = n13Var.e(n13Var.p());
                        int iC2 = n13Var.c();
                        int i5 = 0;
                        while (n13Var.b() > 0) {
                            n13Var.p();
                            i5++;
                        }
                        n13Var.t(iC2);
                        int[] iArr2 = (int[]) this.b;
                        int length4 = iArr2 == null ? 0 : iArr2.length;
                        int i6 = i5 + length4;
                        ?? r52 = new int[i6];
                        if (length4 != 0) {
                            System.arraycopy(iArr2, 0, r52, 0, length4);
                        }
                        while (length4 < i6) {
                            r52[length4] = n13Var.p();
                            length4++;
                        }
                        this.b = r52;
                        n13Var.d(iE2);
                    } else if (!n13Var.u(iS2)) {
                        break;
                    }
                }
            case 2:
                while (true) {
                    int iS3 = n13Var.s();
                    if (iS3 == 0) {
                        break;
                    } else if (iS3 == 10) {
                        int iZ3 = iu7.z(n13Var, 10);
                        ht5[] ht5VarArr = (ht5[]) this.b;
                        int length5 = ht5VarArr == null ? 0 : ht5VarArr.length;
                        int i7 = iZ3 + length5;
                        ?? r43 = new ht5[i7];
                        if (length5 != 0) {
                            System.arraycopy(ht5VarArr, 0, r43, 0, length5);
                        }
                        while (length5 < i7 - 1) {
                            ht5 ht5Var = new ht5();
                            r43[length5] = ht5Var;
                            n13Var.j(ht5Var);
                            n13Var.s();
                            length5++;
                        }
                        ht5 ht5Var2 = new ht5();
                        r43[length5] = ht5Var2;
                        n13Var.j(ht5Var2);
                        this.b = r43;
                    } else if (!n13Var.u(iS3)) {
                        break;
                    }
                }
            default:
                while (true) {
                    int iS4 = n13Var.s();
                    if (iS4 == 0) {
                        break;
                    } else if (iS4 == 10) {
                        this.b = n13Var.r();
                    } else if (!n13Var.u(iS4)) {
                        break;
                    }
                }
        }
        return this;
    }

    @Override // defpackage.gr8
    public final void writeTo(o13 o13Var) throws CodedOutputByteBufferNano$OutOfSpaceException {
        switch (this.a) {
            case 0:
                long[] jArr = (long[]) this.b;
                if (jArr != null && jArr.length > 0) {
                    int i = 0;
                    while (true) {
                        long[] jArr2 = (long[]) this.b;
                        if (i >= jArr2.length) {
                            break;
                        } else {
                            o13Var.x(1, jArr2[i]);
                            i++;
                        }
                    }
                }
                break;
            case 1:
                int[] iArr = (int[]) this.b;
                if (iArr != null && iArr.length > 0) {
                    int i2 = 0;
                    while (true) {
                        int[] iArr2 = (int[]) this.b;
                        if (i2 >= iArr2.length) {
                            break;
                        } else {
                            o13Var.w(1, iArr2[i2]);
                            i2++;
                        }
                    }
                }
                break;
            case 2:
                ht5[] ht5VarArr = (ht5[]) this.b;
                if (ht5VarArr != null && ht5VarArr.length > 0) {
                    int i3 = 0;
                    while (true) {
                        ht5[] ht5VarArr2 = (ht5[]) this.b;
                        if (i3 >= ht5VarArr2.length) {
                            break;
                        } else {
                            ht5 ht5Var = ht5VarArr2[i3];
                            if (ht5Var != null) {
                                o13Var.y(1, ht5Var);
                            }
                            i3++;
                        }
                    }
                }
                break;
            default:
                if (!((String) this.b).equals("")) {
                    o13Var.E(1, (String) this.b);
                    break;
                }
                break;
        }
    }
}
