package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final /* synthetic */ class xs0 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ xs0(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.o = obj3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws InterruptedException {
        jl8 jl8VarE;
        switch (this.a) {
            case 0:
                if (((AtomicBoolean) this.b).get()) {
                    throw new CancellationException();
                }
                ys0 ys0Var = (ys0) this.c;
                mod modVar = ys0Var.g;
                ov0 ov0Var = (ov0) this.o;
                ax4 ax4VarA = modVar.A((ngd) ov0Var);
                kk9 kk9Var = ys0Var.f;
                if (ax4VarA != null) {
                    m75.d(ys0.class, ov0Var.c(), "Found image for %s in staging area");
                    kk9Var.getClass();
                } else {
                    m75.d(ys0.class, ov0Var.c(), "Did not find image for %s in staging area");
                    kk9Var.getClass();
                    ax4VarA = null;
                    try {
                        jl8VarE = ys0Var.e((ngd) ov0Var);
                    } catch (Exception unused) {
                    }
                    if (jl8VarE == null) {
                        return ax4VarA;
                    }
                    t54 t54VarO0 = e13.o0(jl8VarE);
                    try {
                        ax4VarA = new ax4(t54VarO0);
                    } finally {
                        e13.S(t54VarO0);
                    }
                }
                if (Thread.interrupted()) {
                    if (m75.a.i(2)) {
                        m75.a.b(ys0.class.getSimpleName());
                    }
                    ax4VarA.close();
                    throw new InterruptedException();
                }
                return ax4VarA;
            case 1:
                ae4 ae4Var = (ae4) this.b;
                ae4Var.getClass();
                return ae4Var.a.submit(new dr1((Callable) this.c, 28, (c9) this.o));
            default:
                WorkDatabase workDatabase = ((t4b) this.b).X;
                duf dufVarZ = workDatabase.z();
                String str = (String) this.o;
                ((ArrayList) this.c).addAll(dufVarZ.m(str));
                return workDatabase.y().l(str);
        }
    }
}
