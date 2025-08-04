package defpackage;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import ru.ok.tamtam.ExceptionHandler$HandledException;

/* loaded from: classes2.dex */
public final class b1d extends c0d {
    public final boolean b;
    public final boolean c;
    public final String o = b1d.class.getName();

    public b1d(boolean z, boolean z2) {
        this.b = z;
        this.c = z2;
    }

    @Override // defpackage.c0d
    public final void x() throws Throwable {
        d0d d0dVar = this.a;
        if (d0dVar == null) {
            d0dVar = null;
        }
        if (!((EnumSet) ((in7) d0dVar.w.getValue()).w0.getValue()).contains(fn7.b)) {
            d0d d0dVar2 = this.a;
            if (d0dVar2 == null) {
                d0dVar2 = null;
            }
            if (!((ad3) d0dVar2.E.getValue()).e()) {
                udd.q(this.o, "Not logged in session, skip task");
                return;
            }
        }
        if (this.c) {
            String str = this.o;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, str, "Starting flushing all strategy", null);
            }
            j7c j7cVar = new j7c();
            xs7.M(bw4.a, new z0d(this, j7cVar, null));
            if (j7cVar.a > 1000) {
                ((r4a) j()).c(new ExceptionHandler$HandledException(rf0.f(j7cVar.a, "Got ", " analytic events!"), null, 2, "ONEME-11049"), false);
                return;
            }
            return;
        }
        List list = (List) xs7.M(bw4.a, new a1d(this, null));
        String str2 = this.o;
        fn6 fn6Var2 = udd.e;
        if (fn6Var2 != null && fn6Var2.c()) {
            fn6Var2.d(tn7.X, str2, "Starting critical ids=" + list, null);
        }
        if (!list.isEmpty()) {
            pk pkVarA = a();
            boolean z = this.b;
            gy9 gy9Var = (gy9) pkVarA;
            gy9Var.getClass();
            if (!list.isEmpty()) {
                ArrayList arrayListX0 = o23.x0(list, 100, 100);
                int size = arrayListX0.size();
                long[] jArr = new long[size];
                int i = 0;
                while (i < size) {
                    int i2 = i;
                    long[] jArr2 = jArr;
                    jArr2[i2] = gy9.v(gy9Var, new an7(((j2b) gy9Var.z()).a.n(), (List) arrayListX0.get(i), true, z));
                    i = i2 + 1;
                    jArr = jArr2;
                    size = size;
                }
            }
        }
        if (list.size() > 10) {
            ((r4a) j()).c(new ExceptionHandler$HandledException(rf0.f(list.size(), "Got ", " critical analytic events!"), null, 2, "ONEME-11049"), false);
        }
    }
}
