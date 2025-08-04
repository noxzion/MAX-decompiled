package defpackage;

import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class ea3 extends s2 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(ea3.class, "_size$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(ea3.class, Object.class, "core$volatile");
    private volatile /* synthetic */ int _size$volatile;
    public final ReferenceQueue a;
    private volatile /* synthetic */ Object core$volatile = new ba3(this, 16);

    public ea3(boolean z) {
        this.a = z ? new ReferenceQueue() : null;
    }

    public final synchronized Object a(Object obj, Object obj2) {
        Object objA;
        ba3 ba3VarB = (ba3) c.get(this);
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ba3.g;
            objA = ba3VarB.a(obj, obj2, null);
            if (objA == fa3.a) {
                ba3VarB = ba3VarB.b();
                c.set(this, ba3VarB);
            }
        }
        return objA;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Iterator it = ((da3) keySet()).iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        ba3 ba3Var = (ba3) c.get(this);
        ba3Var.getClass();
        int iHashCode = (obj.hashCode() * (-1640531527)) >>> ba3Var.b;
        while (true) {
            qe6 qe6Var = (qe6) ba3Var.d.get(iHashCode);
            if (qe6Var == null) {
                return null;
            }
            Object obj2 = qe6Var.get();
            if (obj.equals(obj2)) {
                Object obj3 = ba3Var.e.get(iHashCode);
                if (obj3 instanceof wu7) {
                    obj3 = ((wu7) obj3).a;
                }
                return obj3;
            }
            if (obj2 == null) {
                ba3Var.c(iHashCode);
            }
            if (iHashCode == 0) {
                iHashCode = ba3Var.a;
            }
            iHashCode--;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        ba3 ba3Var = (ba3) c.get(this);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ba3.g;
        Object objA = ba3Var.a(obj, obj2, null);
        if (objA == fa3.a) {
            objA = a(obj, obj2);
        }
        if (objA == null) {
            b.incrementAndGet(this);
        }
        return objA;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        ba3 ba3Var = (ba3) c.get(this);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ba3.g;
        Object objA = ba3Var.a(obj, null, null);
        if (objA == fa3.a) {
            objA = a(obj, null);
        }
        if (objA != null) {
            b.decrementAndGet(this);
        }
        return objA;
    }
}
