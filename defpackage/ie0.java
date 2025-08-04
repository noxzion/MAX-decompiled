package defpackage;

import java.util.ArrayDeque;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class ie0 implements Iterable, z67 {
    public final ArrayDeque a = new ArrayDeque();
    public rgc b;

    public final vgc a() {
        return (vgc) this.a.peek();
    }

    public final vgc b() {
        vgc vgcVar = (vgc) this.a.pop();
        rgc rgcVar = this.b;
        if (rgcVar != null) {
            rgcVar.d();
        }
        vgcVar.a.destroy();
        return vgcVar;
    }

    public final Iterator c() {
        return o23.k0(this.a).iterator();
    }

    public final int getSize() {
        return this.a.size();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new u1(2, this.a.toArray(new vgc[0]));
    }
}
