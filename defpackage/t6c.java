package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import androidx.recyclerview.widget.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class t6c {
    public final ArrayList a;
    public ArrayList b;
    public final ArrayList c;
    public final List d;
    public int e;
    public int f;
    public b g;
    public final /* synthetic */ RecyclerView h;

    public t6c(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = null;
        this.c = new ArrayList();
        this.d = Collections.unmodifiableList(arrayList);
        this.e = 2;
        this.f = 2;
    }

    public final void a(b7c b7cVar, boolean z) {
        RecyclerView.o(b7cVar);
        RecyclerView recyclerView = this.h;
        d7c d7cVar = recyclerView.D1;
        if (d7cVar != null) {
            c7c c7cVar = d7cVar.e;
            boolean z2 = c7cVar instanceof c7c;
            View view = b7cVar.a;
            eaf.j(view, z2 ? (b4) c7cVar.e.remove(view) : null);
        }
        if (z) {
            ArrayList arrayList = recyclerView.G0;
            if (arrayList.size() > 0) {
                hr1.r(arrayList.get(0));
                throw null;
            }
            f6c f6cVar = recyclerView.E0;
            if (f6cVar != null) {
                f6cVar.y(b7cVar);
            }
            if (recyclerView.w1 != null) {
                recyclerView.y0.r(b7cVar);
            }
            if (RecyclerView.Q1) {
                Objects.toString(b7cVar);
            }
        }
        b7cVar.H0 = null;
        b7cVar.G0 = null;
        c().putRecycledView(b7cVar);
    }

    public final int b(int i) {
        RecyclerView recyclerView = this.h;
        if (i >= 0 && i < recyclerView.w1.b()) {
            return !recyclerView.w1.h ? i : recyclerView.w0.A(i, 0);
        }
        StringBuilder sbM = me4.m(i, "invalid position ", ". State item count is ");
        sbM.append(recyclerView.w1.b());
        sbM.append(recyclerView.F());
        throw new IndexOutOfBoundsException(sbM.toString());
    }

    public final b c() {
        if (this.g == null) {
            this.g = new b();
            d();
        }
        return this.g;
    }

    public final void d() {
        RecyclerView recyclerView;
        f6c f6cVar;
        b bVar = this.g;
        if (bVar == null || (f6cVar = (recyclerView = this.h).E0) == null || !recyclerView.K0) {
            return;
        }
        bVar.attachForPoolingContainer(f6cVar);
    }

    public final void e() {
        for (int size = this.c.size() - 1; size >= 0; size--) {
            f(size);
        }
        this.c.clear();
        if (RecyclerView.V1) {
            ry2 ry2Var = this.h.v1;
            int[] iArr = ry2Var.c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            ry2Var.d = 0;
        }
    }

    public final void f(int i) {
        boolean z = RecyclerView.P1;
        b7c b7cVar = (b7c) this.c.get(i);
        if (RecyclerView.Q1) {
            Objects.toString(b7cVar);
        }
        a(b7cVar, true);
        this.c.remove(i);
    }

    public final void g(View view) {
        b7c b7cVarU = RecyclerView.U(view);
        boolean zR = b7cVarU.r();
        RecyclerView recyclerView = this.h;
        if (zR) {
            recyclerView.removeDetachedView(view, false);
        }
        if (b7cVarU.q()) {
            b7cVarU.C0.k(b7cVarU);
        } else if (b7cVarU.y()) {
            b7cVarU.y0 &= -33;
        }
        h(b7cVarU);
        if (recyclerView.e1 == null || b7cVarU.o()) {
            return;
        }
        recyclerView.e1.d(b7cVarU);
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x00d0, code lost:
    
        r5 = r5 - 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(defpackage.b7c r12) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t6c.h(b7c):void");
    }

    public final void i(View view) {
        k6c k6cVar;
        b7c b7cVarU = RecyclerView.U(view);
        boolean zK = b7cVarU.k(12);
        RecyclerView recyclerView = this.h;
        if (!zK && b7cVarU.s() && (k6cVar = recyclerView.e1) != null) {
            w84 w84Var = (w84) k6cVar;
            if (b7cVarU.j().isEmpty() && w84Var.g && !b7cVarU.n()) {
                if (this.b == null) {
                    this.b = new ArrayList();
                }
                b7cVarU.C0 = this;
                b7cVarU.D0 = true;
                this.b.add(b7cVarU);
                return;
            }
        }
        if (b7cVarU.n() && !b7cVarU.p() && !recyclerView.E0.b) {
            throw new IllegalArgumentException(th2.g(recyclerView, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
        }
        b7cVarU.C0 = this;
        b7cVarU.D0 = false;
        this.a.add(b7cVarU);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0146  */
    /* JADX WARN: Type inference failed for: r2v19, types: [b4] */
    /* JADX WARN: Type inference failed for: r3v10, types: [b4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.b7c j(int r22, long r23) {
        /*
            Method dump skipped, instructions count: 1291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t6c.j(int, long):b7c");
    }

    public final void k(b7c b7cVar) {
        if (b7cVar.D0) {
            this.b.remove(b7cVar);
        } else {
            this.a.remove(b7cVar);
        }
        b7cVar.C0 = null;
        b7cVar.D0 = false;
        b7cVar.y0 &= -33;
    }

    public final void l() {
        a aVar = this.h.F0;
        this.f = this.e + (aVar != null ? aVar.j : 0);
        for (int size = this.c.size() - 1; size >= 0 && this.c.size() > this.f; size--) {
            f(size);
        }
    }
}
