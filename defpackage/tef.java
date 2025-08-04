package defpackage;

import com.google.android.exoplayer2.ParserException;
import java.math.RoundingMode;

/* loaded from: classes.dex */
public final class tef implements ref, sef {
    public final /* synthetic */ int a = 0;
    public final int b;
    public long c;
    public int d;
    public long e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public tef(h75 h75Var, ape apeVar, wef wefVar, String str, int i) throws ParserException {
        this.f = h75Var;
        this.g = apeVar;
        this.h = wefVar;
        int i2 = wefVar.d;
        int i3 = wefVar.a;
        int i4 = (i2 * i3) / 8;
        int i5 = wefVar.c;
        if (i5 != i4) {
            StringBuilder sb = new StringBuilder(50);
            sb.append("Expected block size: ");
            sb.append(i4);
            sb.append("; got: ");
            sb.append(i5);
            throw ParserException.a(null, sb.toString());
        }
        int i6 = wefVar.b;
        int i7 = i6 * i4;
        int i8 = i7 * 8;
        int iMax = Math.max(i4, i7 / 10);
        this.b = iMax;
        tu5 tu5Var = new tu5();
        tu5Var.k = str;
        tu5Var.f = i8;
        tu5Var.g = i8;
        tu5Var.l = iMax;
        tu5Var.x = i3;
        tu5Var.y = i6;
        tu5Var.z = i;
        this.i = new vu5(tu5Var);
    }

    @Override // defpackage.ref, defpackage.sef
    public final void a(long j) {
        switch (this.a) {
            case 0:
                this.c = j;
                this.d = 0;
                this.e = 0L;
                break;
            default:
                this.c = j;
                this.d = 0;
                this.e = 0L;
                break;
        }
    }

    @Override // defpackage.ref, defpackage.sef
    public final void b(int i, long j) {
        switch (this.a) {
            case 0:
                ((h75) this.f).K(new xef((wef) this.h, 1, i, j));
                ((ape) this.g).d((vu5) this.i);
                break;
            default:
                ((i75) this.f).M(new yef((wef) this.h, 1, i, j));
                ((bpe) this.g).e((xu5) this.i);
                break;
        }
    }

    @Override // defpackage.sef
    public boolean c(r74 r74Var, long j) {
        int i;
        int i2;
        Object obj = this.g;
        long j2 = j;
        while (j2 > 0 && (i = this.d) < (i2 = this.b)) {
            int iC = ((bpe) obj).c(r74Var, (int) Math.min(i2 - i, j2), true);
            if (iC == -1) {
                j2 = 0;
            } else {
                this.d += iC;
                j2 -= iC;
            }
        }
        wef wefVar = (wef) this.h;
        int i3 = wefVar.c;
        int i4 = this.d / i3;
        if (i4 > 0) {
            long j3 = this.c;
            long j4 = this.e;
            long j5 = wefVar.b;
            int i5 = oze.a;
            long jA0 = j3 + oze.a0(j4, 1000000L, j5, RoundingMode.FLOOR);
            int i6 = i4 * i3;
            int i7 = this.d - i6;
            ((bpe) obj).a(jA0, 1, i6, i7, null);
            this.e += i4;
            this.d = i7;
        }
        return j2 <= 0;
    }

    @Override // defpackage.ref
    public boolean d(q74 q74Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.d) < (i2 = this.b)) {
            int iA = ((ape) this.g).a(q74Var, (int) Math.min(i2 - i, j2), true);
            if (iA == -1) {
                j2 = 0;
            } else {
                this.d += iA;
                j2 -= iA;
            }
        }
        int i3 = ((wef) this.h).c;
        int i4 = this.d / i3;
        if (i4 > 0) {
            long J = this.c + mze.J(this.e, 1000000L, r1.b);
            int i5 = i4 * i3;
            int i6 = this.d - i5;
            ((ape) this.g).b(J, 1, i5, i6, null);
            this.e += i4;
            this.d = i6;
        }
        return j2 <= 0;
    }

    public tef(i75 i75Var, bpe bpeVar, wef wefVar, String str, int i) throws androidx.media3.common.ParserException {
        this.f = i75Var;
        this.g = bpeVar;
        this.h = wefVar;
        int i2 = wefVar.d;
        int i3 = wefVar.a;
        int i4 = (i2 * i3) / 8;
        int i5 = wefVar.c;
        if (i5 == i4) {
            int i6 = wefVar.b;
            int i7 = i6 * i4;
            int i8 = i7 * 8;
            int iMax = Math.max(i4, i7 / 10);
            this.b = iMax;
            uu5 uu5Var = new uu5();
            uu5Var.m = c49.l(str);
            uu5Var.g = i8;
            uu5Var.h = i8;
            uu5Var.n = iMax;
            uu5Var.A = i3;
            uu5Var.B = i6;
            uu5Var.C = i;
            this.i = new xu5(uu5Var);
            return;
        }
        throw androidx.media3.common.ParserException.a(null, "Expected block size: " + i4 + "; got: " + i5);
    }
}
