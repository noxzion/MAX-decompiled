package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class wm8 implements Iterator, z67 {
    public final Iterator a;
    public final Iterator b;
    public final /* synthetic */ ij4 c;

    public wm8(ij4 ij4Var) {
        this.c = ij4Var;
        this.a = ((dyc) ij4Var.c).iterator();
        this.b = ((dyc) ij4Var.b).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext() && this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.c.getClass();
        return new wia(this.a.next(), this.b.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
