package defpackage;

import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* loaded from: classes.dex */
public abstract class lt6 extends gt6 implements NavigableSet, sld {
    public transient lt6 X;
    public final transient Comparator o;

    public lt6(Comparator comparator) {
        this.o = comparator;
    }

    public static l8c n(Comparator comparator) {
        return og9.a.equals(comparator) ? l8c.Z : new l8c(e8c.X, comparator);
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return this.o;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        l8c l8cVar = (l8c) this;
        return l8cVar.p(0, l8cVar.q(obj, z));
    }

    @Override // java.util.NavigableSet
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final lt6 descendingSet() {
        lt6 lt6VarN = this.X;
        if (lt6VarN == null) {
            l8c l8cVar = (l8c) this;
            Comparator comparatorReverseOrder = Collections.reverseOrder(l8cVar.o);
            lt6VarN = l8cVar.isEmpty() ? n(comparatorReverseOrder) : new l8c(l8cVar.Y.q(), comparatorReverseOrder);
            this.X = lt6VarN;
            lt6VarN.X = this;
        }
        return lt6VarN;
    }

    @Override // java.util.NavigableSet
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public final l8c subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.o.compare(obj, obj2) > 0) {
            throw new IllegalArgumentException();
        }
        l8c l8cVar = (l8c) this;
        l8c l8cVarP = l8cVar.p(l8cVar.r(obj, z), l8cVar.Y.size());
        return l8cVarP.p(0, l8cVarP.q(obj2, z2));
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        l8c l8cVar = (l8c) this;
        return l8cVar.p(l8cVar.r(obj, z), l8cVar.Y.size());
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        obj.getClass();
        l8c l8cVar = (l8c) this;
        return l8cVar.p(0, l8cVar.q(obj, false));
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        obj.getClass();
        l8c l8cVar = (l8c) this;
        return l8cVar.p(l8cVar.r(obj, true), l8cVar.Y.size());
    }
}
