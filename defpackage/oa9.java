package defpackage;

import android.util.Pair;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public final class oa9 {
    public final Object a;
    public final CopyOnWriteArraySet b = new CopyOnWriteArraySet();
    public Closeable c;
    public float d;
    public int e;
    public ji0 f;
    public g3 g;
    public final /* synthetic */ an0 h;

    public oa9(an0 an0Var, Object obj) {
        this.h = an0Var;
        this.a = obj;
    }

    public static void b(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public final boolean a(ah0 ah0Var, z4b z4bVar) {
        oa9 oa9Var;
        Pair pairCreate = Pair.create(ah0Var, z4bVar);
        synchronized (this) {
            try {
                an0 an0Var = this.h;
                Object obj = this.a;
                synchronized (an0Var) {
                    oa9Var = (oa9) an0Var.a.get(obj);
                }
                if (oa9Var != this) {
                    return false;
                }
                this.b.add(pairCreate);
                ArrayList arrayListK = k();
                ArrayList arrayListL = l();
                ArrayList arrayListJ = j();
                Closeable closeableC = this.c;
                float f = this.d;
                int i = this.e;
                ji0.c(arrayListK);
                ji0.d(arrayListL);
                ji0.b(arrayListJ);
                synchronized (pairCreate) {
                    try {
                        synchronized (this) {
                            if (closeableC != this.c) {
                                closeableC = null;
                            } else if (closeableC != null) {
                                closeableC = this.h.c(closeableC);
                            }
                        }
                        if (closeableC != null) {
                            if (f > 0.0f) {
                                ah0Var.i(f);
                            }
                            ah0Var.g(i, closeableC);
                            b(closeableC);
                        }
                    } catch (Throwable th) {
                        throw th;
                    } finally {
                    }
                }
                ji0 ji0Var = (ji0) z4bVar;
                ji0Var.a(new um6(this, pairCreate, false, 1));
                return true;
            } finally {
            }
        }
    }

    public final synchronized boolean c() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            if (((ji0) ((z4b) ((Pair) it.next()).second)).f()) {
                return true;
            }
        }
        return false;
    }

    public final synchronized boolean d() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            if (!((ji0) ((z4b) ((Pair) it.next()).second)).g()) {
                return false;
            }
        }
        return true;
    }

    public final synchronized u3b e() {
        u3b u3bVar;
        u3b u3bVar2;
        u3bVar = u3b.a;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ji0 ji0Var = (ji0) ((z4b) ((Pair) it.next()).second);
            synchronized (ji0Var) {
                u3bVar2 = ji0Var.w0;
            }
            if (u3bVar.ordinal() <= u3bVar2.ordinal()) {
                u3bVar = u3bVar2;
            }
        }
        return u3bVar;
    }

    public final void f(g3 g3Var, Throwable th) {
        synchronized (this) {
            try {
                if (this.g != g3Var) {
                    return;
                }
                Iterator it = this.b.iterator();
                this.b.clear();
                this.h.e(this.a, this);
                b(this.c);
                this.c = null;
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    synchronized (pair) {
                        try {
                            Object obj = pair.second;
                            ((ji0) ((z4b) obj)).c.d((z4b) obj, this.h.d, th, null);
                            ji0 ji0Var = this.f;
                            if (ji0Var != null) {
                                ((ji0) ((z4b) pair.second)).putExtras(ji0Var.Y);
                            }
                            ((ah0) pair.first).e(th);
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }

    public final void g(g3 g3Var, Closeable closeable, int i) {
        synchronized (this) {
            try {
                if (this.g != g3Var) {
                    return;
                }
                b(this.c);
                this.c = null;
                Iterator it = this.b.iterator();
                int size = this.b.size();
                if (ah0.b(i)) {
                    this.c = this.h.c(closeable);
                    this.e = i;
                } else {
                    this.b.clear();
                    this.h.e(this.a, this);
                }
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    synchronized (pair) {
                        try {
                            if (ah0.a(i)) {
                                Object obj = pair.second;
                                ((ji0) ((z4b) obj)).c.a((z4b) obj, this.h.d, null);
                                ji0 ji0Var = this.f;
                                if (ji0Var != null) {
                                    ((ji0) ((z4b) pair.second)).putExtras(ji0Var.Y);
                                }
                                ((ji0) ((z4b) pair.second)).putExtra(this.h.e, Integer.valueOf(size));
                            }
                            ((ah0) pair.first).g(i, closeable);
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }

    public final void h(g3 g3Var, float f) {
        synchronized (this) {
            try {
                if (this.g != g3Var) {
                    return;
                }
                this.d = f;
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    synchronized (pair) {
                        ((ah0) pair.first).i(f);
                    }
                }
            } finally {
            }
        }
    }

    public final void i(int i) {
        boolean z;
        synchronized (this) {
            try {
                if (!(this.f == null)) {
                    throw new IllegalArgumentException();
                }
                if (!(this.g == null)) {
                    throw new IllegalArgumentException();
                }
                if (this.b.isEmpty()) {
                    this.h.e(this.a, this);
                    return;
                }
                z4b z4bVar = (z4b) ((Pair) this.b.iterator().next()).second;
                ji0 ji0Var = new ji0(((ji0) z4bVar).a, ((ji0) z4bVar).b, null, (wz6) ((ji0) z4bVar).c, ((ji0) z4bVar).o, ((ji0) z4bVar).X, d(), c(), e(), ((ji0) z4bVar).A0);
                this.f = ji0Var;
                ji0Var.putExtras(((ji0) z4bVar).Y);
                if (i == 0) {
                    throw null;
                }
                if (i != 3) {
                    ji0 ji0Var2 = this.f;
                    int iT = hr1.t(i);
                    if (iT == 0) {
                        z = true;
                    } else {
                        if (iT != 1) {
                            if (iT == 2) {
                                throw new IllegalStateException("No boolean equivalent for UNSET");
                            }
                            throw new IllegalStateException("Unrecognized TriState value: ".concat(i != 1 ? i != 2 ? i != 3 ? "null" : "UNSET" : "NO" : "YES"));
                        }
                        z = false;
                    }
                    ji0Var2.putExtra("started_as_prefetch", Boolean.valueOf(z));
                }
                g3 g3Var = new g3(1, this);
                this.g = g3Var;
                this.h.b.a(g3Var, this.f);
            } finally {
            }
        }
    }

    public final synchronized ArrayList j() {
        ji0 ji0Var = this.f;
        ArrayList arrayList = null;
        if (ji0Var == null) {
            return null;
        }
        boolean zC = c();
        synchronized (ji0Var) {
            if (zC != ji0Var.x0) {
                ji0Var.x0 = zC;
                arrayList = new ArrayList(ji0Var.z0);
            }
        }
        return arrayList;
    }

    public final synchronized ArrayList k() {
        ji0 ji0Var = this.f;
        ArrayList arrayList = null;
        if (ji0Var == null) {
            return null;
        }
        boolean zD = d();
        synchronized (ji0Var) {
            if (zD != ji0Var.Z) {
                ji0Var.Z = zD;
                arrayList = new ArrayList(ji0Var.z0);
            }
        }
        return arrayList;
    }

    public final synchronized ArrayList l() {
        ji0 ji0Var = this.f;
        if (ji0Var == null) {
            return null;
        }
        return ji0Var.i(e());
    }
}
