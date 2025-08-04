package defpackage;

/* loaded from: classes.dex */
public final class ejd extends gt6 {
    public final transient Object o;

    public ejd(Object obj) {
        obj.getClass();
        this.o = obj;
    }

    @Override // defpackage.gt6, defpackage.ns6
    public final ws6 a() {
        return ws6.n(this.o);
    }

    @Override // defpackage.ns6
    public final int b(int i, Object[] objArr) {
        objArr[i] = this.o;
        return i + 1;
    }

    @Override // defpackage.ns6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.o.equals(obj);
    }

    @Override // defpackage.ns6
    public final boolean f() {
        return false;
    }

    @Override // defpackage.ns6
    /* renamed from: g */
    public final rue iterator() {
        y27 y27Var = new y27(0);
        y27Var.b = this.o;
        return y27Var;
    }

    @Override // defpackage.gt6, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.o.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.o.toString() + ']';
    }
}
