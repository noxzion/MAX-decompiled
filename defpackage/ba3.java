package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlinx.coroutines.internal.Symbol;

/* loaded from: classes.dex */
public final class ba3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(ba3.class, "load$volatile");
    public final int a;
    public final int b;
    public final int c;
    public final /* synthetic */ AtomicReferenceArray d;
    public final /* synthetic */ AtomicReferenceArray e;
    public final /* synthetic */ ea3 f;
    private volatile /* synthetic */ int load$volatile;

    public ba3(ea3 ea3Var, int i) {
        this.f = ea3Var;
        this.a = i;
        this.b = Integer.numberOfLeadingZeros(i) + 1;
        this.c = (i * 2) / 3;
        this.d = new AtomicReferenceArray(i);
        this.e = new AtomicReferenceArray(i);
    }

    public final Object a(Object obj, Object obj2, qe6 qe6Var) {
        int i;
        int iHashCode = (obj.hashCode() * (-1640531527)) >>> this.b;
        boolean z = false;
        loop0: while (true) {
            AtomicReferenceArray atomicReferenceArray = this.d;
            qe6 qe6Var2 = (qe6) atomicReferenceArray.get(iHashCode);
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = g;
            if (qe6Var2 == null) {
                if (obj2 != null) {
                    if (!z) {
                        do {
                            i = atomicIntegerFieldUpdater.get(this);
                            if (i >= this.c) {
                                return fa3.a;
                            }
                        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i + 1));
                        z = true;
                    }
                    boolean z2 = z;
                    if (qe6Var == null) {
                        qe6Var = new qe6(obj, this.f.a);
                        obj.hashCode();
                    }
                    qe6 qe6Var3 = qe6Var;
                    while (!atomicReferenceArray.compareAndSet(iHashCode, null, qe6Var3)) {
                        if (atomicReferenceArray.get(iHashCode) != null) {
                            z = z2;
                            qe6Var = qe6Var3;
                        }
                    }
                    break loop0;
                }
                return null;
            }
            Object obj3 = qe6Var2.get();
            if (!obj.equals(obj3)) {
                if (obj3 == null) {
                    c(iHashCode);
                }
                if (iHashCode == 0) {
                    iHashCode = this.a;
                }
                iHashCode--;
            } else if (z) {
                atomicIntegerFieldUpdater.decrementAndGet(this);
            }
        }
        while (true) {
            AtomicReferenceArray atomicReferenceArray2 = this.e;
            Object obj4 = atomicReferenceArray2.get(iHashCode);
            if (obj4 instanceof wu7) {
                return fa3.a;
            }
            while (!atomicReferenceArray2.compareAndSet(iHashCode, obj4, obj2)) {
                if (atomicReferenceArray2.get(iHashCode) != obj4) {
                    break;
                }
            }
            return obj4;
        }
    }

    public final ba3 b() {
        int i;
        Object obj;
        wu7 wu7Var;
        while (true) {
            ea3 ea3Var = this.f;
            int size = ea3Var.size();
            if (size < 4) {
                size = 4;
            }
            ba3 ba3Var = new ba3(ea3Var, Integer.highestOneBit(size) * 4);
            while (i < this.a) {
                qe6 qe6Var = (qe6) this.d.get(i);
                Object obj2 = qe6Var != null ? qe6Var.get() : null;
                if (qe6Var != null && obj2 == null) {
                    c(i);
                }
                while (true) {
                    AtomicReferenceArray atomicReferenceArray = this.e;
                    obj = atomicReferenceArray.get(i);
                    if (!(obj instanceof wu7)) {
                        if (obj == null) {
                            wu7Var = fa3.b;
                        } else {
                            Symbol symbol = fa3.a;
                            wu7Var = obj.equals(Boolean.TRUE) ? fa3.c : new wu7(obj);
                        }
                        while (!atomicReferenceArray.compareAndSet(i, obj, wu7Var)) {
                            if (atomicReferenceArray.get(i) != obj) {
                                break;
                            }
                        }
                        break;
                    }
                    obj = ((wu7) obj).a;
                    break;
                }
                i = (obj2 == null || obj == null || ba3Var.a(obj2, obj, qe6Var) != fa3.a) ? i + 1 : 0;
            }
            return ba3Var;
        }
    }

    public final void c(int i) {
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.e;
            Object obj = atomicReferenceArray.get(i);
            if (obj == null || (obj instanceof wu7)) {
                return;
            }
            while (!atomicReferenceArray.compareAndSet(i, obj, null)) {
                if (atomicReferenceArray.get(i) != obj) {
                    break;
                }
            }
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ea3.b;
            ea3 ea3Var = this.f;
            ea3Var.getClass();
            ea3.b.decrementAndGet(ea3Var);
            return;
        }
    }
}
