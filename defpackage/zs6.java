package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* loaded from: classes.dex */
public abstract class zs6 implements Map, Serializable {
    public static final Map.Entry[] o = new Map.Entry[0];
    public transient gt6 a;
    public transient gt6 b;
    public transient ns6 c;

    public static jn a() {
        return new jn(4);
    }

    public static zs6 b(Map map) {
        if ((map instanceof zs6) && !(map instanceof SortedMap)) {
            zs6 zs6Var = (zs6) map;
            if (!zs6Var.g()) {
                return zs6Var;
            }
        }
        Set setEntrySet = map.entrySet();
        jn jnVar = new jn(setEntrySet instanceof Collection ? setEntrySet.size() : 4);
        jnVar.L(setEntrySet);
        return jnVar.k();
    }

    public abstract gt6 c();

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public abstract gt6 d();

    public abstract ns6 e();

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return ct0.j(this, obj);
    }

    @Override // java.util.Map, java.util.SortedMap
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public gt6 entrySet() {
        gt6 gt6Var = this.a;
        if (gt6Var != null) {
            return gt6Var;
        }
        gt6 gt6VarC = c();
        this.a = gt6VarC;
        return gt6VarC;
    }

    public abstract boolean g();

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map, java.util.SortedMap
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public gt6 keySet() {
        gt6 gt6Var = this.b;
        if (gt6Var != null) {
            return gt6Var;
        }
        gt6 gt6VarD = d();
        this.b = gt6VarD;
        return gt6VarD;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return gp0.v(entrySet());
    }

    @Override // java.util.Map
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public ns6 values() {
        ns6 ns6Var = this.c;
        if (ns6Var != null) {
            return ns6Var;
        }
        ns6 ns6VarE = e();
        this.c = ns6VarE;
        return ns6VarE;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        ete.l(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(size * 8, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }
}
