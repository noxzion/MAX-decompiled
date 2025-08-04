package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.coroutines.internal.ContextScope;
import ru.ok.tamtam.ExceptionHandler$HandledException;

/* loaded from: classes.dex */
public final class r4a implements g15 {
    public static final AtomicInteger c = new AtomicInteger();
    public final t97 a;
    public final grd b;

    public r4a(t97 t97Var, t97 t97Var2, pae paeVar) {
        this.a = t97Var2;
        ContextScope contextScopeA = n1g.a(((n3a) paeVar).b().limitedParallelism(1, "excp"));
        grd grdVarA = hrd.a(0);
        this.b = grdVarA;
        ez3.N(new ck5(new nl5(ez3.x(grdVarA, 300L), 0), new q4a(t97Var, null), 5), contextScopeA);
    }

    public final void c(Throwable th, boolean z) {
        String str;
        AtomicInteger atomicInteger;
        int i;
        int i2;
        String str2 = null;
        if (z) {
            String name = r4a.class.getName();
            Throwable cause = th.getCause();
            if (cause == null) {
                cause = th;
            }
            udd.s(name, "Got exception for handle", cause);
            do {
                atomicInteger = c;
                i = atomicInteger.get();
                i2 = i + 1;
                if (i2 > 2147483645) {
                    i2 = 1;
                }
            } while (!atomicInteger.compareAndSet(i, i2));
            this.b.m(null, Integer.valueOf(i));
        }
        pv3 pv3VarC = ((b9e) this.a.getValue()).c();
        Throwable cause2 = th.getCause();
        boolean z2 = th instanceof ExceptionHandler$HandledException;
        if (!z2) {
            cause2 = null;
        }
        if (cause2 == null) {
            cause2 = th;
        }
        ExceptionHandler$HandledException exceptionHandler$HandledException = z2 ? (ExceptionHandler$HandledException) th : null;
        if (exceptionHandler$HandledException == null || (str = exceptionHandler$HandledException.a) == null) {
            Throwable cause3 = th.getCause();
            ExceptionHandler$HandledException exceptionHandler$HandledException2 = cause3 instanceof ExceptionHandler$HandledException ? (ExceptionHandler$HandledException) cause3 : null;
            if (exceptionHandler$HandledException2 != null) {
                str2 = exceptionHandler$HandledException2.a;
            }
        } else {
            str2 = str;
        }
        pv3VarC.a(str2, cause2);
    }
}
