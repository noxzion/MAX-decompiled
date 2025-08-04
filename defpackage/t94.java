package defpackage;

import androidx.work.WorkRequest;
import java.math.BigInteger;

/* loaded from: classes.dex */
public final class t94 implements vtc {
    public final /* synthetic */ u94 a;

    public t94(u94 u94Var) {
        this.a = u94Var;
    }

    @Override // defpackage.vtc
    public final boolean c() {
        return true;
    }

    @Override // defpackage.vtc
    public final ttc e(long j) {
        u94 u94Var = this.a;
        BigInteger bigIntegerValueOf = BigInteger.valueOf((((lzd) u94Var.B0).f * j) / 1000000);
        long j2 = u94Var.c;
        long j3 = u94Var.b;
        ztc ztcVar = new ztc(j, oze.k((bigIntegerValueOf.multiply(BigInteger.valueOf(j2 - j3)).divide(BigInteger.valueOf(u94Var.X)).longValue() + j3) - WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, u94Var.b, j2 - 1));
        return new ttc(ztcVar, ztcVar);
    }

    @Override // defpackage.vtc
    public final long f() {
        return (this.a.X * 1000000) / ((lzd) r5.B0).f;
    }
}
