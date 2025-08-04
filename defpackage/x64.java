package defpackage;

import android.os.Handler;

/* loaded from: classes.dex */
public final class x64 implements lo4 {
    public final fo4 a;
    public zn4 b;
    public boolean c;
    public final /* synthetic */ z64 o;

    public x64(z64 z64Var, fo4 fo4Var) {
        this.o = z64Var;
        this.a = fo4Var;
    }

    @Override // defpackage.lo4
    public final void release() {
        Handler handler = this.o.u;
        handler.getClass();
        oze.W(handler, new ds1(24, this));
    }
}
