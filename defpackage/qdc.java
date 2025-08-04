package defpackage;

import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class qdc implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ udc c;

    public /* synthetic */ qdc(udc udcVar, String str, int i) {
        this.a = i;
        this.c = udcVar;
        this.b = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        aec aecVar;
        switch (this.a) {
            case 0:
                udc udcVar = this.c;
                tdc tdcVar = udcVar.e;
                aecVar = udcVar.a;
                yz5 yz5VarF = tdcVar.f();
                String str = this.b;
                if (str == null) {
                    yz5VarF.W(1);
                } else {
                    yz5VarF.f(1, str);
                }
                try {
                    aecVar.c();
                    try {
                        yz5VarF.n();
                        aecVar.r();
                        tdcVar.u(yz5VarF);
                        return jue.a;
                    } finally {
                    }
                } catch (Throwable th) {
                    tdcVar.u(yz5VarF);
                    throw th;
                }
            default:
                udc udcVar2 = this.c;
                tdc tdcVar2 = udcVar2.g;
                aecVar = udcVar2.a;
                yz5 yz5VarF2 = tdcVar2.f();
                String str2 = this.b;
                if (str2 == null) {
                    yz5VarF2.W(1);
                } else {
                    yz5VarF2.f(1, str2);
                }
                try {
                    aecVar.c();
                    try {
                        yz5VarF2.n();
                        aecVar.r();
                        tdcVar2.u(yz5VarF2);
                        return jue.a;
                    } finally {
                    }
                } catch (Throwable th2) {
                    tdcVar2.u(yz5VarF2);
                    throw th2;
                }
        }
    }
}
