package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class lse implements d75 {
    public final int a;
    public final List b;
    public final yze c;
    public final SparseIntArray d;
    public final cc4 e;
    public final SparseArray f;
    public final SparseBooleanArray g;
    public final SparseBooleanArray h;
    public final kse i;
    public mi5 j;
    public h75 k;
    public int l;
    public boolean m;
    public boolean n;
    public boolean o;
    public qse p;
    public int q;
    public int r;

    public lse() {
        int i = 0;
        bke bkeVar = new bke(0L);
        po5 po5Var = ws6.b;
        this(1, bkeVar, new cc4(e8c.X, i, i));
    }

    @Override // defpackage.d75
    public final void d(long j, long j2) {
        mi5 mi5Var;
        long j3;
        swb.h(this.a != 2);
        List list = this.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            bke bkeVar = (bke) list.get(i);
            synchronized (bkeVar) {
                j3 = bkeVar.b;
            }
            boolean z = j3 == -9223372036854775807L;
            if (!z) {
                long jC = bkeVar.c();
                z = (jC == -9223372036854775807L || jC == 0 || jC == j2) ? false : true;
            }
            if (z) {
                bkeVar.d(j2);
            }
        }
        if (j2 != 0 && (mi5Var = this.j) != null) {
            mi5Var.e(j2);
        }
        this.c.E(0);
        this.d.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.f;
            if (i2 >= sparseArray.size()) {
                this.q = 0;
                return;
            } else {
                ((qse) sparseArray.valueAt(i2)).a();
                i2++;
            }
        }
    }

    @Override // defpackage.d75
    public final void g(h75 h75Var) {
        this.k = h75Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // defpackage.d75
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean h(defpackage.f75 r6) {
        /*
            r5 = this;
            yze r5 = r5.c
            byte[] r5 = r5.a
            q74 r6 = (defpackage.q74) r6
            r0 = 0
            r1 = 940(0x3ac, float:1.317E-42)
            r6.r(r5, r0, r1, r0)
            r1 = r0
        Ld:
            r2 = 188(0xbc, float:2.63E-43)
            if (r1 >= r2) goto L29
            r2 = r0
        L12:
            r3 = 5
            if (r2 >= r3) goto L24
            int r3 = r2 * 188
            int r3 = r3 + r1
            r3 = r5[r3]
            r4 = 71
            if (r3 == r4) goto L21
            int r1 = r1 + 1
            goto Ld
        L21:
            int r2 = r2 + 1
            goto L12
        L24:
            r6.z(r1)
            r5 = 1
            return r5
        L29:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lse.h(f75):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v24 */
    @Override // defpackage.d75
    public final int i(f75 f75Var, le4 le4Var) throws ParserException, EOFException, InterruptedIOException {
        ?? r3;
        int i;
        ?? r2;
        long j;
        int i2;
        boolean z;
        long jH;
        long j2;
        long j3 = ((q74) f75Var).c;
        boolean z2 = this.m;
        int i3 = this.a;
        if (z2) {
            kse kseVar = this.i;
            if (j3 != -1 && i3 != 2 && !kseVar.b) {
                int i4 = this.r;
                if (i4 <= 0) {
                    kseVar.a((q74) f75Var);
                    return 0;
                }
                boolean z3 = kseVar.d;
                yze yzeVar = (yze) kseVar.i;
                int i5 = kseVar.a;
                if (!z3) {
                    q74 q74Var = (q74) f75Var;
                    long j4 = q74Var.c;
                    int iMin = (int) Math.min(i5, j4);
                    long j5 = j4 - iMin;
                    if (q74Var.o == j5) {
                        yzeVar.E(iMin);
                        q74Var.Y = 0;
                        q74Var.r(yzeVar.a, 0, iMin, false);
                        int i6 = yzeVar.b;
                        int i7 = yzeVar.c;
                        int i8 = i7 - 188;
                        while (true) {
                            if (i8 < i6) {
                                j2 = -9223372036854775807L;
                                break;
                            }
                            byte[] bArr = yzeVar.a;
                            int i9 = -4;
                            int i10 = 0;
                            while (true) {
                                if (i9 > 4) {
                                    break;
                                }
                                int i11 = (i9 * 188) + i8;
                                if (i11 < i6 || i11 >= i7 || bArr[i11] != 71) {
                                    i10 = 0;
                                } else {
                                    i10++;
                                    if (i10 == 5) {
                                        long jH2 = urd.H(yzeVar, i8, i4);
                                        if (jH2 != -9223372036854775807L) {
                                            j2 = jH2;
                                            break;
                                        }
                                    }
                                }
                                i9++;
                            }
                            i8--;
                        }
                        kseVar.f = j2;
                        kseVar.d = true;
                        return 0;
                    }
                    le4Var.a = j5;
                } else {
                    if (kseVar.f == -9223372036854775807L) {
                        kseVar.a((q74) f75Var);
                        return 0;
                    }
                    if (kseVar.c) {
                        long j6 = kseVar.e;
                        if (j6 == -9223372036854775807L) {
                            kseVar.a((q74) f75Var);
                            return 0;
                        }
                        bke bkeVar = (bke) kseVar.h;
                        long jB = bkeVar.b(kseVar.f) - bkeVar.b(j6);
                        kseVar.g = jB;
                        if (jB < 0) {
                            kseVar.g = -9223372036854775807L;
                        }
                        kseVar.a((q74) f75Var);
                        return 0;
                    }
                    q74 q74Var2 = (q74) f75Var;
                    int iMin2 = (int) Math.min(i5, q74Var2.c);
                    long j7 = 0;
                    if (q74Var2.o == j7) {
                        yzeVar.E(iMin2);
                        q74Var2.Y = 0;
                        q74Var2.r(yzeVar.a, 0, iMin2, false);
                        int i12 = yzeVar.b;
                        int i13 = yzeVar.c;
                        while (true) {
                            if (i12 >= i13) {
                                jH = -9223372036854775807L;
                                break;
                            }
                            if (yzeVar.a[i12] == 71) {
                                jH = urd.H(yzeVar, i12, i4);
                                if (jH != -9223372036854775807L) {
                                    break;
                                }
                            }
                            i12++;
                        }
                        kseVar.e = jH;
                        kseVar.c = true;
                        return 0;
                    }
                    le4Var.a = j7;
                }
                return 1;
            }
            if (this.n) {
                i = i3;
                j = j3;
            } else {
                this.n = true;
                long j8 = kseVar.g;
                if (j8 != -9223372036854775807L) {
                    int i14 = this.r;
                    zl3 zl3Var = new zl3();
                    bke bkeVar2 = (bke) kseVar.h;
                    wx wxVar = new wx();
                    wxVar.a = i14;
                    wxVar.c = bkeVar2;
                    wxVar.b = 112800;
                    wxVar.o = new yze(3, false);
                    i = i3;
                    j = j3;
                    mi5 mi5Var = new mi5(zl3Var, wxVar, j8, j8 + 1, 0L, j3, 188L, 940);
                    this.j = mi5Var;
                    this.k.K((dl0) mi5Var.c);
                } else {
                    i = i3;
                    j = j3;
                    this.k.K(new si5(j8));
                }
            }
            if (this.o) {
                z = false;
                this.o = false;
                d(0L, 0L);
                if (((q74) f75Var).o != 0) {
                    le4Var.a = 0L;
                    return 1;
                }
            } else {
                z = false;
            }
            r3 = 1;
            r3 = 1;
            mi5 mi5Var2 = this.j;
            r2 = z;
            if (mi5Var2 != null) {
                r2 = z;
                if (((fl0) mi5Var2.e) != null) {
                    return mi5Var2.a((q74) f75Var, le4Var);
                }
            }
        } else {
            r3 = 1;
            i = i3;
            r2 = 0;
            j = j3;
        }
        yze yzeVar2 = this.c;
        byte[] bArr2 = yzeVar2.a;
        if (9400 - yzeVar2.b < 188) {
            int iC = yzeVar2.c();
            if (iC > 0) {
                System.arraycopy(bArr2, yzeVar2.b, bArr2, r2, iC);
            }
            yzeVar2.F(iC, bArr2);
        }
        while (yzeVar2.c() < 188) {
            int i15 = yzeVar2.c;
            int i16 = ((q74) f75Var).read(bArr2, i15, 9400 - i15);
            if (i16 == -1) {
                return -1;
            }
            yzeVar2.G(i15 + i16);
        }
        int i17 = yzeVar2.b;
        int i18 = yzeVar2.c;
        byte[] bArr3 = yzeVar2.a;
        int i19 = i17;
        while (i19 < i18 && bArr3[i19] != 71) {
            i19++;
        }
        yzeVar2.H(i19);
        int i20 = i19 + 188;
        if (i20 > i18) {
            int i21 = (i19 - i17) + this.q;
            this.q = i21;
            i2 = i;
            if (i2 == 2 && i21 > 376) {
                throw ParserException.a(null, "Cannot find sync byte. Most likely not a Transport Stream.");
            }
        } else {
            i2 = i;
            this.q = r2;
        }
        int i22 = yzeVar2.c;
        if (i20 > i22) {
            return r2;
        }
        int iH = yzeVar2.h();
        if ((8388608 & iH) != 0) {
            yzeVar2.H(i20);
            return r2;
        }
        int i23 = (4194304 & iH) != 0 ? r3 : r2;
        int i24 = (2096896 & iH) >> 8;
        boolean z4 = (iH & 32) != 0 ? r3 : r2;
        qse qseVar = (iH & 16) != 0 ? (qse) this.f.get(i24) : null;
        if (qseVar == null) {
            yzeVar2.H(i20);
            return r2;
        }
        if (i2 != 2) {
            int i25 = iH & 15;
            SparseIntArray sparseIntArray = this.d;
            int i26 = sparseIntArray.get(i24, i25 - 1);
            sparseIntArray.put(i24, i25);
            if (i26 == i25) {
                yzeVar2.H(i20);
                return r2;
            }
            if (i25 != ((i26 + r3) & 15)) {
                qseVar.a();
            }
        }
        if (z4) {
            int iV = yzeVar2.v();
            i23 |= (yzeVar2.v() & 64) != 0 ? 2 : r2;
            yzeVar2.I(iV - r3);
        }
        boolean z5 = this.m;
        if (i2 == 2 || z5 || !this.h.get(i24, r2)) {
            yzeVar2.G(i20);
            qseVar.c(i23, yzeVar2);
            yzeVar2.G(i22);
        }
        if (i2 != 2 && !z5 && this.m && j != -1) {
            this.o = r3;
        }
        yzeVar2.H(i20);
        return r2;
    }

    @Override // defpackage.d75
    public final void release() {
    }

    public lse(int i, bke bkeVar, cc4 cc4Var) {
        this.e = cc4Var;
        this.a = i;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(bkeVar);
        } else {
            this.b = Collections.singletonList(bkeVar);
        }
        this.c = new yze(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.g = sparseBooleanArray;
        this.h = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.f = sparseArray;
        this.d = new SparseIntArray();
        this.i = new kse(0);
        this.k = h75.u;
        this.r = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i2 = 0; i2 < size; i2++) {
            sparseArray.put(sparseArray2.keyAt(i2), (qse) sparseArray2.valueAt(i2));
        }
        sparseArray.put(0, new ltc(new d4b(this)));
        this.p = null;
    }
}
