package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class oi5 implements d75 {
    public h75 e;
    public ape f;
    public y29 h;
    public ti5 i;
    public int j;
    public int k;
    public mi5 l;
    public int m;
    public long n;
    public final byte[] a = new byte[42];
    public final yze b = new yze(0, new byte[32768]);
    public final boolean c = false;
    public final le4 d = new le4();
    public int g = 0;

    @Override // defpackage.d75
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = 0;
        } else {
            mi5 mi5Var = this.l;
            if (mi5Var != null) {
                mi5Var.e(j2);
            }
        }
        this.n = j2 != 0 ? -1L : 0L;
        this.m = 0;
        this.b.E(0);
    }

    @Override // defpackage.d75
    public final void g(h75 h75Var) {
        this.e = h75Var;
        this.f = h75Var.B(0, 1);
        h75Var.w();
    }

    @Override // defpackage.d75
    public final boolean h(f75 f75Var) throws EOFException, InterruptedIOException {
        q74 q74Var = (q74) f75Var;
        y29 y29VarP = new ea6(16).P(q74Var, vo6.F);
        if (y29VarP != null) {
            int length = y29VarP.a.length;
        }
        byte[] bArr = new byte[4];
        q74Var.r(bArr, 0, 4, false);
        return (((((((long) bArr[0]) & 255) << 24) | ((((long) bArr[1]) & 255) << 16)) | ((((long) bArr[2]) & 255) << 8)) | (255 & ((long) bArr[3]))) == 1716281667;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r1v38 */
    @Override // defpackage.d75
    public final int i(f75 f75Var, le4 le4Var) throws ParserException, EOFException, InterruptedIOException {
        y29 y29Var;
        ti5 ti5Var;
        y29 y29Var2;
        utc si5Var;
        long j;
        long j2;
        boolean z;
        long j3;
        boolean zI;
        int i = 1;
        int i2 = this.g;
        y29 y29Var3 = null;
        if (i2 == 0) {
            boolean z2 = !this.c;
            ((q74) f75Var).Y = 0;
            q74 q74Var = (q74) f75Var;
            long jS = q74Var.s();
            y29 y29VarP = new ea6(16).P(q74Var, z2 ? null : vo6.F);
            if (y29VarP != null && y29VarP.a.length != 0) {
                y29Var3 = y29VarP;
            }
            q74Var.z((int) (q74Var.s() - jS));
            this.h = y29Var3;
            this.g = 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (i2 == 1) {
            ((q74) f75Var).r(bArr, 0, bArr.length, false);
            ((q74) f75Var).Y = 0;
            this.g = 2;
            return 0;
        }
        int i3 = 3;
        if (i2 == 2) {
            ((q74) f75Var).i(new byte[4], 0, 4, false);
            if ((((r4[2] & 255) << 8) | ((r4[0] & 255) << 24) | ((r4[1] & 255) << 16) | (r4[3] & 255)) != 1716281667) {
                throw ParserException.a(null, "Failed to read FLAC stream marker.");
            }
            this.g = 3;
            return 0;
        }
        if (i2 == 3) {
            ?? r1 = 0;
            ti5 ti5Var2 = this.i;
            boolean z3 = false;
            while (!z3) {
                ((q74) f75Var).Y = r1;
                byte[] bArr2 = new byte[4];
                wx1 wx1Var = new wx1(bArr2, 4, i, (byte) r1);
                q74 q74Var2 = (q74) f75Var;
                q74Var2.r(bArr2, r1, 4, r1);
                boolean zH = wx1Var.h();
                int i4 = wx1Var.i(i);
                int i5 = wx1Var.i(24) + 4;
                if (i4 == 0) {
                    byte[] bArr3 = new byte[38];
                    q74Var2.i(bArr3, r1, 38, r1);
                    ti5Var2 = new ti5(bArr3, 4, r1);
                } else {
                    if (ti5Var2 == null) {
                        throw new IllegalArgumentException();
                    }
                    if (i4 == i3) {
                        yze yzeVar = new yze(i5);
                        q74Var2.i(yzeVar.a, r1, i5, r1);
                        ti5Var = new ti5(ti5Var2.b, ti5Var2.c, ti5Var2.d, ti5Var2.e, ti5Var2.f, ti5Var2.h, ti5Var2.i, ti5Var2.k, gt0.G(yzeVar), (y29) ti5Var2.m);
                    } else {
                        y29 y29Var4 = (y29) ti5Var2.m;
                        if (i4 == 4) {
                            yze yzeVar2 = new yze(i5);
                            q74Var2.i(yzeVar2.a, 0, i5, false);
                            yzeVar2.I(4);
                            y29 y29VarZ = r1g.z(Arrays.asList((String[]) r1g.C(yzeVar2, false, false).a));
                            if (y29Var4 == null) {
                                y29Var2 = y29VarZ;
                            } else {
                                if (y29VarZ != null) {
                                    w29[] w29VarArr = y29VarZ.a;
                                    if (w29VarArr.length != 0) {
                                        int i6 = mze.a;
                                        w29[] w29VarArr2 = y29Var4.a;
                                        Object[] objArrCopyOf = Arrays.copyOf(w29VarArr2, w29VarArr2.length + w29VarArr.length);
                                        System.arraycopy(w29VarArr, 0, objArrCopyOf, w29VarArr2.length, w29VarArr.length);
                                        y29Var4 = new y29((w29[]) objArrCopyOf);
                                    }
                                }
                                y29Var2 = y29Var4;
                            }
                            ti5Var = new ti5(ti5Var2.b, ti5Var2.c, ti5Var2.d, ti5Var2.e, ti5Var2.f, ti5Var2.h, ti5Var2.i, ti5Var2.k, (b2b) ti5Var2.l, y29Var2);
                        } else if (i4 == 6) {
                            yze yzeVar3 = new yze(i5);
                            q74Var2.i(yzeVar3.a, 0, i5, false);
                            yzeVar3.I(4);
                            y29 y29Var5 = new y29(ws6.n(nua.a(yzeVar3)));
                            if (y29Var4 == null) {
                                y29Var = y29Var5;
                            } else {
                                w29[] w29VarArr3 = y29Var5.a;
                                if (w29VarArr3.length != 0) {
                                    int i7 = mze.a;
                                    w29[] w29VarArr4 = y29Var4.a;
                                    Object[] objArrCopyOf2 = Arrays.copyOf(w29VarArr4, w29VarArr4.length + w29VarArr3.length);
                                    System.arraycopy(w29VarArr3, 0, objArrCopyOf2, w29VarArr4.length, w29VarArr3.length);
                                    y29Var4 = new y29((w29[]) objArrCopyOf2);
                                }
                                y29Var = y29Var4;
                            }
                            ti5Var = new ti5(ti5Var2.b, ti5Var2.c, ti5Var2.d, ti5Var2.e, ti5Var2.f, ti5Var2.h, ti5Var2.i, ti5Var2.k, (b2b) ti5Var2.l, y29Var);
                        } else {
                            q74Var2.z(i5);
                        }
                    }
                    ti5Var2 = ti5Var;
                }
                int i8 = mze.a;
                this.i = ti5Var2;
                z3 = zH;
                r1 = 0;
                i = 1;
                i3 = 3;
                i = 7;
            }
            this.i.getClass();
            this.j = Math.max(this.i.d, 6);
            ape apeVar = this.f;
            int i9 = mze.a;
            apeVar.d(this.i.d(bArr, this.h));
            this.g = 4;
            return 0;
        }
        long jD = 0;
        if (i2 == 4) {
            ((q74) f75Var).Y = 0;
            byte[] bArr4 = new byte[2];
            q74 q74Var3 = (q74) f75Var;
            q74Var3.r(bArr4, 0, 2, false);
            int i10 = (bArr4[1] & 255) | ((bArr4[0] & 255) << 8);
            if ((i10 >> 2) != 16382) {
                q74Var3.Y = 0;
                throw ParserException.a(null, "First frame does not start with sync code.");
            }
            q74Var3.Y = 0;
            this.k = i10;
            h75 h75Var = this.e;
            int i11 = mze.a;
            long j4 = q74Var3.o;
            this.i.getClass();
            ti5 ti5Var3 = this.i;
            if (((b2b) ti5Var3.l) != null) {
                si5Var = new si5(ti5Var3, j4);
            } else {
                long j5 = q74Var3.c;
                if (j5 == -1 || ti5Var3.k <= 0) {
                    si5Var = new si5(ti5Var3.c());
                } else {
                    int i12 = this.k;
                    r34 r34Var = new r34(25, ti5Var3);
                    jn jnVar = new jn(ti5Var3, i12);
                    long jC = ti5Var3.c();
                    int i13 = ti5Var3.d;
                    int i14 = ti5Var3.e;
                    if (i14 > 0) {
                        j = j5;
                        j2 = ((i14 + i13) / 2) + 1;
                    } else {
                        j = j5;
                        int i15 = ti5Var3.c;
                        int i16 = ti5Var3.b;
                        j2 = (((((i16 != i15 || i16 <= 0) ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : i16) * ti5Var3.h) * ti5Var3.i) / 8) + 64;
                    }
                    mi5 mi5Var = new mi5(r34Var, jnVar, jC, ti5Var3.k, j4, j, j2, Math.max(6, i13));
                    this.l = mi5Var;
                    si5Var = (dl0) mi5Var.c;
                }
            }
            h75Var.K(si5Var);
            this.g = 5;
            return 0;
        }
        if (i2 != 5) {
            throw new IllegalStateException();
        }
        this.f.getClass();
        this.i.getClass();
        mi5 mi5Var2 = this.l;
        if (mi5Var2 != null && ((fl0) mi5Var2.e) != null) {
            return mi5Var2.a((q74) f75Var, le4Var);
        }
        if (this.n == -1) {
            ti5 ti5Var4 = this.i;
            ((q74) f75Var).Y = 0;
            q74 q74Var4 = (q74) f75Var;
            q74Var4.b(1, false);
            byte[] bArr5 = new byte[1];
            q74Var4.r(bArr5, 0, 1, false);
            boolean z4 = (bArr5[0] & 1) == 1;
            q74Var4.b(2, false);
            i = z4 ? 7 : 6;
            yze yzeVar4 = new yze(i);
            byte[] bArr6 = yzeVar4.a;
            int i17 = 0;
            while (i17 < i) {
                int iD = q74Var4.d(i17, bArr6, i - i17);
                if (iD == -1) {
                    break;
                }
                i17 += iD;
            }
            yzeVar4.G(i17);
            q74Var4.Y = 0;
            try {
                jD = yzeVar4.D();
                if (!z4) {
                    jD *= ti5Var4.c;
                }
            } catch (NumberFormatException unused) {
                i = 0;
            }
            if (i == 0) {
                throw ParserException.a(null, null);
            }
            this.n = jD;
            return 0;
        }
        yze yzeVar5 = this.b;
        int i18 = yzeVar5.c;
        if (i18 < 32768) {
            int i19 = ((q74) f75Var).read(yzeVar5.a, i18, 32768 - i18);
            z = i19 == -1;
            if (!z) {
                yzeVar5.G(i18 + i19);
            } else if (yzeVar5.c() == 0) {
                long j6 = this.n * 1000000;
                ti5 ti5Var5 = this.i;
                int i20 = mze.a;
                this.f.b(j6 / ti5Var5.f, 1, this.m, 0, null);
                return -1;
            }
        } else {
            z = false;
        }
        int i21 = yzeVar5.b;
        int i22 = this.m;
        int i23 = this.j;
        if (i22 < i23) {
            yzeVar5.I(Math.min(i23 - i22, yzeVar5.c()));
        }
        this.i.getClass();
        int i24 = yzeVar5.b;
        while (true) {
            int i25 = yzeVar5.c - 16;
            le4 le4Var2 = this.d;
            if (i24 <= i25) {
                yzeVar5.H(i24);
                if (z3d.i(yzeVar5, this.i, this.k, le4Var2)) {
                    yzeVar5.H(i24);
                    j3 = le4Var2.a;
                    break;
                }
                i24++;
            } else {
                if (z) {
                    while (true) {
                        int i26 = yzeVar5.c;
                        if (i24 > i26 - this.j) {
                            yzeVar5.H(i26);
                            break;
                        }
                        yzeVar5.H(i24);
                        try {
                            zI = z3d.i(yzeVar5, this.i, this.k, le4Var2);
                        } catch (IndexOutOfBoundsException unused2) {
                            zI = false;
                        }
                        if (yzeVar5.b > yzeVar5.c) {
                            zI = false;
                        }
                        if (zI) {
                            yzeVar5.H(i24);
                            j3 = le4Var2.a;
                            break;
                        }
                        i24++;
                    }
                } else {
                    yzeVar5.H(i24);
                }
                j3 = -1;
            }
        }
        int i27 = yzeVar5.b - i21;
        yzeVar5.H(i21);
        this.f.c(i27, yzeVar5);
        int i28 = i27 + this.m;
        this.m = i28;
        if (j3 != -1) {
            long j7 = this.n * 1000000;
            ti5 ti5Var6 = this.i;
            int i29 = mze.a;
            this.f.b(j7 / ti5Var6.f, 1, i28, 0, null);
            this.m = 0;
            this.n = j3;
        }
        if (yzeVar5.c() >= 16) {
            return 0;
        }
        int iC = yzeVar5.c();
        byte[] bArr7 = yzeVar5.a;
        System.arraycopy(bArr7, yzeVar5.b, bArr7, 0, iC);
        yzeVar5.H(0);
        yzeVar5.G(iC);
        return 0;
    }

    @Override // defpackage.d75
    public final void release() {
    }
}
