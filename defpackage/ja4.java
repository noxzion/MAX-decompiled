package defpackage;

import java.util.concurrent.Executor;
import javax.inject.Provider;

/* loaded from: classes.dex */
public final class ja4 implements Provider {
    public final Provider X;
    public final Provider Y;
    public final /* synthetic */ int a = 1;
    public final Provider b;
    public final Provider c;
    public final Provider o;

    public ja4(ja4 ja4Var, km4 km4Var, nxc nxcVar) {
        gf6 gf6Var = a06.g;
        ns7 ns7Var = n06.d;
        this.b = gf6Var;
        this.c = ns7Var;
        this.o = ja4Var;
        this.X = km4Var;
        this.Y = nxcVar;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        switch (this.a) {
            case 0:
                return new ia4((Executor) this.b.get(), (b39) this.c.get(), (i37) this.o.get(), (a15) this.X.get(), (m7e) this.Y.get());
            default:
                return new tre((eye) this.b.get(), (eye) this.c.get(), (pmc) this.o.get(), (vxe) this.X.get(), (etf) this.Y.get());
        }
    }

    public ja4(Provider provider, Provider provider2, j8e j8eVar, Provider provider3, Provider provider4) {
        this.b = provider;
        this.c = provider2;
        this.o = j8eVar;
        this.X = provider3;
        this.Y = provider4;
    }
}
