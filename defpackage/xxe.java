package defpackage;

import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class xxe implements Callable {
    public final /* synthetic */ String a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ yxe o;

    public xxe(yxe yxeVar, String str, int i, long j) {
        this.o = yxeVar;
        this.a = str;
        this.b = i;
        this.c = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        yxe yxeVar = this.o;
        tdc tdcVar = yxeVar.c;
        aec aecVar = yxeVar.a;
        yz5 yz5VarF = tdcVar.f();
        String str = this.a;
        if (str == null) {
            yz5VarF.W(1);
        } else {
            yz5VarF.f(1, str);
        }
        yz5VarF.j(2, hr1.t(this.b));
        yz5VarF.j(3, this.c);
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
