package defpackage;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.facebook.imagepipeline.memory.BasePool$PoolSizeViolationException;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class hi0 implements e0b {
    public final Set X;
    public final boolean Y;
    public final ms Z;
    public final Class a = getClass();
    public final ll8 b;
    public final h0b c;
    public final SparseArray o;
    public final ms w0;
    public final i0b x0;
    public boolean y0;

    public hi0(ll8 ll8Var, h0b h0bVar, i0b i0bVar) {
        ll8Var.getClass();
        this.b = ll8Var;
        h0bVar.getClass();
        this.c = h0bVar;
        i0bVar.getClass();
        this.x0 = i0bVar;
        SparseArray sparseArray = new SparseArray();
        this.o = sparseArray;
        SparseIntArray sparseIntArray = new SparseIntArray(0);
        synchronized (this) {
            try {
                sparseArray.clear();
                SparseIntArray sparseIntArray2 = h0bVar.c;
                if (sparseIntArray2 != null) {
                    for (int i = 0; i < sparseIntArray2.size(); i++) {
                        int iKeyAt = sparseIntArray2.keyAt(i);
                        int iValueAt = sparseIntArray2.valueAt(i);
                        int i2 = sparseIntArray.get(iKeyAt, 0);
                        SparseArray sparseArray2 = this.o;
                        int iH = h(iKeyAt);
                        this.c.getClass();
                        sparseArray2.put(iKeyAt, new kr0(iH, iValueAt, i2));
                    }
                    this.Y = false;
                } else {
                    this.Y = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.X = Collections.newSetFromMap(new IdentityHashMap());
        this.w0 = new ms(1);
        this.Z = new ms(1);
    }

    public abstract Object a(int i);

    public final synchronized boolean b(int i) {
        if (this.y0) {
            return true;
        }
        h0b h0bVar = this.c;
        int i2 = h0bVar.a;
        int i3 = this.Z.c;
        if (i > i2 - i3) {
            this.x0.getClass();
            return false;
        }
        int i4 = h0bVar.b;
        if (i > i4 - (i3 + this.w0.c)) {
            n(i4 - i);
        }
        if (i <= i2 - (this.Z.c + this.w0.c)) {
            return true;
        }
        this.x0.getClass();
        return false;
    }

    public abstract void c(Object obj);

    public final synchronized kr0 d(int i) {
        try {
            kr0 kr0Var = (kr0) this.o.get(i);
            if (kr0Var == null && this.Y) {
                if (m75.a.i(2)) {
                    m75.d(this.a, Integer.valueOf(i), "creating new bucket %s");
                }
                kr0 kr0VarM = m(i);
                this.o.put(i, kr0VarM);
                return kr0VarM;
            }
            return kr0Var;
        } finally {
        }
    }

    public abstract int e(int i);

    public abstract int f(Object obj);

    /* JADX WARN: Removed duplicated region for block: B:25:0x0096  */
    @Override // defpackage.nbc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(java.lang.Object r8) {
        /*
            r7 = this;
            r8.getClass()
            int r0 = r7.f(r8)
            int r1 = r7.h(r0)
            monitor-enter(r7)
            monitor-enter(r7)     // Catch: java.lang.Throwable -> L3f
            android.util.SparseArray r2 = r7.o     // Catch: java.lang.Throwable -> Ld4
            java.lang.Object r2 = r2.get(r0)     // Catch: java.lang.Throwable -> Ld4
            kr0 r2 = (defpackage.kr0) r2     // Catch: java.lang.Throwable -> Ld4
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L3f
            java.util.Set r3 = r7.X     // Catch: java.lang.Throwable -> L3f
            boolean r3 = r3.remove(r8)     // Catch: java.lang.Throwable -> L3f
            if (r3 != 0) goto L42
            java.lang.Class r1 = r7.a     // Catch: java.lang.Throwable -> L3f
            java.lang.String r2 = "release (free, value unrecognized) (object, size) = (%x, %s)"
            int r3 = java.lang.System.identityHashCode(r8)     // Catch: java.lang.Throwable -> L3f
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L3f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L3f
            java.lang.Object[] r0 = new java.lang.Object[]{r3, r0}     // Catch: java.lang.Throwable -> L3f
            defpackage.m75.b(r1, r2, r0)     // Catch: java.lang.Throwable -> L3f
            r7.c(r8)     // Catch: java.lang.Throwable -> L3f
            i0b r8 = r7.x0     // Catch: java.lang.Throwable -> L3f
            r8.getClass()     // Catch: java.lang.Throwable -> L3f
            goto Lcf
        L3f:
            r8 = move-exception
            goto Ld7
        L42:
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L96
            int r5 = r2.e     // Catch: java.lang.Throwable -> L3f
            java.util.LinkedList r6 = r2.c     // Catch: java.lang.Throwable -> L3f
            int r6 = r6.size()     // Catch: java.lang.Throwable -> L3f
            int r6 = r6 + r5
            int r5 = r2.b     // Catch: java.lang.Throwable -> L3f
            if (r6 <= r5) goto L54
            goto L96
        L54:
            boolean r5 = r7.j()     // Catch: java.lang.Throwable -> L3f
            if (r5 != 0) goto L96
            boolean r5 = r7.k(r8)     // Catch: java.lang.Throwable -> L3f
            if (r5 != 0) goto L61
            goto L96
        L61:
            r2.c(r8)     // Catch: java.lang.Throwable -> L3f
            ms r2 = r7.w0     // Catch: java.lang.Throwable -> L3f
            int r5 = r2.b     // Catch: java.lang.Throwable -> L3f
            int r5 = r5 + r3
            r2.b = r5     // Catch: java.lang.Throwable -> L3f
            int r3 = r2.c     // Catch: java.lang.Throwable -> L3f
            int r3 = r3 + r1
            r2.c = r3     // Catch: java.lang.Throwable -> L3f
            ms r2 = r7.Z     // Catch: java.lang.Throwable -> L3f
            r2.a(r1)     // Catch: java.lang.Throwable -> L3f
            i0b r1 = r7.x0     // Catch: java.lang.Throwable -> L3f
            r1.getClass()     // Catch: java.lang.Throwable -> L3f
            eo7 r1 = defpackage.m75.a     // Catch: java.lang.Throwable -> L3f
            boolean r1 = r1.i(r4)     // Catch: java.lang.Throwable -> L3f
            if (r1 == 0) goto Lcf
            java.lang.Class r1 = r7.a     // Catch: java.lang.Throwable -> L3f
            java.lang.String r2 = "release (reuse) (object, size) = (%x, %s)"
            int r8 = java.lang.System.identityHashCode(r8)     // Catch: java.lang.Throwable -> L3f
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L3f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L3f
            defpackage.m75.e(r1, r2, r8, r0)     // Catch: java.lang.Throwable -> L3f
            goto Lcf
        L96:
            if (r2 == 0) goto La7
            int r5 = r2.e     // Catch: java.lang.Throwable -> L3f
            if (r5 <= 0) goto L9e
            r5 = r3
            goto L9f
        L9e:
            r5 = 0
        L9f:
            defpackage.ez3.o(r5)     // Catch: java.lang.Throwable -> L3f
            int r5 = r2.e     // Catch: java.lang.Throwable -> L3f
            int r5 = r5 - r3
            r2.e = r5     // Catch: java.lang.Throwable -> L3f
        La7:
            eo7 r2 = defpackage.m75.a     // Catch: java.lang.Throwable -> L3f
            boolean r2 = r2.i(r4)     // Catch: java.lang.Throwable -> L3f
            if (r2 == 0) goto Lc2
            java.lang.Class r2 = r7.a     // Catch: java.lang.Throwable -> L3f
            java.lang.String r3 = "release (free) (object, size) = (%x, %s)"
            int r4 = java.lang.System.identityHashCode(r8)     // Catch: java.lang.Throwable -> L3f
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L3f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L3f
            defpackage.m75.e(r2, r3, r4, r0)     // Catch: java.lang.Throwable -> L3f
        Lc2:
            r7.c(r8)     // Catch: java.lang.Throwable -> L3f
            ms r8 = r7.Z     // Catch: java.lang.Throwable -> L3f
            r8.a(r1)     // Catch: java.lang.Throwable -> L3f
            i0b r8 = r7.x0     // Catch: java.lang.Throwable -> L3f
            r8.getClass()     // Catch: java.lang.Throwable -> L3f
        Lcf:
            r7.l()     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L3f
            return
        Ld4:
            r8 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> Ld4
            throw r8     // Catch: java.lang.Throwable -> L3f
        Ld7:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L3f
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi0.g(java.lang.Object):void");
    }

    @Override // defpackage.e0b
    public final Object get(int i) throws Throwable {
        Object objA;
        Object objI;
        synchronized (this) {
            try {
                ez3.o(!j() || this.w0.c == 0);
            } finally {
            }
        }
        int iE = e(i);
        synchronized (this) {
            try {
                kr0 kr0VarD = d(iE);
                if (kr0VarD != null && (objI = i(kr0VarD)) != null) {
                    ez3.o(this.X.add(objI));
                    int iF = f(objI);
                    int iH = h(iF);
                    ms msVar = this.Z;
                    msVar.b++;
                    msVar.c += iH;
                    this.w0.a(iH);
                    this.x0.getClass();
                    l();
                    if (m75.a.i(2)) {
                        m75.e(this.a, "get (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(objI)), Integer.valueOf(iF));
                    }
                    return objI;
                }
                int iH2 = h(iE);
                if (!b(iH2)) {
                    int i2 = this.c.a;
                    int i3 = this.Z.c;
                    int i4 = this.w0.c;
                    StringBuilder sbI = rf0.i("Pool hard cap violation? Hard cap = ", i2, " Used size = ", i3, " Free size = ");
                    sbI.append(i4);
                    sbI.append(" Request size = ");
                    sbI.append(iH2);
                    throw new BasePool$PoolSizeViolationException(sbI.toString());
                }
                ms msVar2 = this.Z;
                msVar2.b++;
                msVar2.c += iH2;
                if (kr0VarD != null) {
                    kr0VarD.e++;
                }
                try {
                    objA = a(iE);
                } catch (Throwable th) {
                    synchronized (this) {
                        this.Z.a(iH2);
                        kr0 kr0VarD2 = d(iE);
                        if (kr0VarD2 != null) {
                            ez3.o(kr0VarD2.e > 0);
                            kr0VarD2.e--;
                        }
                        if (Error.class.isInstance(th)) {
                            throw ((Throwable) Error.class.cast(th));
                        }
                        if (RuntimeException.class.isInstance(th)) {
                            throw ((Throwable) RuntimeException.class.cast(th));
                        }
                        objA = null;
                    }
                }
                synchronized (this) {
                    try {
                        ez3.o(this.X.add(objA));
                        synchronized (this) {
                            if (j()) {
                                n(this.c.b);
                            }
                        }
                        return objA;
                    } finally {
                    }
                }
                this.x0.getClass();
                l();
                if (m75.a.i(2)) {
                    m75.e(this.a, "get (alloc) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(objA)), Integer.valueOf(iE));
                }
                return objA;
            } finally {
            }
        }
    }

    public abstract int h(int i);

    public synchronized Object i(kr0 kr0Var) {
        Object objB;
        objB = kr0Var.b();
        if (objB != null) {
            kr0Var.e++;
        }
        return objB;
    }

    public final synchronized boolean j() {
        boolean z;
        z = this.Z.c + this.w0.c > this.c.b;
        if (z) {
            this.x0.getClass();
        }
        return z;
    }

    public boolean k(Object obj) {
        obj.getClass();
        return true;
    }

    public final void l() {
        if (m75.a.i(2)) {
            Integer numValueOf = Integer.valueOf(this.Z.b);
            int i = this.w0.b;
            if (m75.a.i(2)) {
                eo7 eo7Var = m75.a;
                String simpleName = this.a.getSimpleName();
                new StringBuilder("Used = (").append(numValueOf);
                eo7Var.b(simpleName);
            }
        }
    }

    public kr0 m(int i) {
        int iH = h(i);
        this.c.getClass();
        return new kr0(iH, Integer.MAX_VALUE, 0);
    }

    public final synchronized void n(int i) {
        try {
            int i2 = this.Z.c;
            int i3 = this.w0.c;
            int iMin = Math.min((i2 + i3) - i, i3);
            if (iMin <= 0) {
                return;
            }
            if (m75.a.i(2)) {
                m75.f(this.a, "trimToSize: TargetSize = %d; Initial Size = %d; Bytes to free = %d", Integer.valueOf(i), Integer.valueOf(this.Z.c + this.w0.c), Integer.valueOf(iMin));
            }
            l();
            for (int i4 = 0; i4 < this.o.size() && iMin > 0; i4++) {
                kr0 kr0Var = (kr0) this.o.valueAt(i4);
                kr0Var.getClass();
                while (iMin > 0) {
                    Object objB = kr0Var.b();
                    if (objB == null) {
                        break;
                    }
                    c(objB);
                    int i5 = kr0Var.a;
                    iMin -= i5;
                    this.w0.a(i5);
                }
            }
            l();
            if (m75.a.i(2)) {
                m75.e(this.a, "trimToSize: TargetSize = %d; Final Size = %d", Integer.valueOf(i), Integer.valueOf(this.Z.c + this.w0.c));
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
