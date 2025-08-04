package defpackage;

import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* loaded from: classes.dex */
public final class l79 implements d75 {
    public static final be8 u = new be8(22);
    public final int a;
    public final long b;
    public final yze c;
    public final c89 d;
    public final q66 e;
    public final ea6 f;
    public final xp4 g;
    public h75 h;
    public ape i;
    public ape j;
    public int k;
    public y29 l;
    public long m;
    public long n;
    public long o;
    public int p;
    public cuc q;
    public boolean r;
    public boolean s;
    public long t;

    public l79() {
        this(-9223372036854775807L);
    }

    public static long b(y29 y29Var) {
        if (y29Var == null) {
            return -9223372036854775807L;
        }
        for (w29 w29Var : y29Var.a) {
            if (w29Var instanceof nfe) {
                nfe nfeVar = (nfe) w29Var;
                if (nfeVar.a.equals("TLEN")) {
                    return mze.D(Long.parseLong(nfeVar.c));
                }
            }
        }
        return -9223372036854775807L;
    }

    public final ge3 a(q74 q74Var, boolean z) {
        yze yzeVar = this.c;
        q74Var.r(yzeVar.a, 0, 4, false);
        yzeVar.H(0);
        int iH = yzeVar.h();
        c89 c89Var = this.d;
        c89Var.a(iH);
        return new ge3(q74Var.c, q74Var.o, c89Var.g, c89Var.d, z);
    }

    public final boolean c(q74 q74Var) {
        cuc cucVar = this.q;
        if (cucVar != null) {
            long jA = cucVar.a();
            if (jA != -1 && q74Var.s() > jA - 4) {
                return true;
            }
        }
        try {
            return !q74Var.r(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    @Override // defpackage.d75
    public final void d(long j, long j2) {
        this.k = 0;
        this.m = -9223372036854775807L;
        this.n = 0L;
        this.p = 0;
        this.t = j2;
        cuc cucVar = this.q;
        if (!(cucVar instanceof sv6) || ((sv6) cucVar).d(j2)) {
            return;
        }
        this.s = true;
        this.j = this.g;
    }

    public final boolean e(q74 q74Var, boolean z) throws ParserException, EOFException, InterruptedIOException {
        int iS;
        int i;
        int iV;
        int i2 = z ? 32768 : 131072;
        q74Var.Y = 0;
        if (q74Var.o == 0) {
            y29 y29VarP = this.f.P(q74Var, (this.a & 8) == 0 ? null : u);
            this.l = y29VarP;
            if (y29VarP != null) {
                this.e.b(y29VarP);
            }
            iS = (int) q74Var.s();
            if (!z) {
                q74Var.z(iS);
            }
            i = 0;
        } else {
            iS = 0;
            i = 0;
        }
        int i3 = i;
        int i4 = i3;
        while (true) {
            if (!c(q74Var)) {
                yze yzeVar = this.c;
                yzeVar.H(0);
                int iH = yzeVar.h();
                if ((i == 0 || ((-128000) & iH) == (i & (-128000))) && (iV = iu7.v(iH)) != -1) {
                    i3++;
                    if (i3 != 1) {
                        if (i3 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(iH);
                        i = iH;
                    }
                    q74Var.b(iV - 4, false);
                } else {
                    int i5 = i4 + 1;
                    if (i4 == i2) {
                        if (z) {
                            return false;
                        }
                        throw ParserException.a(null, "Searched too many bytes.");
                    }
                    if (z) {
                        q74Var.Y = 0;
                        q74Var.b(iS + i5, false);
                    } else {
                        q74Var.z(1);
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
            q74Var.z(iS + i4);
        } else {
            q74Var.Y = 0;
        }
        this.k = i;
        return true;
    }

    @Override // defpackage.d75
    public final void g(h75 h75Var) {
        this.h = h75Var;
        ape apeVarB = h75Var.B(0, 1);
        this.i = apeVarB;
        this.j = apeVarB;
        this.h.w();
    }

    @Override // defpackage.d75
    public final boolean h(f75 f75Var) {
        return e((q74) f75Var, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0281 A[PHI: r3
  0x0281: PHI (r3v27 q66) = (r3v26 q66), (r3v40 q66) binds: [B:96:0x0216, B:192:0x0281] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    @Override // defpackage.d75
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int i(defpackage.f75 r37, defpackage.le4 r38) throws com.google.android.exoplayer2.ParserException, java.io.EOFException, java.io.InterruptedIOException {
        /*
            Method dump skipped, instructions count: 1116
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l79.i(f75, le4):int");
    }

    @Override // defpackage.d75
    public final void release() {
    }

    public l79(long j) {
        this.a = 0;
        this.b = j;
        this.c = new yze(10);
        this.d = new c89(0);
        this.e = new q66();
        this.m = -9223372036854775807L;
        this.f = new ea6(16);
        xp4 xp4Var = new xp4();
        this.g = xp4Var;
        this.j = xp4Var;
    }
}
