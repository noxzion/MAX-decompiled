package defpackage;

/* loaded from: classes2.dex */
public final class go7 extends ol implements qce {
    public final pce A0;
    public final long X;
    public final long Y;
    public final long Z;
    public final String o;
    public final String w0;
    public final long x0;
    public final long y0;
    public final long z0;

    public go7(long j, String str, long j2, long j3, long j4, String str2, long j5, long j6, long j7) {
        super(j);
        this.o = str;
        this.X = j2;
        this.Y = j3;
        this.Z = j4;
        this.w0 = str2;
        this.x0 = j5;
        this.y0 = j6;
        this.z0 = j7;
        this.A0 = new pce();
    }

    @Override // defpackage.qce
    public final pce b() {
        return this.A0;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) throws Throwable {
        xs7.M(bw4.a, new fo7(this, (jo7) lbeVar, null));
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        ((wo7) plVar.l.getValue()).a(uaeVar);
    }

    @Override // defpackage.ol
    public final ibe i() {
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        return new io7(this.o, ((rf4) plVar.b.getValue()).d(), this.X, this.Y, this.Z, this.w0, this.x0, this.y0, this.z0);
    }
}
