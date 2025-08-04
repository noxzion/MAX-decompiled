package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class kt6 extends zs6 implements NavigableMap {
    public static final og9 w0;
    public static final kt6 x0;
    public final transient l8c X;
    public final transient ws6 Y;
    public final transient kt6 Z;

    static {
        og9 og9Var = og9.a;
        w0 = og9Var;
        l8c l8cVarN = lt6.n(og9Var);
        po5 po5Var = ws6.b;
        x0 = new kt6(l8cVarN, e8c.X, null);
    }

    public kt6(l8c l8cVar, ws6 ws6Var, kt6 kt6Var) {
        this.X = l8cVar;
        this.Y = ws6Var;
        this.Z = kt6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static kt6 k(TreeMap treeMap) {
        Comparator comparator = treeMap.comparator();
        int i = 1;
        og9 og9Var = w0;
        boolean zEquals = comparator == null ? true : og9Var.equals(comparator);
        Set setEntrySet = treeMap.entrySet();
        Map.Entry[] entryArr = zs6.o;
        if (!(setEntrySet instanceof Collection)) {
            Iterator it = setEntrySet.iterator();
            ArrayList arrayList = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            setEntrySet = arrayList;
        }
        Map.Entry[] entryArr2 = (Map.Entry[]) setEntrySet.toArray(entryArr);
        int length = entryArr2.length;
        if (length == 0) {
            return l(og9Var);
        }
        if (length == 1) {
            Map.Entry entry = entryArr2[0];
            Objects.requireNonNull(entry);
            Object key = entry.getKey();
            Object value = entry.getValue();
            e8c e8cVarN = ws6.n(key);
            og9Var.getClass();
            return new kt6(new l8c(e8cVarN, og9Var), ws6.n(value), null);
        }
        Object[] objArr = new Object[length];
        Object[] objArr2 = new Object[length];
        if (zEquals) {
            for (int i2 = 0; i2 < length; i2++) {
                Map.Entry entry2 = entryArr2[i2];
                Objects.requireNonNull(entry2);
                Object key2 = entry2.getKey();
                Object value2 = entry2.getValue();
                ete.j(key2, value2);
                objArr[i2] = key2;
                objArr2[i2] = value2;
            }
        } else {
            Arrays.sort(entryArr2, 0, length, new h63(og9Var, 1));
            Map.Entry entry3 = entryArr2[0];
            Objects.requireNonNull(entry3);
            Object key3 = entry3.getKey();
            objArr[0] = key3;
            Object value3 = entry3.getValue();
            objArr2[0] = value3;
            ete.j(objArr[0], value3);
            while (i < length) {
                Map.Entry entry4 = entryArr2[i - 1];
                Objects.requireNonNull(entry4);
                Map.Entry entry5 = entryArr2[i];
                Objects.requireNonNull(entry5);
                Object key4 = entry5.getKey();
                Object value4 = entry5.getValue();
                ete.j(key4, value4);
                objArr[i] = key4;
                objArr2[i] = value4;
                if (og9Var.compare(key3, key4) == 0) {
                    throw new IllegalArgumentException("Multiple entries with same key: " + entry4 + " and " + entry5);
                }
                i++;
                key3 = key4;
            }
        }
        return new kt6(new l8c(ws6.h(length, objArr), og9Var), ws6.h(length, objArr2), null);
    }

    public static kt6 l(Comparator comparator) {
        return og9.a.equals(comparator) ? x0 : new kt6(lt6.n(comparator), e8c.X, null);
    }

    public static kt6 o() {
        return x0;
    }

    @Override // defpackage.zs6
    public final gt6 c() {
        if (!isEmpty()) {
            return new jt6(this);
        }
        int i = gt6.c;
        return k8c.y0;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry ceilingEntry(Object obj) {
        return tailMap(obj, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    public final Object ceilingKey(Object obj) {
        Map.Entry entryCeilingEntry = ceilingEntry(obj);
        if (entryCeilingEntry == null) {
            return null;
        }
        return entryCeilingEntry.getKey();
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return this.X.o;
    }

    @Override // defpackage.zs6
    public final gt6 d() {
        throw new AssertionError("should never be called");
    }

    @Override // java.util.NavigableMap
    public final NavigableSet descendingKeySet() {
        return this.X.descendingSet();
    }

    @Override // java.util.NavigableMap
    public final NavigableMap descendingMap() {
        kt6 kt6Var = this.Z;
        if (kt6Var != null) {
            return kt6Var;
        }
        boolean zIsEmpty = isEmpty();
        l8c l8cVar = this.X;
        return zIsEmpty ? l(kga.a(l8cVar.o).b()) : new kt6((l8c) l8cVar.descendingSet(), this.Y.q(), this);
    }

    @Override // defpackage.zs6
    public final ns6 e() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.zs6, java.util.Map, java.util.SortedMap
    public final Set entrySet() {
        return super.entrySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) super.entrySet().a().get(0);
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return this.X.first();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry floorEntry(Object obj) {
        return headMap(obj, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    public final Object floorKey(Object obj) {
        Map.Entry entryFloorEntry = floorEntry(obj);
        if (entryFloorEntry == null) {
            return null;
        }
        return entryFloorEntry.getKey();
    }

    @Override // defpackage.zs6
    public final boolean g() {
        return this.X.Y.f() || this.Y.f();
    }

    @Override // defpackage.zs6, java.util.Map
    public final Object get(Object obj) {
        int iIndexOf = this.X.indexOf(obj);
        if (iIndexOf == -1) {
            return null;
        }
        return this.Y.get(iIndexOf);
    }

    @Override // defpackage.zs6
    /* renamed from: h */
    public final gt6 keySet() {
        return this.X;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry higherEntry(Object obj) {
        return tailMap(obj, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    public final Object higherKey(Object obj) {
        Map.Entry entryHigherEntry = higherEntry(obj);
        if (entryHigherEntry == null) {
            return null;
        }
        return entryHigherEntry.getKey();
    }

    @Override // defpackage.zs6
    /* renamed from: i */
    public final ns6 values() {
        return this.Y;
    }

    @Override // defpackage.zs6, java.util.Map, java.util.SortedMap
    public final Set keySet() {
        return this.X;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) super.entrySet().a().get(this.Y.size() - 1);
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return this.X.last();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lowerEntry(Object obj) {
        return headMap(obj, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    public final Object lowerKey(Object obj) {
        Map.Entry entryLowerEntry = lowerEntry(obj);
        if (entryLowerEntry == null) {
            return null;
        }
        return entryLowerEntry.getKey();
    }

    public final kt6 m(int i, int i2) {
        ws6 ws6Var = this.Y;
        if (i == 0 && i2 == ws6Var.size()) {
            return this;
        }
        l8c l8cVar = this.X;
        return i == i2 ? l(l8cVar.o) : new kt6(l8cVar.p(i, i2), ws6Var.subList(i, i2), null);
    }

    @Override // java.util.NavigableMap
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final kt6 headMap(Object obj, boolean z) {
        obj.getClass();
        return m(0, this.X.q(obj, z));
    }

    @Override // java.util.NavigableMap
    public final NavigableSet navigableKeySet() {
        return this.X;
    }

    @Override // java.util.NavigableMap
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public final kt6 subMap(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.X.o.compare(obj, obj2) <= 0) {
            return headMap(obj2, z2).tailMap(obj, z);
        }
        throw new IllegalArgumentException(n06.x("expected fromKey <= toKey but %s > %s", obj, obj2));
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public final kt6 tailMap(Object obj, boolean z) {
        obj.getClass();
        return m(this.X.r(obj, z), this.Y.size());
    }

    @Override // java.util.Map
    public final int size() {
        return this.Y.size();
    }

    @Override // defpackage.zs6, java.util.Map
    public final Collection values() {
        return this.Y;
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }
}
