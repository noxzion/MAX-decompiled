package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class pc7 {
    public AtomicReference a = new AtomicReference(null);
    public final boolean b = true;
    public q85 c = new q85();
    public ob7 d;
    public final WeakReference e;
    public int f;
    public boolean g;
    public boolean h;
    public final ArrayList i;
    public final grd j;

    public pc7(nc7 nc7Var) {
        ob7 ob7Var = ob7.b;
        this.d = ob7Var;
        this.i = new ArrayList();
        this.e = new WeakReference(nc7Var);
        this.j = hrd.a(ob7Var);
    }

    public final void a(jc7 jc7Var) {
        dc7 z84Var;
        nc7 nc7Var;
        ArrayList arrayList = this.i;
        int i = 2;
        c("addObserver");
        ob7 ob7Var = this.d;
        ob7 ob7Var2 = ob7.a;
        if (ob7Var != ob7Var2) {
            ob7Var2 = ob7.b;
        }
        oc7 oc7Var = new oc7();
        HashMap map = rc7.a;
        boolean z = jc7Var instanceof dc7;
        boolean z2 = jc7Var instanceof x84;
        Object obj = null;
        if (z && z2) {
            z84Var = new z84((x84) jc7Var, i, (dc7) jc7Var);
        } else if (z2) {
            z84Var = new z84((x84) jc7Var, i, obj);
        } else if (z) {
            z84Var = (dc7) jc7Var;
        } else {
            Class<?> cls = jc7Var.getClass();
            if (rc7.b(cls) == 2) {
                List list = (List) rc7.b.get(cls);
                if (list.size() == 1) {
                    rc7.a((Constructor) list.get(0), jc7Var);
                    throw null;
                }
                int size = list.size();
                s66[] s66VarArr = new s66[size];
                if (size > 0) {
                    rc7.a((Constructor) list.get(0), jc7Var);
                    throw null;
                }
                z84Var = new d6c(i, s66VarArr);
            } else {
                z84Var = new z84(jc7Var);
            }
        }
        oc7Var.b = z84Var;
        oc7Var.a = ob7Var2;
        if (((oc7) this.c.b(jc7Var, oc7Var)) == null && (nc7Var = (nc7) this.e.get()) != null) {
            i = (this.f != 0 || this.g) ? 1 : 0;
            ob7 ob7VarB = b(jc7Var);
            this.f++;
            while (oc7Var.a.compareTo(ob7VarB) < 0 && this.c.X.containsKey(jc7Var)) {
                arrayList.add(oc7Var.a);
                lb7 lb7Var = nb7.Companion;
                ob7 ob7Var3 = oc7Var.a;
                lb7Var.getClass();
                int iOrdinal = ob7Var3.ordinal();
                nb7 nb7Var = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? null : nb7.ON_RESUME : nb7.ON_START : nb7.ON_CREATE;
                if (nb7Var == null) {
                    throw new IllegalStateException("no event up from " + oc7Var.a);
                }
                oc7Var.a(nc7Var, nb7Var);
                arrayList.remove(arrayList.size() - 1);
                ob7VarB = b(jc7Var);
            }
            if (i == 0) {
                g();
            }
            this.f--;
        }
    }

    public final ob7 b(jc7 jc7Var) {
        oc7 oc7Var;
        HashMap map = this.c.X;
        fjc fjcVar = map.containsKey(jc7Var) ? ((fjc) map.get(jc7Var)).o : null;
        ob7 ob7Var = (fjcVar == null || (oc7Var = (oc7) fjcVar.b) == null) ? null : oc7Var.a;
        ArrayList arrayList = this.i;
        ob7 ob7Var2 = arrayList.isEmpty() ^ true ? (ob7) rf0.e(arrayList, 1) : null;
        ob7 ob7Var3 = this.d;
        if (ob7Var == null || ob7Var.compareTo(ob7Var3) >= 0) {
            ob7Var = ob7Var3;
        }
        return (ob7Var2 == null || ob7Var2.compareTo(ob7Var) >= 0) ? ob7Var : ob7Var2;
    }

    public final void c(String str) {
        if (this.b) {
            hr.U().j.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(wn6.i("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void d(nb7 nb7Var) {
        c("handleLifecycleEvent");
        e(nb7Var.a());
    }

    public final void e(ob7 ob7Var) {
        ob7 ob7Var2 = this.d;
        if (ob7Var2 == ob7Var) {
            return;
        }
        ob7 ob7Var3 = ob7.b;
        ob7 ob7Var4 = ob7.a;
        if (ob7Var2 == ob7Var3 && ob7Var == ob7Var4) {
            throw new IllegalStateException(("State must be at least CREATED to move to " + ob7Var + ", but was " + this.d + " in component " + this.e.get()).toString());
        }
        this.d = ob7Var;
        if (this.g || this.f != 0) {
            this.h = true;
            return;
        }
        this.g = true;
        g();
        this.g = false;
        if (this.d == ob7Var4) {
            this.c = new q85();
        }
    }

    public final void f(jc7 jc7Var) {
        c("removeObserver");
        this.c.c(jc7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        r11.h = false;
        r11.j.setValue(r11.d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0031, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g() {
        /*
            Method dump skipped, instructions count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc7.g():void");
    }
}
