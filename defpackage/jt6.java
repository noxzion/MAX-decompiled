package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public final class jt6 extends gt6 {
    public final /* synthetic */ kt6 o;

    public jt6(kt6 kt6Var) {
        this.o = kt6Var;
    }

    @Override // defpackage.ns6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.o.get(entry.getKey());
        return obj2 != null && obj2.equals(entry.getValue());
    }

    @Override // defpackage.ns6
    public final boolean f() {
        return this.o.g();
    }

    @Override // defpackage.ns6
    /* renamed from: g */
    public final rue iterator() {
        return a().listIterator(0);
    }

    @Override // defpackage.gt6, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.o.hashCode();
    }

    @Override // defpackage.gt6
    public final ws6 k() {
        return new it6(this);
    }

    @Override // defpackage.gt6
    public final boolean l() {
        this.o.getClass();
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.o.Y.size();
    }
}
