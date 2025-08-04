package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class t27 extends ro5 {
    public final /* synthetic */ Iterable a;
    public final /* synthetic */ u1b b;

    public t27(Iterable iterable, u1b u1bVar) {
        this.a = iterable;
        this.b = u1bVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator it = this.a.iterator();
        it.getClass();
        u1b u1bVar = this.b;
        u1bVar.getClass();
        return new u27(it, u1bVar);
    }
}
