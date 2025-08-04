package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class pyd extends h6c {
    public final /* synthetic */ int a;
    public final /* synthetic */ RecyclerView b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pyd(Object obj, RecyclerView recyclerView, int i) {
        this.a = i;
        this.c = obj;
        this.b = recyclerView;
    }

    @Override // defpackage.h6c
    public void a() {
        switch (this.a) {
            case 0:
                ryd.i((ryd) this.c);
                break;
        }
    }

    @Override // defpackage.h6c
    public void b(int i, int i2) {
        switch (this.a) {
            case 0:
                ryd.i((ryd) this.c);
                break;
        }
    }

    @Override // defpackage.h6c
    public void c(int i, int i2, Object obj) {
        switch (this.a) {
            case 0:
                ryd.i((ryd) this.c);
                break;
            default:
                super.c(i, i2, obj);
                break;
        }
    }

    @Override // defpackage.h6c
    public final void d(int i, int i2) {
        switch (this.a) {
            case 0:
                String name = pyd.class.getName();
                RecyclerView recyclerView = this.b;
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, name, us8.k("onItemRangeInserted start. isComputingLayout:", recyclerView.Z()), null);
                }
                ryd.i((ryd) this.c);
                String name2 = pyd.class.getName();
                RecyclerView recyclerView2 = this.b;
                fn6 fn6Var2 = udd.e;
                if (fn6Var2 != null && fn6Var2.c()) {
                    fn6Var2.d(tn7.X, name2, us8.k("onItemRangeInserted end. isComputingLayout:", recyclerView2.Z()), null);
                    break;
                }
                break;
            default:
                if (i == 0) {
                    kme.h0((kme) this.c, this.b);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.h6c
    public final void e(int i, int i2) {
        switch (this.a) {
            case 0:
                ryd.i((ryd) this.c);
                break;
            default:
                if (i == 0 || i2 == 0) {
                    kme.h0((kme) this.c, this.b);
                    break;
                }
        }
    }

    @Override // defpackage.h6c
    public final void f(int i, int i2) {
        switch (this.a) {
            case 0:
                ryd.i((ryd) this.c);
                break;
            default:
                if (i == 0) {
                    kme.h0((kme) this.c, this.b);
                    break;
                }
                break;
        }
    }
}
