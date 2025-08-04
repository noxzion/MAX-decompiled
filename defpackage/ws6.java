package defpackage;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public abstract class ws6 extends ns6 implements List, RandomAccess {
    public static final po5 b = new po5(e8c.X, 0);

    public static e8c h(int i, Object[] objArr) {
        return i == 0 ? e8c.X : new e8c(i, objArr);
    }

    public static ts6 i() {
        return new ts6(4);
    }

    public static ws6 j(Collection collection) {
        if (!(collection instanceof ns6)) {
            Object[] array = collection.toArray();
            e07.n(array.length, array);
            return h(array.length, array);
        }
        ws6 ws6VarA = ((ns6) collection).a();
        if (!ws6VarA.f()) {
            return ws6VarA;
        }
        Object[] array2 = ws6VarA.toArray(ns6.a);
        return h(array2.length, array2);
    }

    public static e8c k(Object[] objArr) {
        if (objArr.length == 0) {
            return e8c.X;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        e07.n(objArr2.length, objArr2);
        return h(objArr2.length, objArr2);
    }

    public static e8c m() {
        return e8c.X;
    }

    public static e8c n(Object obj) {
        Object[] objArr = {obj};
        e07.n(1, objArr);
        return h(1, objArr);
    }

    public static e8c o(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        e07.n(2, objArr);
        return h(2, objArr);
    }

    public static e8c p(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        Object[] objArr = {obj, obj2, obj3, obj4, obj5};
        e07.n(5, objArr);
        return h(5, objArr);
    }

    public static e8c r(Comparator comparator, AbstractCollection abstractCollection) {
        comparator.getClass();
        if (!(abstractCollection instanceof Collection)) {
            Iterator it = abstractCollection.iterator();
            ArrayList arrayList = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            abstractCollection = arrayList;
        }
        Object[] array = abstractCollection.toArray();
        e07.n(array.length, array);
        Arrays.sort(array, comparator);
        return h(array.length, array);
    }

    @Override // defpackage.ns6
    public final ws6 a() {
        return this;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.ns6
    public int b(int i, Object[] objArr) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // defpackage.ns6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i = 0; i < size; i++) {
                        if (am7.j(get(i), list.get(i))) {
                        }
                    }
                    return true;
                }
                Iterator it = iterator();
                Iterator it2 = list.iterator();
                while (it.hasNext()) {
                    if (it2.hasNext() && am7.j(it.next(), it2.next())) {
                    }
                }
                return !it2.hasNext();
            }
        }
        return false;
    }

    @Override // defpackage.ns6
    /* renamed from: g */
    public final rue iterator() {
        return listIterator(0);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~(get(i2).hashCode() + (i * 31)));
        }
        return i;
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // defpackage.ns6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final po5 listIterator(int i) {
        a06.n(i, size());
        return isEmpty() ? b : new po5(this, i);
    }

    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    public ws6 q() {
        return size() <= 1 ? this : new us6(this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public ws6 subList(int i, int i2) {
        a06.o(i, i2, size());
        int i3 = i2 - i;
        return i3 == size() ? this : i3 == 0 ? e8c.X : new vs6(this, i, i3);
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }
}
