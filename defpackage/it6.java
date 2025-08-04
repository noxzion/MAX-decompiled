package defpackage;

import java.util.AbstractMap;

/* loaded from: classes.dex */
public final class it6 extends ws6 {
    public final /* synthetic */ jt6 c;

    public it6(jt6 jt6Var) {
        this.c = jt6Var;
    }

    @Override // defpackage.ns6
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        jt6 jt6Var = this.c;
        return new AbstractMap.SimpleImmutableEntry(jt6Var.o.X.a().get(i), jt6Var.o.Y.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.o.Y.size();
    }
}
