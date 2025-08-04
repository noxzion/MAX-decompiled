package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.common.ParserException;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class pi5 implements e75 {
    public ni5 A0;
    public int B0;
    public long C0;
    public i75 X;
    public bpe Y;
    public a39 w0;
    public ti5 x0;
    public int y0;
    public int z0;
    public final byte[] a = new byte[42];
    public final ija b = new ija(0, new byte[32768]);
    public final boolean c = false;
    public final le4 o = new le4();
    public int Z = 0;

    @Override // defpackage.e75
    public final void S(i75 i75Var) {
        this.X = i75Var;
        this.Y = i75Var.mo130B(0, 1);
        i75Var.w();
    }

    @Override // defpackage.e75
    public final void d(long j, long j2) {
        if (j == 0) {
            this.Z = 0;
        } else {
            ni5 ni5Var = this.A0;
            if (ni5Var != null) {
                ni5Var.e(j2);
            }
        }
        this.C0 = j2 != 0 ? -1L : 0L;
        this.B0 = 0;
        this.b.D(0);
    }

    @Override // defpackage.e75
    public final int g(g75 g75Var, le4 le4Var) throws ParserException, EOFException, InterruptedIOException {
        ti5 ti5Var;
        vtc wc0Var;
        long j;
        long j2;
        boolean z;
        long j3;
        boolean zE;
        int i = 2;
        int i2 = 1;
        int i3 = this.Z;
        a39 a39Var = null;
        if (i3 == 0) {
            boolean z2 = !this.c;
            ((r74) g75Var).Y = 0;
            r74 r74Var = (r74) g75Var;
            long jS = r74Var.s();
            a39 a39VarT = new za6(16).T(r74Var, z2 ? null : wo6.C0);
            if (a39VarT != null && a39VarT.a.length != 0) {
                a39Var = a39VarT;
            }
            r74Var.z((int) (r74Var.s() - jS));
            this.w0 = a39Var;
            this.Z = 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (i3 == 1) {
            ((r74) g75Var).r(bArr, 0, bArr.length, false);
            ((r74) g75Var).Y = 0;
            this.Z = 2;
            return 0;
        }
        int i4 = 3;
        if (i3 == 2) {
            ija ijaVar = new ija(4);
            ((r74) g75Var).i(ijaVar.a, 0, 4, false);
            if (ijaVar.w() != 1716281667) {
                throw ParserException.a(null, "Failed to read FLAC stream marker.");
            }
            this.Z = 3;
            return 0;
        }
        if (i3 == 3) {
            ti5 ti5Var2 = this.x0;
            boolean z3 = false;
            while (!z3) {
                ((r74) g75Var).Y = 0;
                byte[] bArr2 = new byte[4];
                wx1 wx1Var = new wx1(bArr2, 4, i, (byte) 0);
                r74 r74Var2 = (r74) g75Var;
                r74Var2.r(bArr2, 0, 4, false);
                boolean zH = wx1Var.h();
                int i5 = wx1Var.i(i);
                int i6 = wx1Var.i(24) + 4;
                if (i5 == 0) {
                    byte[] bArr3 = new byte[38];
                    r74Var2.i(bArr3, 0, 38, false);
                    ti5Var2 = new ti5(bArr3, 4, i2);
                } else {
                    if (ti5Var2 == null) {
                        throw new IllegalArgumentException();
                    }
                    if (i5 == i4) {
                        ija ijaVar2 = new ija(i6);
                        r74Var2.i(ijaVar2.a, 0, i6, false);
                        ti5Var2 = new ti5(ti5Var2.b, ti5Var2.c, ti5Var2.d, ti5Var2.e, ti5Var2.f, ti5Var2.h, ti5Var2.i, ti5Var2.k, mt0.y(ijaVar2), (a39) ti5Var2.m);
                    } else {
                        a39 a39Var2 = (a39) ti5Var2.m;
                        if (i5 == 4) {
                            ija ijaVar3 = new ija(i6);
                            r74Var2.i(ijaVar3.a, 0, i6, false);
                            ijaVar3.H(4);
                            a39 a39VarV = h2g.v(Arrays.asList((String[]) h2g.x(ijaVar3, false, false).b));
                            if (a39Var2 != null) {
                                a39VarV = a39Var2.b(a39VarV);
                            }
                            ti5Var = new ti5(ti5Var2.b, ti5Var2.c, ti5Var2.d, ti5Var2.e, ti5Var2.f, ti5Var2.h, ti5Var2.i, ti5Var2.k, (afc) ti5Var2.l, a39VarV);
                        } else if (i5 == 6) {
                            ija ijaVar4 = new ija(i6);
                            r74Var2.i(ijaVar4.a, 0, i6, false);
                            ijaVar4.H(4);
                            a39 a39Var3 = new a39(ws6.n(oua.a(ijaVar4)));
                            if (a39Var2 != null) {
                                a39Var3 = a39Var2.b(a39Var3);
                            }
                            ti5Var = new ti5(ti5Var2.b, ti5Var2.c, ti5Var2.d, ti5Var2.e, ti5Var2.f, ti5Var2.h, ti5Var2.i, ti5Var2.k, (afc) ti5Var2.l, a39Var3);
                        } else {
                            r74Var2.z(i6);
                        }
                        ti5Var2 = ti5Var;
                    }
                }
                int i7 = oze.a;
                this.x0 = ti5Var2;
                z3 = zH;
                i = 2;
                i2 = 1;
                i4 = 3;
                i = 7;
            }
            this.x0.getClass();
            this.y0 = Math.max(this.x0.d, 6);
            bpe bpeVar = this.Y;
            int i8 = oze.a;
            bpeVar.e(this.x0.e(bArr, this.w0));
            this.Z = 4;
            return 0;
        }
        long j4 = 0;
        if (i3 == 4) {
            ((r74) g75Var).Y = 0;
            ija ijaVar5 = new ija(2);
            r74 r74Var3 = (r74) g75Var;
            r74Var3.r(ijaVar5.a, 0, 2, false);
            int iA = ijaVar5.A();
            if ((iA >> 2) != 16382) {
                r74Var3.Y = 0;
                throw ParserException.a(null, "First frame does not start with sync code.");
            }
            r74Var3.Y = 0;
            this.z0 = iA;
            i75 i75Var = this.X;
            int i9 = oze.a;
            long j5 = r74Var3.o;
            this.x0.getClass();
            ti5 ti5Var3 = this.x0;
            if (((afc) ti5Var3.l) != null) {
                wc0Var = new wc0(ti5Var3, j5, 1);
            } else {
                long j6 = r74Var3.c;
                if (j6 == -1 || ti5Var3.k <= 0) {
                    wc0Var = new wc0(ti5Var3.c());
                } else {
                    int i10 = this.z0;
                    r34 r34Var = new r34(26, ti5Var3);
                    li5 li5Var = new li5(ti5Var3, i10);
                    long jC = ti5Var3.c();
                    int i11 = ti5Var3.d;
                    int i12 = ti5Var3.e;
                    if (i12 > 0) {
                        j = j6;
                        j2 = ((i12 + i11) / 2) + 1;
                    } else {
                        j = j6;
                        int i13 = ti5Var3.c;
                        int i14 = ti5Var3.b;
                        j2 = (((((i14 != i13 || i14 <= 0) ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : i14) * ti5Var3.h) * ti5Var3.i) / 8) + 64;
                    }
                    ni5 ni5Var = new ni5(r34Var, li5Var, jC, ti5Var3.k, j5, j, j2, Math.max(6, i11));
                    this.A0 = ni5Var;
                    wc0Var = (el0) ni5Var.c;
                }
            }
            i75Var.M(wc0Var);
            this.Z = 5;
            return 0;
        }
        if (i3 != 5) {
            throw new IllegalStateException();
        }
        this.Y.getClass();
        this.x0.getClass();
        ni5 ni5Var2 = this.A0;
        if (ni5Var2 != null && ((fl0) ni5Var2.e) != null) {
            return ni5Var2.b((r74) g75Var, le4Var);
        }
        if (this.C0 == -1) {
            ti5 ti5Var4 = this.x0;
            ((r74) g75Var).Y = 0;
            r74 r74Var4 = (r74) g75Var;
            r74Var4.b(1, false);
            byte[] bArr4 = new byte[1];
            r74Var4.r(bArr4, 0, 1, false);
            boolean z4 = (bArr4[0] & 1) == 1;
            r74Var4.b(2, false);
            i = z4 ? 7 : 6;
            ija ijaVar6 = new ija(i);
            byte[] bArr5 = ijaVar6.a;
            int i15 = 0;
            while (i15 < i) {
                int iD = r74Var4.d(i15, bArr5, i - i15);
                if (iD == -1) {
                    break;
                }
                i15 += iD;
            }
            ijaVar6.F(i15);
            r74Var4.Y = 0;
            try {
                long jB = ijaVar6.B();
                if (!z4) {
                    jB *= ti5Var4.c;
                }
                j4 = jB;
            } catch (NumberFormatException unused) {
                i2 = 0;
            }
            if (i2 == 0) {
                throw ParserException.a(null, null);
            }
            this.C0 = j4;
            return 0;
        }
        ija ijaVar7 = this.b;
        int i16 = ijaVar7.c;
        if (i16 < 32768) {
            int i17 = ((r74) g75Var).read(ijaVar7.a, i16, 32768 - i16);
            z = i17 == -1;
            if (!z) {
                ijaVar7.F(i16 + i17);
            } else if (ijaVar7.a() == 0) {
                long j7 = this.C0 * 1000000;
                ti5 ti5Var5 = this.x0;
                int i18 = oze.a;
                this.Y.a(j7 / ti5Var5.f, 1, this.B0, 0, null);
                return -1;
            }
        } else {
            z = false;
        }
        int i19 = ijaVar7.b;
        int i20 = this.B0;
        int i21 = this.y0;
        if (i20 < i21) {
            ijaVar7.H(Math.min(i21 - i20, ijaVar7.a()));
        }
        this.x0.getClass();
        int i22 = ijaVar7.b;
        while (true) {
            int i23 = ijaVar7.c - 16;
            le4 le4Var2 = this.o;
            if (i22 <= i23) {
                ijaVar7.G(i22);
                if (ct0.e(ijaVar7, this.x0, this.z0, le4Var2)) {
                    ijaVar7.G(i22);
                    j3 = le4Var2.a;
                    break;
                }
                i22++;
            } else {
                if (z) {
                    while (true) {
                        int i24 = ijaVar7.c;
                        if (i22 > i24 - this.y0) {
                            ijaVar7.G(i24);
                            break;
                        }
                        ijaVar7.G(i22);
                        try {
                            zE = ct0.e(ijaVar7, this.x0, this.z0, le4Var2);
                        } catch (IndexOutOfBoundsException unused2) {
                            zE = false;
                        }
                        if (ijaVar7.b > ijaVar7.c) {
                            zE = false;
                        }
                        if (zE) {
                            ijaVar7.G(i22);
                            j3 = le4Var2.a;
                            break;
                        }
                        i22++;
                    }
                } else {
                    ijaVar7.G(i22);
                }
                j3 = -1;
            }
        }
        int i25 = ijaVar7.b - i19;
        ijaVar7.G(i19);
        this.Y.b(ijaVar7, i25, 0);
        int i26 = i25 + this.B0;
        this.B0 = i26;
        if (j3 != -1) {
            long j8 = this.C0 * 1000000;
            ti5 ti5Var6 = this.x0;
            int i27 = oze.a;
            this.Y.a(j8 / ti5Var6.f, 1, i26, 0, null);
            this.B0 = 0;
            this.C0 = j3;
        }
        if (ijaVar7.a() >= 16) {
            return 0;
        }
        int iA2 = ijaVar7.a();
        byte[] bArr6 = ijaVar7.a;
        System.arraycopy(bArr6, ijaVar7.b, bArr6, 0, iA2);
        ijaVar7.G(0);
        ijaVar7.F(iA2);
        return 0;
    }

    @Override // defpackage.e75
    public final boolean n(g75 g75Var) throws EOFException, InterruptedIOException {
        r74 r74Var = (r74) g75Var;
        a39 a39VarT = new za6(16).T(r74Var, wo6.C0);
        if (a39VarT != null) {
            int length = a39VarT.a.length;
        }
        ija ijaVar = new ija(4);
        r74Var.r(ijaVar.a, 0, 4, false);
        return ijaVar.w() == 1716281667;
    }

    @Override // defpackage.e75
    public final void release() {
    }
}
