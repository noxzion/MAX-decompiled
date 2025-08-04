package defpackage;

import androidx.media3.common.ParserException;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* loaded from: classes.dex */
public final class m79 implements e75 {
    public static final be8 J0 = new be8(23);
    public a39 A0;
    public long B0;
    public long C0;
    public long D0;
    public int E0;
    public duc F0;
    public boolean G0;
    public boolean H0;
    public long I0;
    public final r66 X;
    public final za6 Y;
    public final qh4 Z;
    public final int a;
    public final long b;
    public final ija c;
    public final c89 o;
    public i75 w0;
    public bpe x0;
    public bpe y0;
    public int z0;

    public m79(int i) {
        this(i, -9223372036854775807L);
    }

    public static long a(a39 a39Var) {
        if (a39Var == null) {
            return -9223372036854775807L;
        }
        int iD = a39Var.d();
        for (int i = 0; i < iD; i++) {
            x29 x29VarC = a39Var.c(i);
            if (x29VarC instanceof ofe) {
                ofe ofeVar = (ofe) x29VarC;
                if (ofeVar.a.equals("TLEN")) {
                    return oze.S(Long.parseLong((String) ofeVar.c.get(0)));
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override // defpackage.e75
    public final void S(i75 i75Var) {
        this.w0 = i75Var;
        bpe bpeVarMo130B = i75Var.mo130B(0, 1);
        this.x0 = bpeVarMo130B;
        this.y0 = bpeVarMo130B;
        this.w0.w();
    }

    public final boolean b(r74 r74Var) {
        duc ducVar = this.F0;
        if (ducVar != null) {
            long jA = ducVar.a();
            if (jA != -1 && r74Var.s() > jA - 4) {
                return true;
            }
        }
        try {
            return !r74Var.r(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final boolean c(r74 r74Var, boolean z) throws ParserException, EOFException, InterruptedIOException {
        int iS;
        int i;
        int iA;
        int i2 = z ? 32768 : 131072;
        r74Var.Y = 0;
        if (r74Var.o == 0) {
            a39 a39VarT = this.Y.T(r74Var, (this.a & 8) == 0 ? null : J0);
            this.A0 = a39VarT;
            if (a39VarT != null) {
                this.X.b(a39VarT);
            }
            iS = (int) r74Var.s();
            if (!z) {
                r74Var.z(iS);
            }
            i = 0;
        } else {
            iS = 0;
            i = 0;
        }
        int i3 = i;
        int i4 = i3;
        while (true) {
            if (!b(r74Var)) {
                ija ijaVar = this.c;
                ijaVar.G(0);
                int iG = ijaVar.g();
                if ((i == 0 || ((-128000) & iG) == (i & (-128000))) && (iA = ek8.A(iG)) != -1) {
                    i3++;
                    if (i3 != 1) {
                        if (i3 == 4) {
                            break;
                        }
                    } else {
                        this.o.a(iG);
                        i = iG;
                    }
                    r74Var.b(iA - 4, false);
                } else {
                    int i5 = i4 + 1;
                    if (i4 == i2) {
                        if (z) {
                            return false;
                        }
                        throw ParserException.a(null, "Searched too many bytes.");
                    }
                    if (z) {
                        r74Var.Y = 0;
                        r74Var.b(iS + i5, false);
                    } else {
                        r74Var.z(1);
                    }
                    i3 = 0;
                    i4 = i5;
                    i = 0;
                }
            } else if (i3 <= 0) {
                throw new EOFException();
            }
        }
        if (z) {
            r74Var.z(iS + i4);
        } else {
            r74Var.Y = 0;
        }
        this.z0 = i;
        return true;
    }

    @Override // defpackage.e75
    public final void d(long j, long j2) {
        this.z0 = 0;
        this.B0 = -9223372036854775807L;
        this.C0 = 0L;
        this.E0 = 0;
        this.I0 = j2;
        duc ducVar = this.F0;
        if (!(ducVar instanceof tv6) || ((tv6) ducVar).d(j2)) {
            return;
        }
        this.H0 = true;
        this.y0 = this.Z;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    @Override // defpackage.e75
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int g(defpackage.g75 r51, defpackage.le4 r52) throws androidx.media3.common.ParserException, java.io.InterruptedIOException {
        /*
            Method dump skipped, instructions count: 1399
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m79.g(g75, le4):int");
    }

    @Override // defpackage.e75
    public final boolean n(g75 g75Var) {
        return c((r74) g75Var, true);
    }

    @Override // defpackage.e75
    public final void release() {
    }

    public m79(int i, long j) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = j;
        this.c = new ija(10);
        this.o = new c89(1);
        this.X = new r66();
        this.B0 = -9223372036854775807L;
        this.Y = new za6(16);
        qh4 qh4Var = new qh4();
        this.Z = qh4Var;
        this.y0 = qh4Var;
    }
}
