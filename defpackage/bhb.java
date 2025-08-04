package defpackage;

/* loaded from: classes.dex */
public final class bhb implements qe8 {
    public final nz3 a;
    public final ss8 b;
    public final ydc c;
    public final mk9 d;
    public final int e;

    public bhb(nz3 nz3Var, t74 t74Var) {
        ss8 ss8Var = new ss8(24, t74Var);
        ydc ydcVar = new ydc(6);
        mk9 mk9Var = new mk9(9);
        this.a = nz3Var;
        this.b = ss8Var;
        this.c = ydcVar;
        this.d = mk9Var;
        this.e = 1048576;
    }

    @Override // defpackage.qe8
    public final qe8 a() {
        oyb.h(null, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        throw null;
    }

    @Override // defpackage.qe8
    public final qe8 c() {
        oyb.h(null, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        throw null;
    }

    @Override // defpackage.qe8
    public final zh0 e(l68 l68Var) {
        l68Var.b.getClass();
        return new dhb(l68Var, this.a, this.b, this.c.v(l68Var), this.d, this.e);
    }
}
