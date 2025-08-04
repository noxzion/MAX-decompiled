package defpackage;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class d39 implements nr6, pw5 {
    public final ArrayList A0;
    public final ArrayList B0;
    public boolean X;
    public final nr6 Y;
    public mr6 Z;
    public final Object a;
    public final sw1 b;
    public int c;
    public final ss8 o;
    public Executor w0;
    public final LongSparseArray x0;
    public final LongSparseArray y0;
    public int z0;

    public d39(int i, int i2, int i3, int i4) {
        ud udVar = new ud(ImageReader.newInstance(i, i2, i3, i4));
        this.a = new Object();
        this.b = new sw1(1, this);
        this.c = 0;
        this.o = new ss8(5, this);
        this.X = false;
        this.x0 = new LongSparseArray();
        this.y0 = new LongSparseArray();
        this.B0 = new ArrayList();
        this.Y = udVar;
        this.z0 = 0;
        this.A0 = new ArrayList(l());
    }

    @Override // defpackage.pw5
    public final void a(lr6 lr6Var) {
        synchronized (this.a) {
            b(lr6Var);
        }
    }

    public final void b(lr6 lr6Var) {
        synchronized (this.a) {
            try {
                int iIndexOf = this.A0.indexOf(lr6Var);
                if (iIndexOf >= 0) {
                    this.A0.remove(iIndexOf);
                    int i = this.z0;
                    if (iIndexOf <= i) {
                        this.z0 = i - 1;
                    }
                }
                this.B0.remove(lr6Var);
                if (this.c > 0) {
                    e(this.Y);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.nr6
    public final lr6 c() {
        synchronized (this.a) {
            try {
                if (this.A0.isEmpty()) {
                    return null;
                }
                if (this.z0 >= this.A0.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.A0.size() - 1; i++) {
                    if (!this.B0.contains(this.A0.get(i))) {
                        arrayList.add((lr6) this.A0.get(i));
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((lr6) it.next()).close();
                }
                int size = this.A0.size();
                ArrayList arrayList2 = this.A0;
                this.z0 = size;
                lr6 lr6Var = (lr6) arrayList2.get(size - 1);
                this.B0.add(lr6Var);
                return lr6Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.nr6
    public final void close() {
        synchronized (this.a) {
            try {
                if (this.X) {
                    return;
                }
                Iterator it = new ArrayList(this.A0).iterator();
                while (it.hasNext()) {
                    ((lr6) it.next()).close();
                }
                this.A0.clear();
                this.Y.close();
                this.X = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(c4d c4dVar) {
        mr6 mr6Var;
        Executor executor;
        synchronized (this.a) {
            try {
                if (this.A0.size() < l()) {
                    c4dVar.a(this);
                    this.A0.add(c4dVar);
                    mr6Var = this.Z;
                    executor = this.w0;
                } else {
                    c4dVar.close();
                    mr6Var = null;
                    executor = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (mr6Var != null) {
            if (executor != null) {
                executor.execute(new zo5(this, 27, mr6Var));
            } else {
                mr6Var.f(this);
            }
        }
    }

    public final void e(nr6 nr6Var) {
        lr6 lr6VarN;
        synchronized (this.a) {
            try {
                if (this.X) {
                    return;
                }
                int size = this.y0.size() + this.A0.size();
                if (size >= nr6Var.l()) {
                    return;
                }
                do {
                    try {
                        lr6VarN = nr6Var.n();
                        if (lr6VarN != null) {
                            this.c--;
                            size++;
                            this.y0.put(lr6VarN.getImageInfo().getTimestamp(), lr6VarN);
                            g();
                        }
                    } catch (IllegalStateException unused) {
                        lr6VarN = null;
                    }
                    if (lr6VarN == null || this.c <= 0) {
                        break;
                    }
                } while (size < nr6Var.l());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.nr6
    public final int f() {
        int iF;
        synchronized (this.a) {
            iF = this.Y.f();
        }
        return iF;
    }

    public final void g() {
        synchronized (this.a) {
            try {
                for (int size = this.x0.size() - 1; size >= 0; size--) {
                    pq6 pq6Var = (pq6) this.x0.valueAt(size);
                    long timestamp = pq6Var.getTimestamp();
                    lr6 lr6Var = (lr6) this.y0.get(timestamp);
                    if (lr6Var != null) {
                        this.y0.remove(timestamp);
                        this.x0.removeAt(size);
                        d(new c4d(lr6Var, null, pq6Var));
                    }
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.nr6
    public final int getHeight() {
        int height;
        synchronized (this.a) {
            height = this.Y.getHeight();
        }
        return height;
    }

    @Override // defpackage.nr6
    public final Surface getSurface() {
        Surface surface;
        synchronized (this.a) {
            surface = this.Y.getSurface();
        }
        return surface;
    }

    @Override // defpackage.nr6
    public final int getWidth() {
        int width;
        synchronized (this.a) {
            width = this.Y.getWidth();
        }
        return width;
    }

    @Override // defpackage.nr6
    public final void h() {
        synchronized (this.a) {
            this.Y.h();
            this.Z = null;
            this.w0 = null;
            this.c = 0;
        }
    }

    public final void i() {
        synchronized (this.a) {
            try {
                if (this.y0.size() != 0 && this.x0.size() != 0) {
                    long jKeyAt = this.y0.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.x0.keyAt(0);
                    e07.k(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.y0.size() - 1; size >= 0; size--) {
                            if (this.y0.keyAt(size) < jKeyAt2) {
                                ((lr6) this.y0.valueAt(size)).close();
                                this.y0.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.x0.size() - 1; size2 >= 0; size2--) {
                            if (this.x0.keyAt(size2) < jKeyAt) {
                                this.x0.removeAt(size2);
                            }
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // defpackage.nr6
    public final void j(mr6 mr6Var, Executor executor) {
        synchronized (this.a) {
            mr6Var.getClass();
            this.Z = mr6Var;
            executor.getClass();
            this.w0 = executor;
            this.Y.j(this.o, executor);
        }
    }

    @Override // defpackage.nr6
    public final int l() {
        int iL;
        synchronized (this.a) {
            iL = this.Y.l();
        }
        return iL;
    }

    @Override // defpackage.nr6
    public final lr6 n() {
        synchronized (this.a) {
            try {
                if (this.A0.isEmpty()) {
                    return null;
                }
                if (this.z0 >= this.A0.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = this.A0;
                int i = this.z0;
                this.z0 = i + 1;
                lr6 lr6Var = (lr6) arrayList.get(i);
                this.B0.add(lr6Var);
                return lr6Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
