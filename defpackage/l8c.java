package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes.dex */
public final class l8c extends lt6 {
    public static final l8c Z;
    public final transient ws6 Y;

    static {
        po5 po5Var = ws6.b;
        Z = new l8c(e8c.X, og9.a);
    }

    public l8c(ws6 ws6Var, Comparator comparator) {
        super(comparator);
        this.Y = ws6Var;
    }

    @Override // defpackage.gt6, defpackage.ns6
    public final ws6 a() {
        return this.Y;
    }

    @Override // defpackage.ns6
    public final int b(int i, Object[] objArr) {
        return this.Y.b(i, objArr);
    }

    @Override // defpackage.ns6
    public final Object[] c() {
        return this.Y.c();
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        int iR = r(obj, true);
        ws6 ws6Var = this.Y;
        if (iR == ws6Var.size()) {
            return null;
        }
        return ws6Var.get(iR);
    }

    @Override // defpackage.ns6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return Collections.binarySearch(this.Y, obj, this.o) >= 0;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        Comparator comparator = this.o;
        if (!oyb.F(collection, comparator) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        rue it = iterator();
        Iterator it2 = collection.iterator();
        o1 o1Var = (o1) it;
        if (!o1Var.hasNext()) {
            return false;
        }
        Object next = it2.next();
        Object next2 = o1Var.next();
        while (true) {
            try {
                int iCompare = comparator.compare(next2, next);
                if (iCompare < 0) {
                    if (!o1Var.hasNext()) {
                        return false;
                    }
                    next2 = o1Var.next();
                } else if (iCompare == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (iCompare > 0) {
                    break;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // defpackage.ns6
    public final int d() {
        return this.Y.d();
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return this.Y.q().listIterator(0);
    }

    @Override // defpackage.ns6
    public final int e() {
        return this.Y.e();
    }

    @Override // defpackage.gt6, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        Object next;
        Object next2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (this.Y.size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        Comparator comparator = this.o;
        if (!oyb.F(set, comparator)) {
            return containsAll(set);
        }
        Iterator it = set.iterator();
        try {
            rue it2 = iterator();
            do {
                o1 o1Var = (o1) it2;
                if (!o1Var.hasNext()) {
                    return true;
                }
                next = o1Var.next();
                next2 = it.next();
                if (next2 == null) {
                    break;
                }
            } while (comparator.compare(next, next2) == 0);
            return false;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // defpackage.ns6
    public final boolean f() {
        return this.Y.f();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.Y.get(0);
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        int iQ = q(obj, true) - 1;
        if (iQ == -1) {
            return null;
        }
        return this.Y.get(iQ);
    }

    @Override // defpackage.ns6
    /* renamed from: g */
    public final rue iterator() {
        return this.Y.listIterator(0);
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        int iR = r(obj, false);
        ws6 ws6Var = this.Y;
        if (iR == ws6Var.size()) {
            return null;
        }
        return ws6Var.get(iR);
    }

    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        try {
            int iBinarySearch = Collections.binarySearch(this.Y, obj, this.o);
            if (iBinarySearch >= 0) {
                return iBinarySearch;
            }
            return -1;
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    @Override // java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.Y.get(r1.size() - 1);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        int iQ = q(obj, false) - 1;
        if (iQ == -1) {
            return null;
        }
        return this.Y.get(iQ);
    }

    public final l8c p(int i, int i2) {
        ws6 ws6Var = this.Y;
        if (i == 0 && i2 == ws6Var.size()) {
            return this;
        }
        Comparator comparator = this.o;
        return i < i2 ? new l8c(ws6Var.subList(i, i2), comparator) : lt6.n(comparator);
    }

    public final int q(Object obj, boolean z) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.Y, obj, this.o);
        return iBinarySearch >= 0 ? z ? iBinarySearch + 1 : iBinarySearch : ~iBinarySearch;
    }

    public final int r(Object obj, boolean z) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.Y, obj, this.o);
        return iBinarySearch >= 0 ? z ? iBinarySearch : iBinarySearch + 1 : ~iBinarySearch;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.Y.size();
    }
}
