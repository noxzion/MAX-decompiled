package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class l3g extends k3g {
    public static final l3g X = new l3g(0, new Object[0]);
    public final transient Object[] c;
    public final transient int o;

    public l3g(int i, Object[] objArr) {
        this.c = objArr;
        this.o = i;
    }

    @Override // defpackage.h3g
    public final Object[] a() {
        return this.c;
    }

    @Override // defpackage.h3g
    public final int b() {
        return 0;
    }

    @Override // defpackage.h3g
    public final int c() {
        return this.o;
    }

    @Override // defpackage.h3g
    public final boolean d() {
        return false;
    }

    @Override // defpackage.k3g, defpackage.h3g
    public final int e(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.o;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        fja.F(i, this.o);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.o;
    }
}
