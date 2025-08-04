package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.media3.common.ParserException;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class mse implements e75 {
    public ni5 A0;
    public i75 B0;
    public int C0;
    public boolean D0;
    public boolean E0;
    public boolean F0;
    public rse G0;
    public int H0;
    public int I0;
    public final SparseIntArray X;
    public final cc4 Y;
    public final s1e Z;
    public final int a;
    public final int b;
    public final List c;
    public final ija o;
    public final SparseArray w0;
    public final SparseBooleanArray x0;
    public final SparseBooleanArray y0;
    public final kse z0;

    public mse(int i, int i2, s1e s1eVar, cke ckeVar, cc4 cc4Var) {
        this.Y = cc4Var;
        this.a = i;
        this.b = i2;
        this.Z = s1eVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(ckeVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(ckeVar);
        }
        this.o = new ija(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.x0 = sparseBooleanArray;
        this.y0 = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.w0 = sparseArray;
        this.X = new SparseIntArray();
        this.z0 = new kse(1);
        this.B0 = i75.v;
        this.I0 = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (rse) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new mtc(new v4b(this)));
        this.G0 = null;
    }

    @Override // defpackage.e75
    public final void S(i75 i75Var) {
        if ((this.b & 1) == 0) {
            i75Var = new it4(i75Var, this.Z);
        }
        this.B0 = i75Var;
    }

    @Override // defpackage.e75
    public final void d(long j, long j2) {
        ni5 ni5Var;
        long j3;
        oyb.k(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            cke ckeVar = (cke) list.get(i);
            synchronized (ckeVar) {
                j3 = ckeVar.b;
            }
            boolean z = j3 == -9223372036854775807L;
            if (!z) {
                long jD = ckeVar.d();
                z = (jD == -9223372036854775807L || jD == 0 || jD == j2) ? false : true;
            }
            if (z) {
                ckeVar.f(j2);
            }
        }
        if (j2 != 0 && (ni5Var = this.A0) != null) {
            ni5Var.e(j2);
        }
        this.o.D(0);
        this.X.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.w0;
            if (i2 >= sparseArray.size()) {
                this.H0 = 0;
                return;
            } else {
                ((rse) sparseArray.valueAt(i2)).a();
                i2++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    @Override // defpackage.e75
    public final int g(g75 g75Var, le4 le4Var) throws ParserException, EOFException, InterruptedIOException {
        ?? r2;
        int i;
        long j;
        int i2;
        int i3;
        int i4;
        long j2 = ((r74) g75Var).c;
        int i5 = this.a;
        byte b = i5 == 2;
        if (this.D0) {
            long j3 = -9223372036854775807L;
            kse kseVar = this.z0;
            if (j2 != -1 && b != true && !kseVar.b) {
                int i6 = this.I0;
                if (i6 <= 0) {
                    kseVar.b((r74) g75Var);
                    return 0;
                }
                boolean z = kseVar.d;
                ija ijaVar = (ija) kseVar.i;
                int i7 = kseVar.a;
                if (!z) {
                    r74 r74Var = (r74) g75Var;
                    long j4 = r74Var.c;
                    int iMin = (int) Math.min(i7, j4);
                    long j5 = j4 - iMin;
                    if (r74Var.o == j5) {
                        ijaVar.D(iMin);
                        r74Var.Y = 0;
                        r74Var.r(ijaVar.a, 0, iMin, false);
                        int i8 = ijaVar.b;
                        int i9 = ijaVar.c;
                        int i10 = i9 - 188;
                        while (true) {
                            if (i10 < i8) {
                                break;
                            }
                            byte[] bArr = ijaVar.a;
                            int i11 = -4;
                            int i12 = 0;
                            while (true) {
                                if (i11 > 4) {
                                    break;
                                }
                                int i13 = (i11 * 188) + i10;
                                if (i13 < i8 || i13 >= i9 || bArr[i13] != 71) {
                                    i12 = 0;
                                } else {
                                    i12++;
                                    if (i12 == 5) {
                                        long jE = xie.E(ijaVar, i10, i6);
                                        if (jE != -9223372036854775807L) {
                                            j3 = jE;
                                            break;
                                        }
                                    }
                                }
                                i11++;
                            }
                            i10--;
                        }
                        kseVar.f = j3;
                        kseVar.d = true;
                        return 0;
                    }
                    le4Var.a = j5;
                } else {
                    if (kseVar.f == -9223372036854775807L) {
                        kseVar.b((r74) g75Var);
                        return 0;
                    }
                    if (kseVar.c) {
                        long j6 = kseVar.e;
                        if (j6 == -9223372036854775807L) {
                            kseVar.b((r74) g75Var);
                            return 0;
                        }
                        cke ckeVar = (cke) kseVar.h;
                        kseVar.g = ckeVar.c(kseVar.f) - ckeVar.b(j6);
                        kseVar.b((r74) g75Var);
                        return 0;
                    }
                    r74 r74Var2 = (r74) g75Var;
                    int iMin2 = (int) Math.min(i7, r74Var2.c);
                    long j7 = 0;
                    if (r74Var2.o == j7) {
                        ijaVar.D(iMin2);
                        r74Var2.Y = 0;
                        r74Var2.r(ijaVar.a, 0, iMin2, false);
                        int i14 = ijaVar.b;
                        int i15 = ijaVar.c;
                        while (true) {
                            if (i14 >= i15) {
                                break;
                            }
                            if (ijaVar.a[i14] == 71) {
                                long jE2 = xie.E(ijaVar, i14, i6);
                                if (jE2 != -9223372036854775807L) {
                                    j3 = jE2;
                                    break;
                                }
                            }
                            i14++;
                        }
                        kseVar.e = j3;
                        kseVar.c = true;
                        return 0;
                    }
                    le4Var.a = j7;
                }
                return 1;
            }
            if (this.E0) {
                i = i5;
                j = j2;
            } else {
                this.E0 = true;
                long j8 = kseVar.g;
                if (j8 != -9223372036854775807L) {
                    i = i5;
                    j = j2;
                    ni5 ni5Var = new ni5(new om3(), new jse(this.I0, (cke) kseVar.h), j8, j8 + 1, 0L, j2, 188L, 940);
                    this.A0 = ni5Var;
                    this.B0.M((el0) ni5Var.c);
                } else {
                    i = i5;
                    j = j2;
                    this.B0.M(new wc0(j8));
                }
            }
            if (this.F0) {
                this.F0 = false;
                d(0L, 0L);
                if (((r74) g75Var).o != 0) {
                    le4Var.a = 0L;
                    return 1;
                }
            }
            r2 = 1;
            r2 = 1;
            ni5 ni5Var2 = this.A0;
            if (ni5Var2 != null && ((fl0) ni5Var2.e) != null) {
                return ni5Var2.b((r74) g75Var, le4Var);
            }
        } else {
            r2 = 1;
            i = i5;
            j = j2;
        }
        ija ijaVar2 = this.o;
        byte[] bArr2 = ijaVar2.a;
        if (9400 - ijaVar2.b < 188) {
            int iA = ijaVar2.a();
            if (iA > 0) {
                System.arraycopy(bArr2, ijaVar2.b, bArr2, 0, iA);
            }
            ijaVar2.E(iA, bArr2);
        }
        while (true) {
            int iA2 = ijaVar2.a();
            SparseArray sparseArray = this.w0;
            if (iA2 >= 188) {
                int i16 = ijaVar2.b;
                int i17 = ijaVar2.c;
                byte[] bArr3 = ijaVar2.a;
                int i18 = i16;
                while (i18 < i17 && bArr3[i18] != 71) {
                    i18++;
                }
                ijaVar2.G(i18);
                int i19 = i18 + 188;
                if (i19 > i17) {
                    int i20 = (i18 - i16) + this.H0;
                    this.H0 = i20;
                    i2 = i;
                    i3 = 2;
                    if (i2 == 2 && i20 > 376) {
                        throw ParserException.a(null, "Cannot find sync byte. Most likely not a Transport Stream.");
                    }
                    i4 = 0;
                } else {
                    i2 = i;
                    i3 = 2;
                    i4 = 0;
                    this.H0 = 0;
                }
                int i21 = ijaVar2.c;
                if (i19 > i21) {
                    return i4;
                }
                int iG = ijaVar2.g();
                if ((8388608 & iG) != 0) {
                    ijaVar2.G(i19);
                    return i4;
                }
                int i22 = (4194304 & iG) != 0 ? r2 : 0;
                int i23 = (2096896 & iG) >> 8;
                boolean z2 = (iG & 32) != 0 ? r2 : false;
                rse rseVar = (iG & 16) != 0 ? (rse) sparseArray.get(i23) : null;
                if (rseVar == null) {
                    ijaVar2.G(i19);
                    return 0;
                }
                if (i2 != i3) {
                    int i24 = iG & 15;
                    SparseIntArray sparseIntArray = this.X;
                    int i25 = sparseIntArray.get(i23, i24 - 1);
                    sparseIntArray.put(i23, i24);
                    if (i25 == i24) {
                        ijaVar2.G(i19);
                        return 0;
                    }
                    if (i24 != ((i25 + r2) & 15)) {
                        rseVar.a();
                    }
                }
                if (z2) {
                    int iU = ijaVar2.u();
                    i22 |= (ijaVar2.u() & 64) != 0 ? i3 : 0;
                    ijaVar2.H(iU - r2);
                }
                boolean z3 = this.D0;
                if (i2 == i3 || z3 || !this.y0.get(i23, false)) {
                    ijaVar2.F(i19);
                    rseVar.b(i22, ijaVar2);
                    ijaVar2.F(i21);
                }
                if (i2 != i3 && !z3 && this.D0 && j != -1) {
                    this.F0 = r2;
                }
                ijaVar2.G(i19);
                return 0;
            }
            int i26 = ijaVar2.c;
            int i27 = ((r74) g75Var).read(bArr2, i26, 9400 - i26);
            if (i27 == -1) {
                for (int i28 = 0; i28 < sparseArray.size(); i28++) {
                    rse rseVar2 = (rse) sparseArray.valueAt(i28);
                    if (rseVar2 instanceof yna) {
                        yna ynaVar = (yna) rseVar2;
                        if (ynaVar.c == 3 && ynaVar.j == -1 && (b == false || !(ynaVar.a instanceof gd6))) {
                            ynaVar.b(r2, new ija());
                        }
                    }
                }
                return -1;
            }
            ijaVar2.F(i26 + i27);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        r0 = r0 + 1;
     */
    @Override // defpackage.e75
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean n(defpackage.g75 r6) {
        /*
            r5 = this;
            ija r5 = r5.o
            byte[] r5 = r5.a
            r0 = r6
            r74 r0 = (defpackage.r74) r0
            r1 = 0
            r2 = 940(0x3ac, float:1.317E-42)
            r0.r(r5, r1, r2, r1)
            r0 = r1
        Le:
            r2 = 188(0xbc, float:2.63E-43)
            if (r0 >= r2) goto L2c
            r2 = r1
        L13:
            r3 = 5
            if (r2 >= r3) goto L25
            int r3 = r2 * 188
            int r3 = r3 + r0
            r3 = r5[r3]
            r4 = 71
            if (r3 == r4) goto L22
            int r0 = r0 + 1
            goto Le
        L22:
            int r2 = r2 + 1
            goto L13
        L25:
            r74 r6 = (defpackage.r74) r6
            r6.z(r0)
            r5 = 1
            return r5
        L2c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mse.n(g75):boolean");
    }

    @Override // defpackage.e75
    public final void release() {
    }
}
