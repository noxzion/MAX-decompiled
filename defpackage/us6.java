package defpackage;

import java.util.Iterator;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class us6 extends ws6 {
    public final transient ws6 c;

    public us6(ws6 ws6Var) {
        this.c = ws6Var;
    }

    @Override // defpackage.ws6, defpackage.ns6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.c.contains(obj);
    }

    @Override // defpackage.ns6
    public final boolean f() {
        return this.c.f();
    }

    @Override // java.util.List
    public final Object get(int i) {
        ws6 ws6Var = this.c;
        a06.k(i, ws6Var.size());
        return ws6Var.get((ws6Var.size() - 1) - i);
    }

    @Override // defpackage.ws6, java.util.List
    public final int indexOf(Object obj) {
        int iLastIndexOf = this.c.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (r0.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // defpackage.ws6, defpackage.ns6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // defpackage.ws6, java.util.List
    public final int lastIndexOf(Object obj) {
        int iIndexOf = this.c.indexOf(obj);
        if (iIndexOf >= 0) {
            return (r0.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // defpackage.ws6, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.ws6
    public final ws6 q() {
        return this.c;
    }

    @Override // defpackage.ws6, java.util.List
    /* renamed from: s */
    public final ws6 subList(int i, int i2) {
        ws6 ws6Var = this.c;
        a06.o(i, i2, ws6Var.size());
        return ws6Var.subList(ws6Var.size() - i2, ws6Var.size() - i).q();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }

    @Override // defpackage.ws6, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
