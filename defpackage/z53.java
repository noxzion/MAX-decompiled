package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class z53 implements Iterator {
    public int a;
    public int b;
    public int c;
    public final /* synthetic */ b63 o;

    public z53(b63 b63Var) {
        this.o = b63Var;
        this.a = b63Var.X;
        this.b = b63Var.isEmpty() ? -1 : 0;
        this.c = -1;
    }

    public abstract Object a(int i);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        b63 b63Var = this.o;
        if (b63Var.X != this.a) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.b;
        this.c = i;
        Object objA = a(i);
        int i2 = this.b + 1;
        if (i2 >= b63Var.Y) {
            i2 = -1;
        }
        this.b = i2;
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        b63 b63Var = this.o;
        int i = b63Var.X;
        int i2 = this.a;
        if (i != i2) {
            throw new ConcurrentModificationException();
        }
        int i3 = this.c;
        if (i3 < 0) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
        this.a = i2 + 32;
        b63Var.remove(b63Var.i()[i3]);
        this.b--;
        this.c = -1;
    }
}
