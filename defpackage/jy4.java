package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class jy4 extends f6c {
    public final /* synthetic */ ty4 X;
    public final f6c o;

    public jy4(ty4 ty4Var, f6c f6cVar) {
        this.X = ty4Var;
        this.o = f6cVar;
        A(f6cVar.b);
    }

    @Override // defpackage.f6c
    public final void B(h6c h6cVar) {
        super.B(h6cVar);
        this.o.B(h6cVar);
    }

    @Override // defpackage.f6c
    public final int j() {
        ty4 ty4Var = this.X;
        int i = 0;
        int i2 = (!ty4Var.h2 || ty4Var.k2 == null) ? 0 : 1;
        if (ty4Var.i2 && ty4Var.k2 != null) {
            i = 1;
        }
        return this.o.j() + i + i2;
    }

    @Override // defpackage.f6c
    public final long k(int i) {
        ty4 ty4Var = this.X;
        if (ty4Var.i2 && i == 0) {
            return -100L;
        }
        if (ty4Var.h2 && i == j() - 1) {
            return -200L;
        }
        f6c f6cVar = this.o;
        if (f6cVar.j() > 0) {
            return f6cVar.k(i - (ty4Var.i2 ? 1 : 0));
        }
        return -1L;
    }

    @Override // defpackage.f6c
    public final int l(int i) {
        ty4 ty4Var = this.X;
        if ((ty4Var.i2 && i == 0) || (ty4Var.h2 && i == j() - 1)) {
            return -1;
        }
        f6c f6cVar = this.o;
        if (f6cVar.j() > 0) {
            return f6cVar.l(i - (ty4Var.i2 ? 1 : 0));
        }
        return -1;
    }

    @Override // defpackage.f6c
    public final void q(RecyclerView recyclerView) {
        this.o.q(recyclerView);
    }

    @Override // defpackage.f6c
    public final void r(b7c b7cVar, int i) {
        s(b7cVar, i, new ArrayList());
    }

    @Override // defpackage.f6c
    public final void s(b7c b7cVar, int i, List list) {
        if (b7cVar instanceof iy4) {
            return;
        }
        f6c f6cVar = this.o;
        if (f6cVar.j() > 0) {
            f6cVar.s(b7cVar, i - (this.X.i2 ? 1 : 0), list);
        }
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        if (i != -1) {
            return this.o.t(viewGroup, i);
        }
        ty4 ty4Var = this.X;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(ty4Var.getContext());
        Integer num = ty4Var.k2;
        if (num == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        View viewInflate = layoutInflaterFrom.inflate(num.intValue(), viewGroup, false);
        try {
            rf3 rf3Var = ty4Var.l2;
            if (rf3Var != null) {
                rf3Var.accept(viewInflate);
            }
        } catch (Exception unused) {
        }
        return new iy4(viewInflate);
    }

    @Override // defpackage.f6c
    public final void u(RecyclerView recyclerView) {
        this.o.u(recyclerView);
    }

    @Override // defpackage.f6c
    public final boolean v(b7c b7cVar) {
        return (b7cVar instanceof iy4) || this.o.v(b7cVar);
    }

    @Override // defpackage.f6c
    public final void w(b7c b7cVar) {
        if (b7cVar instanceof iy4) {
            return;
        }
        this.o.w(b7cVar);
    }

    @Override // defpackage.f6c
    public final void x(b7c b7cVar) {
        if (b7cVar instanceof iy4) {
            return;
        }
        this.o.x(b7cVar);
    }

    @Override // defpackage.f6c
    public final void y(b7c b7cVar) {
        if (b7cVar instanceof iy4) {
            return;
        }
        this.o.y(b7cVar);
    }

    @Override // defpackage.f6c
    public final void z(h6c h6cVar) {
        super.z(h6cVar);
        this.o.z(h6cVar);
    }
}
