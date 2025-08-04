package defpackage;

/* loaded from: classes.dex */
public class si5 implements utc {
    public final /* synthetic */ int a = 1;
    public final long b;
    public final Object c;

    public si5(ti5 ti5Var, long j) {
        this.c = ti5Var;
        this.b = j;
    }

    @Override // defpackage.utc
    public final boolean c() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.utc
    public final stc e(long j) {
        switch (this.a) {
            case 0:
                ti5 ti5Var = (ti5) this.c;
                swb.i((b2b) ti5Var.l);
                b2b b2bVar = (b2b) ti5Var.l;
                long[] jArr = (long[]) b2bVar.b;
                int iF = mze.f(jArr, mze.k((ti5Var.f * j) / 1000000, 0L, ti5Var.k - 1), false);
                long j2 = iF == -1 ? 0L : jArr[iF];
                long[] jArr2 = (long[]) b2bVar.c;
                long j3 = iF != -1 ? jArr2[iF] : 0L;
                int i = ti5Var.f;
                long j4 = (j2 * 1000000) / i;
                long j5 = this.b;
                ytc ytcVar = new ytc(j4, j3 + j5);
                if (j4 == j || iF == jArr.length - 1) {
                    return new stc(ytcVar, ytcVar);
                }
                int i2 = iF + 1;
                return new stc(ytcVar, new ytc((jArr[i2] * 1000000) / i, j5 + jArr2[i2]));
            default:
                return (stc) this.c;
        }
    }

    @Override // defpackage.utc
    public final long f() {
        switch (this.a) {
            case 0:
                return ((ti5) this.c).c();
            default:
                return this.b;
        }
    }

    public si5(long j) {
        this(j, 0L);
    }

    public si5(long j, long j2) {
        this.b = j;
        ytc ytcVar = j2 == 0 ? ytc.c : new ytc(0L, j2);
        this.c = new stc(ytcVar, ytcVar);
    }
}
