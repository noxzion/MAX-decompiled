package defpackage;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ng7 implements xi4, yi4 {
    public LinkedList a;
    public volatile boolean b;

    @Override // defpackage.yi4
    public final boolean a(xi4 xi4Var) {
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        LinkedList linkedList = this.a;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.a = linkedList;
                        }
                        linkedList.add(xi4Var);
                        return true;
                    }
                } finally {
                }
            }
        }
        xi4Var.f();
        return false;
    }

    @Override // defpackage.yi4
    public final boolean b(xi4 xi4Var) {
        if (!c(xi4Var)) {
            return false;
        }
        ((ulc) xi4Var).f();
        return true;
    }

    @Override // defpackage.yi4
    public final boolean c(xi4 xi4Var) {
        Objects.requireNonNull(xi4Var, "Disposable item is null");
        if (this.b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return false;
                }
                LinkedList linkedList = this.a;
                if (linkedList != null && linkedList.remove(xi4Var)) {
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return;
                }
                this.b = true;
                LinkedList linkedList = this.a;
                ArrayList arrayList = null;
                this.a = null;
                if (linkedList == null) {
                    return;
                }
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    try {
                        ((xi4) it.next()).f();
                    } catch (Throwable th) {
                        ek8.a0(th);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(th);
                    }
                }
                if (arrayList != null) {
                    if (arrayList.size() != 1) {
                        throw new CompositeException(arrayList);
                    }
                    throw i15.f((Throwable) arrayList.get(0));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.b;
    }
}
