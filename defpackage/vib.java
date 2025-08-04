package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* loaded from: classes.dex */
public final class vib implements e75 {
    public boolean X;
    public boolean Y;
    public boolean Z;
    public long w0;
    public ni5 x0;
    public i75 y0;
    public boolean z0;
    public final cke a = new cke(0);
    public final ija c = new ija(4096);
    public final SparseArray b = new SparseArray();
    public final rib o = new rib(1);

    @Override // defpackage.e75
    public final void S(i75 i75Var) {
        this.y0 = i75Var;
    }

    @Override // defpackage.e75
    public final void d(long j, long j2) {
        long j3;
        cke ckeVar = this.a;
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
        ni5 ni5Var = this.x0;
        if (ni5Var != null) {
            ni5Var.e(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            tib tibVar = (tib) sparseArray.valueAt(i);
            tibVar.f = false;
            tibVar.a.a();
            i++;
        }
    }

    @Override // defpackage.e75
    public final int g(g75 g75Var, le4 le4Var) throws EOFException, InterruptedIOException {
        int i;
        long j;
        ija ijaVar;
        ys4 gd6Var;
        long jE;
        long jE2;
        oyb.l(this.y0);
        long j2 = ((r74) g75Var).c;
        int i2 = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
        int i3 = 1;
        rib ribVar = this.o;
        if (i2 != 0 && !ribVar.a) {
            boolean z = ribVar.c;
            ija ijaVar2 = (ija) ribVar.h;
            if (!z) {
                r74 r74Var = (r74) g75Var;
                long j3 = r74Var.c;
                int iMin = (int) Math.min(20000L, j3);
                long j4 = j3 - iMin;
                if (r74Var.o != j4) {
                    le4Var.a = j4;
                } else {
                    ijaVar2.D(iMin);
                    r74Var.Y = 0;
                    r74Var.r(ijaVar2.a, 0, iMin, false);
                    int i4 = ijaVar2.b;
                    int i5 = ijaVar2.c - 4;
                    while (true) {
                        if (i5 < i4) {
                            jE2 = -9223372036854775807L;
                            break;
                        }
                        if (rib.d(i5, ijaVar2.a) == 442) {
                            ijaVar2.G(i5 + 4);
                            jE2 = rib.e(ijaVar2);
                            if (jE2 != -9223372036854775807L) {
                                break;
                            }
                        }
                        i5--;
                    }
                    ribVar.e = jE2;
                    ribVar.c = true;
                    i3 = 0;
                }
            } else {
                if (ribVar.e == -9223372036854775807L) {
                    ribVar.b((r74) g75Var);
                    return 0;
                }
                if (ribVar.b) {
                    long j5 = ribVar.d;
                    if (j5 == -9223372036854775807L) {
                        ribVar.b((r74) g75Var);
                        return 0;
                    }
                    cke ckeVar = (cke) ribVar.g;
                    ribVar.f = ckeVar.c(ribVar.e) - ckeVar.b(j5);
                    ribVar.b((r74) g75Var);
                    return 0;
                }
                r74 r74Var2 = (r74) g75Var;
                int iMin2 = (int) Math.min(20000L, r74Var2.c);
                long j6 = 0;
                if (r74Var2.o != j6) {
                    le4Var.a = j6;
                } else {
                    ijaVar2.D(iMin2);
                    r74Var2.Y = 0;
                    r74Var2.r(ijaVar2.a, 0, iMin2, false);
                    int i6 = ijaVar2.b;
                    int i7 = ijaVar2.c;
                    while (true) {
                        if (i6 >= i7 - 3) {
                            jE = -9223372036854775807L;
                            break;
                        }
                        if (rib.d(i6, ijaVar2.a) == 442) {
                            ijaVar2.G(i6 + 4);
                            jE = rib.e(ijaVar2);
                            if (jE != -9223372036854775807L) {
                                break;
                            }
                        }
                        i6++;
                    }
                    ribVar.d = jE;
                    ribVar.b = true;
                    i3 = 0;
                }
            }
            return i3;
        }
        if (this.z0) {
            i = i2;
            j = j2;
        } else {
            this.z0 = true;
            long j7 = ribVar.f;
            if (j7 != -9223372036854775807L) {
                om3 om3Var = new om3();
                cke ckeVar2 = (cke) ribVar.g;
                otf otfVar = new otf();
                otfVar.a = ckeVar2;
                otfVar.b = new ija();
                i = i2;
                j = j2;
                ni5 ni5Var = new ni5(om3Var, otfVar, j7, j7 + 1, 0L, j2, 188L, 1000);
                this.x0 = ni5Var;
                this.y0.M((el0) ni5Var.c);
            } else {
                i = i2;
                j = j2;
                this.y0.M(new wc0(j7));
            }
        }
        ni5 ni5Var2 = this.x0;
        if (ni5Var2 != null && ((fl0) ni5Var2.e) != null) {
            return ni5Var2.b((r74) g75Var, le4Var);
        }
        r74 r74Var3 = (r74) g75Var;
        r74Var3.Y = 0;
        long jS = i != 0 ? j - r74Var3.s() : -1L;
        if (jS != -1 && jS < 4) {
            return -1;
        }
        ija ijaVar3 = this.c;
        if (!r74Var3.r(ijaVar3.a, 0, 4, true)) {
            return -1;
        }
        ijaVar3.G(0);
        int iG = ijaVar3.g();
        if (iG == 441) {
            return -1;
        }
        if (iG == 442) {
            r74Var3.r(ijaVar3.a, 0, 10, false);
            ijaVar3.G(9);
            r74Var3.z((ijaVar3.u() & 7) + 14);
            return 0;
        }
        if (iG == 443) {
            r74Var3.r(ijaVar3.a, 0, 2, false);
            ijaVar3.G(0);
            r74Var3.z(ijaVar3.A() + 6);
            return 0;
        }
        if (((iG & (-256)) >> 8) != 1) {
            r74Var3.z(1);
            return 0;
        }
        int i8 = iG & 255;
        SparseArray sparseArray = this.b;
        tib tibVar = (tib) sparseArray.get(i8);
        if (!this.X) {
            if (tibVar == null) {
                if (i8 == 189) {
                    gd6Var = new u3();
                    this.Y = true;
                    this.w0 = r74Var3.o;
                } else if ((iG & 224) == 192) {
                    gd6Var = new b89(null, 0);
                    this.Y = true;
                    this.w0 = r74Var3.o;
                } else if ((iG & 240) == 224) {
                    gd6Var = new gd6(null);
                    this.Z = true;
                    this.w0 = r74Var3.o;
                } else {
                    gd6Var = null;
                }
                if (gd6Var != null) {
                    gd6Var.k(this.y0, new pse(i8, 256, 1, (byte) 0));
                    tibVar = new tib(gd6Var, this.a);
                    sparseArray.put(i8, tibVar);
                }
            }
            if (r74Var3.o > ((this.Y && this.Z) ? this.w0 + PlaybackStateCompat.ACTION_PLAY_FROM_URI : PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED)) {
                this.X = true;
                this.y0.w();
            }
        }
        r74Var3.r(ijaVar3.a, 0, 2, false);
        ijaVar3.G(0);
        int iA = ijaVar3.A() + 6;
        if (tibVar == null) {
            r74Var3.z(iA);
            return 0;
        }
        ijaVar3.D(iA);
        r74Var3.i(ijaVar3.a, 0, iA, false);
        ijaVar3.G(6);
        wx1 wx1Var = tibVar.c;
        ijaVar3.e(0, wx1Var.b, 3);
        wx1Var.q(0);
        wx1Var.t(8);
        tibVar.d = wx1Var.h();
        tibVar.e = wx1Var.h();
        wx1Var.t(6);
        ijaVar3.e(0, wx1Var.b, wx1Var.i(8));
        wx1Var.q(0);
        tibVar.g = 0L;
        if (tibVar.d) {
            wx1Var.t(4);
            wx1Var.t(1);
            wx1Var.t(1);
            long jI = (wx1Var.i(3) << 30) | (wx1Var.i(15) << 15) | wx1Var.i(15);
            wx1Var.t(1);
            boolean z2 = tibVar.f;
            cke ckeVar3 = tibVar.b;
            if (z2 || !tibVar.e) {
                ijaVar = ijaVar3;
            } else {
                wx1Var.t(4);
                wx1Var.t(1);
                ijaVar = ijaVar3;
                wx1Var.t(1);
                wx1Var.t(1);
                ckeVar3.b((wx1Var.i(3) << 30) | (wx1Var.i(15) << 15) | wx1Var.i(15));
                tibVar.f = true;
            }
            tibVar.g = ckeVar3.b(jI);
        } else {
            ijaVar = ijaVar3;
        }
        long j8 = tibVar.g;
        ys4 ys4Var = tibVar.a;
        ys4Var.h(4, j8);
        ys4Var.f(ijaVar);
        ys4Var.j(false);
        ijaVar.F(ijaVar.a.length);
        return 0;
    }

    @Override // defpackage.e75
    public final boolean n(g75 g75Var) throws EOFException, InterruptedIOException {
        byte[] bArr = new byte[14];
        ((r74) g75Var).r(bArr, 0, 14, false);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        r74 r74Var = (r74) g75Var;
        r74Var.b(bArr[13] & 7, false);
        r74Var.r(bArr, 0, 3, false);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // defpackage.e75
    public final void release() {
    }
}
