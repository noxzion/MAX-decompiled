package defpackage;

import androidx.work.WorkRequest;

/* loaded from: classes.dex */
public final class s94 implements utc {
    public final /* synthetic */ u94 a;

    public s94(u94 u94Var) {
        this.a = u94Var;
    }

    @Override // defpackage.utc
    public final boolean c() {
        return true;
    }

    @Override // defpackage.utc
    public final stc e(long j) {
        u94 u94Var = this.a;
        long j2 = u94Var.c;
        long j3 = u94Var.b;
        ytc ytcVar = new ytc(j, mze.k(((((j2 - j3) * ((((lzd) u94Var.B0).f * j) / 1000000)) / u94Var.X) + j3) - WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, j3, j2 - 1));
        return new stc(ytcVar, ytcVar);
    }

    @Override // defpackage.utc
    public final long f() {
        return (this.a.X * 1000000) / ((lzd) r5.B0).f;
    }
}
