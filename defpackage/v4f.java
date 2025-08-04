package defpackage;

/* loaded from: classes.dex */
public final class v4f {
    public final lhd a;
    public final n4f b;
    public r8f g;
    public long i;
    public final p7 c = new p7(10);
    public final mje d = new mje(1);
    public final mje e = new mje(1);
    public final xx f = new xx(4, (byte) 0);
    public r8f h = r8f.e;
    public long j = -9223372036854775807L;

    public v4f(lhd lhdVar, n4f n4fVar) {
        this.a = lhdVar;
        this.b = n4fVar;
    }

    public final void a() {
        xx xxVar = this.f;
        xxVar.b = 0;
        xxVar.c = -1;
        xxVar.o = 0;
        this.j = -9223372036854775807L;
        mje mjeVar = this.e;
        if (mjeVar.h() > 0) {
            oyb.d(mjeVar.h() > 0);
            while (mjeVar.h() > 1) {
                mjeVar.e();
            }
            Object objE = mjeVar.e();
            objE.getClass();
            mjeVar.a(0L, (Long) objE);
        }
        r8f r8fVar = this.g;
        mje mjeVar2 = this.d;
        if (r8fVar != null) {
            mjeVar2.b();
            return;
        }
        if (mjeVar2.h() > 0) {
            oyb.d(mjeVar2.h() > 0);
            while (mjeVar2.h() > 1) {
                mjeVar2.e();
            }
            Object objE2 = mjeVar2.e();
            objE2.getClass();
            this.g = (r8f) objE2;
        }
    }
}
