package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;

/* loaded from: classes.dex */
public final class puc extends luc {
    public final i6g j;
    public final i6g k;
    public final long l;

    public puc(mxb mxbVar, long j, long j2, long j3, long j4, long j5, List list, long j6, i6g i6gVar, i6g i6gVar2, long j7, long j8) {
        super(mxbVar, j, j2, j3, j5, list, j6, j7, j8);
        this.j = i6gVar;
        this.k = i6gVar2;
        this.l = j4;
    }

    @Override // defpackage.vuc
    public final mxb a(jac jacVar) {
        i6g i6gVar = this.j;
        if (i6gVar == null) {
            return (mxb) this.c;
        }
        vu5 vu5Var = jacVar.a;
        return new mxb(0L, i6gVar.a(vu5Var.w0, 0L, 0L, vu5Var.a), -1L);
    }

    @Override // defpackage.luc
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

    @Override // defpackage.luc
    public final mxb i(long j, jac jacVar) {
        long j2 = this.d;
        List list = this.f;
        long j3 = list != null ? ((ruc) list.get((int) (j - j2))).a : (j - j2) * this.e;
        vu5 vu5Var = jacVar.a;
        return new mxb(0L, this.k.a(vu5Var.w0, j, j3, vu5Var.a), -1L);
    }
}
