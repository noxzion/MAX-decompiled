package defpackage;

import android.util.Pair;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class t93 extends f6c {
    public final u93 o;

    public t93(f6c... f6cVarArr) {
        this(s93.c, f6cVarArr);
    }

    public final void C(f6c f6cVar) {
        this.o.a(0, f6cVar);
    }

    public final List D() {
        List listEmptyList;
        ArrayList arrayList = this.o.d;
        if (arrayList.isEmpty()) {
            listEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((zg9) it.next()).c);
            }
            listEmptyList = arrayList2;
        }
        return Collections.unmodifiableList(listEmptyList);
    }

    public final Pair E(int i) {
        u93 u93Var = this.o;
        w wVarF = u93Var.f(i);
        Pair pair = new Pair(((zg9) wVarF.c).c, Integer.valueOf(wVarF.a));
        wVarF.b = false;
        wVarF.c = null;
        wVarF.a = -1;
        u93Var.h = wVarF;
        return pair;
    }

    public final void F(f6c f6cVar) {
        u93 u93Var = this.o;
        int i = u93Var.i(f6cVar);
        if (i == -1) {
            return;
        }
        ArrayList arrayList = u93Var.d;
        zg9 zg9Var = (zg9) arrayList.get(i);
        int iD = u93Var.d(zg9Var);
        arrayList.remove(i);
        ((t93) u93Var.e).a.f(iD, zg9Var.e);
        Iterator it = u93Var.c.iterator();
        while (it.hasNext()) {
            RecyclerView recyclerView = (RecyclerView) ((WeakReference) it.next()).get();
            if (recyclerView != null) {
                f6cVar.u(recyclerView);
            }
        }
        zg9Var.c.B(zg9Var.f);
        zg9Var.a.dispose();
        u93Var.c();
    }

    @Override // defpackage.f6c
    public final int i(f6c f6cVar, b7c b7cVar, int i) {
        u93 u93Var = this.o;
        zg9 zg9Var = (zg9) ((IdentityHashMap) u93Var.g).get(b7cVar);
        if (zg9Var == null) {
            return -1;
        }
        int iD = i - u93Var.d(zg9Var);
        f6c f6cVar2 = zg9Var.c;
        int iJ = f6cVar2.j();
        if (iD >= 0 && iD < iJ) {
            return f6cVar2.i(f6cVar, b7cVar, iD);
        }
        StringBuilder sbI = rf0.i("Detected inconsistent adapter updates. The local position of the view holder maps to ", iD, " which is out of bounds for the adapter with size ", iJ, ".Make sure to immediately call notify methods in your adapter when you change the backing dataviewHolder:");
        sbI.append(b7cVar);
        sbI.append("adapter:");
        sbI.append(f6cVar);
        throw new IllegalStateException(sbI.toString());
    }

    @Override // defpackage.f6c
    public final int j() {
        Iterator it = this.o.d.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((zg9) it.next()).e;
        }
        return i;
    }

    @Override // defpackage.f6c
    public final long k(int i) {
        u93 u93Var = this.o;
        w wVarF = u93Var.f(i);
        zg9 zg9Var = (zg9) wVarF.c;
        long jB = zg9Var.b.b(zg9Var.c.k(wVarF.a));
        wVarF.b = false;
        wVarF.c = null;
        wVarF.a = -1;
        u93Var.h = wVarF;
        return jB;
    }

    @Override // defpackage.f6c
    public final int l(int i) {
        u93 u93Var = this.o;
        w wVarF = u93Var.f(i);
        zg9 zg9Var = (zg9) wVarF.c;
        int iF = zg9Var.a.f(zg9Var.c.l(wVarF.a));
        wVarF.b = false;
        wVarF.c = null;
        wVarF.a = -1;
        u93Var.h = wVarF;
        return iF;
    }

    @Override // defpackage.f6c
    public final void q(RecyclerView recyclerView) {
        u93 u93Var = this.o;
        ArrayList arrayList = u93Var.c;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() == recyclerView) {
                return;
            }
        }
        arrayList.add(new WeakReference(recyclerView));
        Iterator it2 = u93Var.d.iterator();
        while (it2.hasNext()) {
            ((zg9) it2.next()).c.q(recyclerView);
        }
    }

    @Override // defpackage.f6c
    public final void r(b7c b7cVar, int i) {
        u93 u93Var = this.o;
        w wVarF = u93Var.f(i);
        ((IdentityHashMap) u93Var.g).put(b7cVar, (zg9) wVarF.c);
        zg9 zg9Var = (zg9) wVarF.c;
        zg9Var.c.h(b7cVar, wVarF.a);
        wVarF.b = false;
        wVarF.c = null;
        wVarF.a = -1;
        u93Var.h = wVarF;
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        zg9 zg9VarA = ((icf) this.o.f).a(i);
        return zg9VarA.c.t(viewGroup, zg9VarA.a.c(i));
    }

    @Override // defpackage.f6c
    public final void u(RecyclerView recyclerView) {
        u93 u93Var = this.o;
        ArrayList arrayList = u93Var.c;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            WeakReference weakReference = (WeakReference) arrayList.get(size);
            if (weakReference.get() == null) {
                arrayList.remove(size);
            } else if (weakReference.get() == recyclerView) {
                arrayList.remove(size);
                break;
            }
            size--;
        }
        Iterator it = u93Var.d.iterator();
        while (it.hasNext()) {
            ((zg9) it.next()).c.u(recyclerView);
        }
    }

    @Override // defpackage.f6c
    public final boolean v(b7c b7cVar) {
        u93 u93Var = this.o;
        IdentityHashMap identityHashMap = (IdentityHashMap) u93Var.g;
        zg9 zg9Var = (zg9) identityHashMap.get(b7cVar);
        if (zg9Var != null) {
            boolean zV = zg9Var.c.v(b7cVar);
            identityHashMap.remove(b7cVar);
            return zV;
        }
        throw new IllegalStateException("Cannot find wrapper for " + b7cVar + ", seems like it is not bound by this adapter: " + u93Var);
    }

    @Override // defpackage.f6c
    public final void w(b7c b7cVar) {
        this.o.g(b7cVar).c.w(b7cVar);
    }

    @Override // defpackage.f6c
    public final void x(b7c b7cVar) {
        this.o.g(b7cVar).c.x(b7cVar);
    }

    @Override // defpackage.f6c
    public final void y(b7c b7cVar) {
        u93 u93Var = this.o;
        IdentityHashMap identityHashMap = (IdentityHashMap) u93Var.g;
        zg9 zg9Var = (zg9) identityHashMap.get(b7cVar);
        if (zg9Var != null) {
            zg9Var.c.y(b7cVar);
            identityHashMap.remove(b7cVar);
        } else {
            throw new IllegalStateException("Cannot find wrapper for " + b7cVar + ", seems like it is not bound by this adapter: " + u93Var);
        }
    }

    public t93(s93 s93Var, f6c... f6cVarArr) {
        List<f6c> listAsList = Arrays.asList(f6cVarArr);
        this.o = new u93(this, s93Var);
        for (f6c f6cVar : listAsList) {
            u93 u93Var = this.o;
            u93Var.a(u93Var.d.size(), f6cVar);
        }
        A(this.o.b != 1);
    }
}
