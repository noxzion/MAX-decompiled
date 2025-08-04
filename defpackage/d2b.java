package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class d2b extends r6c {
    public static final /* synthetic */ k77[] m;
    public static final String n;
    public final s16 a;
    public final int b;
    public final boolean c;
    public final qf3 d;
    public boolean g;
    public int j;
    public final HashSet k;
    public final zb9 e = new zb9(10);
    public final zb9 f = new zb9(10);
    public int h = -1;
    public int i = -1;
    public final yj l = new yj(21, this);

    static {
        hc9 hc9Var = new hc9(d2b.class, "recyclerView", "getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;");
        m7c.a.getClass();
        m = new k77[]{hc9Var};
        n = d2b.class.getName();
    }

    public d2b(a09 a09Var, int i, boolean z, qf3 qf3Var) {
        this.a = a09Var;
        this.b = i;
        this.c = z;
        this.d = qf3Var;
        this.k = new HashSet(i);
    }

    @Override // defpackage.r6c
    public final void a(RecyclerView recyclerView, int i) {
        this.l.o1(this, m[0], recyclerView);
    }

    @Override // defpackage.r6c
    public final void b(RecyclerView recyclerView, int i, int i2) {
        this.l.o1(this, m[0], recyclerView);
        if (this.c && this.g && this.d != null) {
            HashSet hashSet = this.k;
            try {
                hashSet.clear();
                c();
                hashSet.clear();
            } catch (Throwable th) {
                udd.s(n, "tryToPrefetch failure!", th);
            }
        }
    }

    public final void c() {
        f6c adapter;
        qf3 qf3Var;
        int iH;
        boolean z = false;
        k77 k77Var = m[0];
        RecyclerView recyclerView = (RecyclerView) this.l.b;
        if (recyclerView == null) {
            return;
        }
        boolean z2 = false;
        int i = 0;
        int iMin = -1;
        int iMax = -1;
        while (true) {
            boolean z3 = i < recyclerView.getChildCount();
            HashSet hashSet = this.k;
            zb9 zb9Var = this.f;
            if (!z3) {
                zb9 zb9Var2 = this.e;
                if (zb9Var2.j() && !hhd.f(zb9Var, zb9Var2)) {
                    z = true;
                }
                this.g = z;
                if (z2 && (adapter = recyclerView.getAdapter()) != null) {
                    int size = hashSet.size();
                    if (size > 0) {
                        float f = size;
                        int i2 = this.b;
                        if (f < i2 * 0.8f) {
                            if (this.j != adapter.j()) {
                                this.j = adapter.j();
                                this.h = -1;
                                this.i = -1;
                            }
                            int i3 = (i2 - size) / 2;
                            if (i3 != 0) {
                                List list = (List) this.a.invoke();
                                if (this.h != iMin) {
                                    this.h = iMin;
                                    Iterator it = gwf.K(list, iMin, -i3).iterator();
                                    while (it.hasNext()) {
                                        long jLongValue = ((Number) it.next()).longValue();
                                        if (zb9Var.a(jLongValue)) {
                                            hashSet.add(Long.valueOf(jLongValue));
                                        }
                                    }
                                }
                                if (this.i != iMax) {
                                    this.i = iMax;
                                    Iterator it2 = gwf.K(list, iMax, i3).iterator();
                                    while (it2.hasNext()) {
                                        long jLongValue2 = ((Number) it2.next()).longValue();
                                        if (zb9Var.a(jLongValue2)) {
                                            hashSet.add(Long.valueOf(jLongValue2));
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if ((!hashSet.isEmpty()) && (qf3Var = this.d) != null) {
                        qf3Var.accept(o23.s0(hashSet));
                    }
                    if (this.g) {
                        return;
                    }
                    udd.q(n, "clear");
                    hashSet.clear();
                    zb9Var.c();
                    zb9Var2.c();
                    return;
                }
                return;
            }
            int i4 = i + 1;
            View childAt = recyclerView.getChildAt(i);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            try {
                Object objT = recyclerView.T(childAt);
                Object obj = objT instanceof tp8 ? (tp8) objT : null;
                if (obj != null) {
                    ao8 ao8Var = (ao8) obj;
                    if (ao8Var.S0) {
                        long j = ao8Var.T0;
                        boolean zA = zb9Var.a(j);
                        if (zA) {
                            hashSet.add(Long.valueOf(j));
                        }
                        z2 = z2 || zA;
                        if (z2 && (iH = ((b7c) obj).h()) != -1) {
                            iMin = Math.min(iMin, iH);
                            iMax = Math.max(iMax, iH);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
            i = i4;
        }
    }
}
