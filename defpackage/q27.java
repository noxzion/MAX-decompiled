package defpackage;

import java.util.Iterator;
import ru.ok.android.externcalls.sdk.u;

/* loaded from: classes2.dex */
public final class q27 implements Iterator {
    public final /* synthetic */ Iterator a;
    public final /* synthetic */ r27 b;

    public q27(r27 r27Var, Iterator it) {
        this.b = r27Var;
        this.a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        u uVar = (u) this.b.c;
        Object next = this.a.next();
        uVar.getClass();
        return u.a(next);
    }
}
