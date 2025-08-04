package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* loaded from: classes.dex */
public final class li5 implements kl0 {
    public final ti5 a;
    public final int b;
    public final le4 c = new le4();

    public li5(ti5 ti5Var, int i) {
        this.a = ti5Var;
        this.b = i;
    }

    public final long a(r74 r74Var) throws EOFException, InterruptedIOException {
        long j;
        le4 le4Var;
        ti5 ti5Var;
        boolean zE;
        int iD;
        while (true) {
            long jS = r74Var.s();
            j = r74Var.c;
            long j2 = j - 6;
            le4Var = this.c;
            ti5Var = this.a;
            if (jS >= j2) {
                break;
            }
            long jS2 = r74Var.s();
            byte[] bArr = new byte[2];
            r74Var.r(bArr, 0, 2, false);
            int i = ((bArr[0] & 255) << 8) | (bArr[1] & 255);
            int i2 = this.b;
            if (i != i2) {
                r74Var.Y = 0;
                r74Var.b((int) (jS2 - r74Var.o), false);
                zE = false;
            } else {
                ija ijaVar = new ija(16);
                System.arraycopy(bArr, 0, ijaVar.a, 0, 2);
                byte[] bArr2 = ijaVar.a;
                int i3 = 0;
                for (int i4 = 2; i3 < 14 && (iD = r74Var.d(i4 + i3, bArr2, 14 - i3)) != -1; i4 = 2) {
                    i3 += iD;
                }
                ijaVar.F(i3);
                r74Var.Y = 0;
                r74Var.b((int) (jS2 - r74Var.o), false);
                zE = ct0.e(ijaVar, ti5Var, i2, le4Var);
            }
            if (zE) {
                break;
            }
            r74Var.b(1, false);
        }
        if (r74Var.s() < j - 6) {
            return le4Var.a;
        }
        r74Var.b((int) (j - r74Var.s()), false);
        return ti5Var.k;
    }

    @Override // defpackage.kl0
    public final il0 k(r74 r74Var, long j) throws EOFException, InterruptedIOException {
        long j2 = r74Var.o;
        long jA = a(r74Var);
        long jS = r74Var.s();
        r74Var.b(Math.max(6, this.a.d), false);
        long jA2 = a(r74Var);
        return (jA > j || jA2 <= j) ? jA2 <= j ? new il0(-2, jA2, r74Var.s()) : new il0(-1, jA, j2) : new il0(0, -9223372036854775807L, jS);
    }
}
