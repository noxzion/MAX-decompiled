package defpackage;

import java.util.Iterator;
import kotlinx.coroutines.internal.Symbol;

/* loaded from: classes.dex */
public final class da3 extends t2 {
    public final i26 a;
    public final /* synthetic */ ea3 b;

    public da3(ea3 ea3Var, i26 i26Var) {
        this.b = ea3Var;
        this.a = i26Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        Symbol symbol = fa3.a;
        throw new UnsupportedOperationException("not implemented");
    }

    @Override // defpackage.t2
    public final int getSize() {
        return this.b.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        ba3 ba3Var = (ba3) ea3.c.get(this.b);
        ba3Var.getClass();
        return new aa3(ba3Var, this.a);
    }
}
