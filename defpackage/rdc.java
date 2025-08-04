package defpackage;

import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class rdc implements Callable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ udc o;

    public rdc(udc udcVar, String str, String str2, String str3) {
        this.o = udcVar;
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        udc udcVar = this.o;
        yv8 yv8Var = udcVar.i;
        aec aecVar = udcVar.a;
        yz5 yz5VarF = yv8Var.f();
        String str = this.a;
        if (str == null) {
            yz5VarF.W(1);
        } else {
            yz5VarF.f(1, str);
        }
        String str2 = this.b;
        if (str2 == null) {
            yz5VarF.W(2);
        } else {
            yz5VarF.f(2, str2);
        }
        String str3 = this.c;
        if (str3 == null) {
            yz5VarF.W(3);
        } else {
            yz5VarF.f(3, str3);
        }
        try {
            aecVar.c();
            try {
                yz5VarF.n();
                aecVar.r();
                yv8Var.u(yz5VarF);
                return jue.a;
            } finally {
                aecVar.l();
            }
        } catch (Throwable th) {
            yv8Var.u(yz5VarF);
            throw th;
        }
    }
}
