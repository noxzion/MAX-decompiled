package defpackage;

/* loaded from: classes.dex */
public class wc0 implements vtc {
    public final /* synthetic */ int a;
    public final long b;
    public final Object c;

    public /* synthetic */ wc0(Object obj, long j, int i) {
        this.a = i;
        this.c = obj;
        this.b = j;
    }

    @Override // defpackage.vtc
    public final boolean c() {
        switch (this.a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.vtc
    public final ttc e(long j) {
        switch (this.a) {
            case 0:
                xc0 xc0Var = (xc0) this.c;
                ttc ttcVarB = xc0Var.x0[0].b(j);
                int i = 1;
                while (true) {
                    dy2[] dy2VarArr = xc0Var.x0;
                    if (i >= dy2VarArr.length) {
                        return ttcVarB;
                    }
                    ttc ttcVarB2 = dy2VarArr[i].b(j);
                    if (ttcVarB2.a.b < ttcVarB.a.b) {
                        ttcVarB = ttcVarB2;
                    }
                    i++;
                }
            case 1:
                ti5 ti5Var = (ti5) this.c;
                oyb.l((afc) ti5Var.l);
                afc afcVar = (afc) ti5Var.l;
                long[] jArr = (long[]) afcVar.a;
                int iF = oze.f(jArr, oze.k((ti5Var.f * j) / 1000000, 0L, ti5Var.k - 1), false);
                long j2 = iF == -1 ? 0L : jArr[iF];
                long[] jArr2 = (long[]) afcVar.b;
                long j3 = iF != -1 ? jArr2[iF] : 0L;
                int i2 = ti5Var.f;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                ztc ztcVar = new ztc(j4, j3 + j5);
                if (j4 == j || iF == jArr.length - 1) {
                    return new ttc(ztcVar, ztcVar);
                }
                int i3 = iF + 1;
                return new ttc(ztcVar, new ztc((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
            default:
                return (ttc) this.c;
        }
    }

    @Override // defpackage.vtc
    public final long f() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((ti5) this.c).c();
            default:
                return this.b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public wc0(long j) {
        this(j, 0L);
        this.a = 2;
    }

    public wc0(long j, long j2) {
        this.a = 2;
        this.b = j;
        ztc ztcVar = j2 == 0 ? ztc.c : new ztc(0L, j2);
        this.c = new ttc(ztcVar, ztcVar);
    }
}
