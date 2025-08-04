package defpackage;

import java.util.Iterator;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class vs6 extends ws6 {
    public final /* synthetic */ ws6 X;
    public final transient int c;
    public final transient int o;

    public vs6(ws6 ws6Var, int i, int i2) {
        this.X = ws6Var;
        this.c = i;
        this.o = i2;
    }

    @Override // defpackage.ns6
    public final Object[] c() {
        return this.X.c();
    }

    @Override // defpackage.ns6
    public final int d() {
        return this.X.e() + this.c + this.o;
    }

    @Override // defpackage.ns6
    public final int e() {
        return this.X.e() + this.c;
    }

    @Override // defpackage.ns6
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        a06.k(i, this.o);
        return this.X.get(i + this.c);
    }

    @Override // defpackage.ws6, defpackage.ns6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // defpackage.ws6, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.ws6, java.util.List
    /* renamed from: s */
    public final ws6 subList(int i, int i2) {
        a06.o(i, i2, this.o);
        int i3 = this.c;
        return this.X.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.o;
    }

    @Override // defpackage.ws6, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
