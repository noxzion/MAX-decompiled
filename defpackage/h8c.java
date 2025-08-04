package defpackage;

/* loaded from: classes.dex */
public final class h8c extends gt6 {
    public final transient ws6 X;
    public final transient zs6 o;

    public h8c(zs6 zs6Var, i8c i8cVar) {
        this.o = zs6Var;
        this.X = i8cVar;
    }

    @Override // defpackage.gt6, defpackage.ns6
    public final ws6 a() {
        return this.X;
    }

    @Override // defpackage.ns6
    public final int b(int i, Object[] objArr) {
        return this.X.b(i, objArr);
    }

    @Override // defpackage.ns6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.o.get(obj) != null;
    }

    @Override // defpackage.ns6
    public final boolean f() {
        return true;
    }

    @Override // defpackage.ns6
    /* renamed from: g */
    public final rue iterator() {
        return this.X.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.o.size();
    }
}
