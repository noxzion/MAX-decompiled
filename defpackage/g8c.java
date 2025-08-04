package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public final class g8c extends gt6 {
    public final transient Object[] X;
    public final transient int Y;
    public final transient int Z;
    public final transient zs6 o;

    public g8c(zs6 zs6Var, Object[] objArr, int i, int i2) {
        this.o = zs6Var;
        this.X = objArr;
        this.Y = i;
        this.Z = i2;
    }

    @Override // defpackage.ns6
    public final int b(int i, Object[] objArr) {
        return a().b(i, objArr);
    }

    @Override // defpackage.ns6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        return value != null && value.equals(this.o.get(key));
    }

    @Override // defpackage.ns6
    public final boolean f() {
        return true;
    }

    @Override // defpackage.ns6
    /* renamed from: g */
    public final rue iterator() {
        return a().listIterator(0);
    }

    @Override // defpackage.gt6
    public final ws6 k() {
        return new f8c(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.Z;
    }
}
