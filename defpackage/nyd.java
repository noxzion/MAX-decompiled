package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import one.me.login.neuroavatars.NeuroAvatarsScreen;

/* loaded from: classes2.dex */
public final class nyd extends h6c {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nyd(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.h6c
    public void a() {
        switch (this.a) {
            case 0:
                l83.g((l83) this.b);
                break;
        }
    }

    @Override // defpackage.h6c
    public void b(int i, int i2) {
        switch (this.a) {
            case 0:
                String name = nyd.class.getName();
                RecyclerView recyclerView = (RecyclerView) this.c;
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, name, us8.k("onItemRangeInserted start. isComputingLayout:", recyclerView.Z()), null);
                }
                l83.g((l83) this.b);
                String name2 = nyd.class.getName();
                RecyclerView recyclerView2 = (RecyclerView) this.c;
                fn6 fn6Var2 = udd.e;
                if (fn6Var2 != null && fn6Var2.c()) {
                    fn6Var2.d(tn7.X, name2, us8.k("onItemRangeInserted end. isComputingLayout:", recyclerView2.Z()), null);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.h6c
    public void c(int i, int i2, Object obj) {
        switch (this.a) {
            case 0:
                l83.g((l83) this.b);
                break;
            default:
                super.c(i, i2, obj);
                break;
        }
    }

    @Override // defpackage.h6c
    public final void d(int i, int i2) {
        int i3;
        switch (this.a) {
            case 0:
                l83.g((l83) this.b);
                return;
            default:
                if (i2 == 0 || ((NeuroAvatarsScreen) this.b).M0.J(i) == null) {
                    return;
                }
                rj9 rj9VarQ0 = ((NeuroAvatarsScreen) this.b).q0();
                mi9 mi9Var = rj9VarQ0.o;
                if (mi9Var != null) {
                    int i4 = mi9Var.c;
                    mi9 mi9Var2 = rj9VarQ0.o;
                    if (mi9Var2 != null) {
                        long j = mi9Var2.a;
                        Iterator it = ((Map) rj9VarQ0.C0.getValue()).keySet().iterator();
                        int i5 = 0;
                        int i6 = 0;
                        while (true) {
                            i3 = -1;
                            if (it.hasNext()) {
                                Object next = it.next();
                                if (i6 < 0) {
                                    p23.G();
                                    throw null;
                                }
                                if (((Number) next).intValue() != i4) {
                                    i6++;
                                }
                            } else {
                                i6 = -1;
                            }
                        }
                        Iterator it2 = ((List) rj9VarQ0.X.getValue()).iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((mi9) it2.next()).a == j) {
                                    i3 = i5;
                                } else {
                                    i5++;
                                }
                            }
                        }
                        Integer numValueOf = Integer.valueOf(i3);
                        rj9VarQ0.Y = i6;
                        rj9VarQ0.z0.g(new ni9(i6, numValueOf));
                    }
                }
                ((f6c) this.c).B(this);
                return;
        }
    }

    @Override // defpackage.h6c
    public void e(int i, int i2) {
        switch (this.a) {
            case 0:
                l83.g((l83) this.b);
                break;
        }
    }

    @Override // defpackage.h6c
    public void f(int i, int i2) {
        switch (this.a) {
            case 0:
                l83.g((l83) this.b);
                break;
        }
    }
}
