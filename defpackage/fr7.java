package defpackage;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

/* loaded from: classes2.dex */
public final class fr7 {
    public LinkedList a;
    public WeakReference b;

    public final void a(er7 er7Var) {
        Iterator itDescendingIterator;
        Iterator itDescendingIterator2;
        Set set;
        LinkedList linkedList = this.a;
        if (linkedList == null || (itDescendingIterator = linkedList.descendingIterator()) == null) {
            return;
        }
        er7 er7Var2 = null;
        er7 er7Var3 = null;
        while (itDescendingIterator.hasNext()) {
            er7 er7Var4 = (er7) ((WeakReference) itDescendingIterator.next()).get();
            if (er7Var4 == null) {
                itDescendingIterator.remove();
            } else {
                if (er7Var3 == null) {
                    er7Var3 = er7Var4;
                }
                if (er7Var4 == er7Var) {
                    if (er7Var3 == er7Var && (set = er7Var.a) != null) {
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            ((cr7) it.next()).d();
                        }
                    }
                    itDescendingIterator.remove();
                }
            }
        }
        WeakReference weakReference = this.b;
        er7 er7Var5 = weakReference != null ? (er7) weakReference.get() : null;
        if (er7Var5 != null) {
            er7Var2 = er7Var5;
        } else {
            LinkedList linkedList2 = this.a;
            if (linkedList2 != null && (itDescendingIterator2 = linkedList2.descendingIterator()) != null) {
                while (itDescendingIterator2.hasNext() && (er7Var2 = (er7) ((WeakReference) itDescendingIterator2.next()).get()) == null) {
                    itDescendingIterator2.remove();
                }
            }
        }
        if (er7Var2 != null) {
            er7Var2.a();
        }
    }

    public final void b(er7 er7Var) {
        WeakReference weakReference;
        Set set;
        LinkedList linkedList = this.a;
        if (linkedList == null) {
            this.a = new LinkedList();
            weakReference = null;
        } else {
            Iterator itDescendingIterator = linkedList.descendingIterator();
            if (itDescendingIterator == null) {
                return;
            }
            weakReference = null;
            er7 er7Var2 = null;
            while (itDescendingIterator.hasNext()) {
                WeakReference weakReference2 = (WeakReference) itDescendingIterator.next();
                er7 er7Var3 = (er7) weakReference2.get();
                if (er7Var3 == null) {
                    itDescendingIterator.remove();
                } else {
                    if (er7Var2 == null) {
                        if (er7Var3 != er7Var && (set = er7Var3.a) != null) {
                            Iterator it = set.iterator();
                            while (it.hasNext()) {
                                ((cr7) it.next()).d();
                            }
                        }
                        er7Var2 = er7Var3;
                    }
                    if (er7Var3 == er7Var) {
                        itDescendingIterator.remove();
                        weakReference = weakReference2;
                    }
                }
            }
        }
        if (weakReference == null) {
            weakReference = new WeakReference(er7Var);
        }
        LinkedList linkedList2 = this.a;
        if (linkedList2 != null) {
            linkedList2.add(weakReference);
        }
        WeakReference weakReference3 = this.b;
        er7 er7Var4 = weakReference3 != null ? (er7) weakReference3.get() : null;
        if (er7Var4 == null || er7Var == er7Var4) {
            er7Var.a();
        } else {
            er7Var4.a();
        }
    }
}
