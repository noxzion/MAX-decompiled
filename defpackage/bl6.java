package defpackage;

import java.io.IOException;

/* loaded from: classes.dex */
public final class bl6 extends rde {
    public final /* synthetic */ na1 e;
    public final /* synthetic */ boolean f = false;
    public final /* synthetic */ y5d g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl6(String str, na1 na1Var, y5d y5dVar) {
        super(str, true);
        this.e = na1Var;
        this.g = y5dVar;
    }

    @Override // defpackage.rde
    public final long a() {
        int i;
        long jA;
        nl6[] nl6VarArr;
        na1 na1Var = this.e;
        boolean z = this.f;
        y5d y5dVar = this.g;
        l7c l7cVar = new l7c();
        synchronized (((gl6) na1Var.c).N0) {
            synchronized (((gl6) na1Var.c)) {
                try {
                    y5d y5dVar2 = ((gl6) na1Var.c).H0;
                    if (!z) {
                        y5d y5dVar3 = new y5d();
                        for (int i2 = 0; i2 < 10; i2++) {
                            if (((1 << i2) & y5dVar2.a) != 0) {
                                y5dVar3.b(i2, y5dVar2.b[i2]);
                            }
                        }
                        for (int i3 = 0; i3 < 10; i3++) {
                            if (((1 << i3) & y5dVar.a) != 0) {
                                y5dVar3.b(i3, y5dVar.b[i3]);
                            }
                        }
                        y5dVar = y5dVar3;
                    }
                    l7cVar.a = y5dVar;
                    jA = y5dVar.a() - y5dVar2.a();
                    if (jA == 0 || ((gl6) na1Var.c).c.isEmpty()) {
                        nl6VarArr = null;
                    } else {
                        Object[] array = ((gl6) na1Var.c).c.values().toArray(new nl6[0]);
                        if (array == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                        nl6VarArr = (nl6[]) array;
                    }
                    gl6 gl6Var = (gl6) na1Var.c;
                    gl6Var.H0 = (y5d) l7cVar.a;
                    gl6Var.z0.c(new zk6(((gl6) na1Var.c).o + " onSettings", na1Var, l7cVar), 0L);
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                ((gl6) na1Var.c).N0.a((y5d) l7cVar.a);
            } catch (IOException e) {
                ((gl6) na1Var.c).a(2, 2, e);
            }
        }
        nl6[] nl6VarArr2 = nl6VarArr;
        if (nl6VarArr2 == null) {
            return -1L;
        }
        for (nl6 nl6Var : nl6VarArr2) {
            synchronized (nl6Var) {
                nl6Var.d += jA;
                if (jA > 0) {
                    nl6Var.notifyAll();
                }
            }
        }
        return -1L;
    }
}
