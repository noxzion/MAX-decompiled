package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class e8c extends ws6 {
    public static final e8c X = new e8c(0, new Object[0]);
    public final transient Object[] c;
    public final transient int o;

    public e8c(int i, Object[] objArr) {
        this.c = objArr;
        this.o = i;
    }

    @Override // defpackage.ws6, defpackage.ns6
    public final int b(int i, Object[] objArr) {
        Object[] objArr2 = this.c;
        int i2 = this.o;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // defpackage.ns6
    public final Object[] c() {
        return this.c;
    }

    @Override // defpackage.ns6
    public final int d() {
        return this.o;
    }

    @Override // defpackage.ns6
    public final int e() {
        return 0;
    }

    @Override // defpackage.ns6
    public final boolean f() {
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        a06.k(i, this.o);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.o;
    }
}
