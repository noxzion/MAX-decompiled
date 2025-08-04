package defpackage;

import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class d3f implements Callable {
    public final /* synthetic */ boolean X;
    public final /* synthetic */ e3f Y;
    public final /* synthetic */ String a;
    public final /* synthetic */ qjb b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float o;

    public d3f(e3f e3fVar, String str, qjb qjbVar, float f, float f2, boolean z) {
        this.Y = e3fVar;
        this.a = str;
        this.b = qjbVar;
        this.c = f;
        this.o = f2;
        this.X = z;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        e3f e3fVar = this.Y;
        tdc tdcVar = e3fVar.c;
        aec aecVar = e3fVar.a;
        yz5 yz5VarF = tdcVar.f();
        String str = this.a;
        if (str == null) {
            yz5VarF.W(1);
        } else {
            yz5VarF.f(1, str);
        }
        yz5VarF.j(2, this.b.b);
        yz5VarF.h(3, this.c);
        yz5VarF.h(4, this.o);
        yz5VarF.j(5, this.X ? 1L : 0L);
        try {
            aecVar.c();
            try {
                yz5VarF.n();
                aecVar.r();
                tdcVar.u(yz5VarF);
                return null;
            } finally {
                aecVar.l();
            }
        } catch (Throwable th) {
            tdcVar.u(yz5VarF);
            throw th;
        }
    }
}
