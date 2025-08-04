package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.atomic.AtomicBoolean;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

/* loaded from: classes2.dex */
public final class sy4 extends h6c {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public final /* synthetic */ Object d;

    public sy4(vp0 vp0Var, RecyclerView recyclerView, f6c f6cVar) {
        this.a = 1;
        this.b = vp0Var;
        this.c = recyclerView;
        this.d = f6cVar;
    }

    @Override // defpackage.h6c
    public void a() {
        switch (this.a) {
            case 0:
                h();
                break;
        }
    }

    @Override // defpackage.h6c
    public void b(int i, int i2) {
        switch (this.a) {
            case 0:
                String name = sy4.class.getName();
                EndlessRecyclerView2 endlessRecyclerView2 = (EndlessRecyclerView2) this.d;
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, name, us8.k("onItemRangeInserted start. isComputingLayout:", endlessRecyclerView2.Z()), null);
                }
                h();
                String name2 = sy4.class.getName();
                EndlessRecyclerView2 endlessRecyclerView22 = (EndlessRecyclerView2) this.d;
                fn6 fn6Var2 = udd.e;
                if (fn6Var2 != null && fn6Var2.c()) {
                    fn6Var2.d(tn7.X, name2, us8.k("onItemRangeInserted end. isComputingLayout:", endlessRecyclerView22.Z()), null);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.h6c
    public void c(int i, int i2, Object obj) {
        switch (this.a) {
            case 0:
                h();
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
                h();
                break;
            default:
                vp0 vp0Var = (vp0) this.b;
                if (i2 == vp0Var.X && vp0.h0(vp0Var, (RecyclerView) this.c, i)) {
                    String str = ((vp0) this.b).Y;
                    RecyclerView recyclerView = (RecyclerView) this.c;
                    fn6 fn6Var = udd.e;
                    if (fn6Var != null && fn6Var.c()) {
                        fn6Var.d(tn7.X, str, us8.k("onItemRangeInserted start. isComputingLayout:", recyclerView.Z()), null);
                    }
                    vp0.i0((vp0) this.b, (RecyclerView) this.c, (f6c) this.d, i);
                    String str2 = ((vp0) this.b).Y;
                    RecyclerView recyclerView2 = (RecyclerView) this.c;
                    fn6 fn6Var2 = udd.e;
                    if (fn6Var2 != null && fn6Var2.c()) {
                        fn6Var2.d(tn7.X, str2, us8.k("onItemRangeInserted end. isComputingLayout:", recyclerView2.Z()), null);
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.h6c
    public final void e(int i, int i2) {
        switch (this.a) {
            case 0:
                h();
                break;
            default:
                vp0 vp0Var = (vp0) this.b;
                int i3 = vp0Var.X;
                f6c f6cVar = (f6c) this.d;
                RecyclerView recyclerView = (RecyclerView) this.c;
                if (1 != i3 || !vp0.h0(vp0Var, recyclerView, i)) {
                    if (1 == vp0Var.X && vp0.h0(vp0Var, recyclerView, i2)) {
                        vp0.i0(vp0Var, recyclerView, f6cVar, i);
                        break;
                    }
                } else {
                    vp0.i0(vp0Var, recyclerView, f6cVar, i);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.h6c
    public final void f(int i, int i2) {
        switch (this.a) {
            case 0:
                h();
                break;
            default:
                vp0 vp0Var = (vp0) this.b;
                if (i2 == vp0Var.X) {
                    RecyclerView recyclerView = (RecyclerView) this.c;
                    if (vp0.h0(vp0Var, recyclerView, i)) {
                        vp0.i0(vp0Var, recyclerView, (f6c) this.d, i);
                        break;
                    }
                }
                break;
        }
    }

    public void h() {
        z3d.L((EndlessRecyclerView2) this.d, (q36) this.c);
    }

    public sy4(EndlessRecyclerView2 endlessRecyclerView2) {
        this.a = 0;
        this.d = endlessRecyclerView2;
        this.b = new AtomicBoolean(true);
        this.c = new q36(this, 3, endlessRecyclerView2);
    }
}
