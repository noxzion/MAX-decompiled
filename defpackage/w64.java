package defpackage;

import android.os.Handler;

/* loaded from: classes.dex */
public final class w64 implements ko4 {
    public final eo4 a;
    public yn4 b;
    public boolean c;
    public final /* synthetic */ y64 o;

    public w64(y64 y64Var, eo4 eo4Var) {
        this.o = y64Var;
        this.a = eo4Var;
    }

    @Override // defpackage.ko4, defpackage.lo4
    public final void release() {
        Handler handler = this.o.u;
        handler.getClass();
        mze.H(handler, new ds1(23, this));
    }
}
