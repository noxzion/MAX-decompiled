package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;

/* loaded from: classes.dex */
public final class quc extends muc {
    public final ul7 j;
    public final ul7 k;
    public final long l;

    public quc(nxb nxbVar, long j, long j2, long j3, long j4, long j5, List list, long j6, ul7 ul7Var, ul7 ul7Var2, long j7, long j8) {
        super(nxbVar, j, j2, j3, j5, list, j6, j7, j8);
        this.j = ul7Var;
        this.k = ul7Var2;
        this.l = j4;
    }

    @Override // defpackage.vuc
    public final nxb b(kac kacVar) {
        ul7 ul7Var = this.j;
        if (ul7Var == null) {
            return (nxb) this.c;
        }
        xu5 xu5Var = kacVar.a;
        return new nxb(0L, ul7Var.r(xu5Var.i, 0L, 0L, xu5Var.a), -1L);
    }

    @Override // defpackage.muc
    public final long e(long j) {
        if (this.f != null) {
            return r0.size();
        }
        long j2 = this.l;
        if (j2 != -1) {
            return (j2 - this.d) + 1;
        }
        if (j == -9223372036854775807L) {
            return -1L;
        }
        BigInteger bigIntegerMultiply = BigInteger.valueOf(j).multiply(BigInteger.valueOf(this.a));
        BigInteger bigIntegerMultiply2 = BigInteger.valueOf(this.e).multiply(BigInteger.valueOf(1000000L));
        RoundingMode roundingMode = RoundingMode.CEILING;
        int i = al0.a;
        return new BigDecimal(bigIntegerMultiply).divide(new BigDecimal(bigIntegerMultiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // defpackage.muc
    public final nxb i(long j, kac kacVar) {
        long j2 = this.d;
        List list = this.f;
        long j3 = list != null ? ((suc) list.get((int) (j - j2))).a : (j - j2) * this.e;
        xu5 xu5Var = kacVar.a;
        return new nxb(0L, this.k.r(xu5Var.i, j, j3, xu5Var.a), -1L);
    }
}
