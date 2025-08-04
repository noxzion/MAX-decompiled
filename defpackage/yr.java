package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class yr extends kgd implements Map {
    public vr X;
    public xr Y;
    public tr o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yr(kgd kgdVar) {
        super(0);
        int i = kgdVar.c;
        b(this.c + i);
        if (this.c != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(kgdVar.f(i2), kgdVar.i(i2));
            }
        } else if (i > 0) {
            cs.P(0, 0, i, kgdVar.a, this.a);
            cs.Q(0, 0, i << 1, kgdVar.b, this.b);
            this.c = i;
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        tr trVar = this.o;
        if (trVar != null) {
            return trVar;
        }
        tr trVar2 = new tr(this);
        this.o = trVar2;
        return trVar2;
    }

    public final boolean j(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean k(Collection collection) {
        int i = this.c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.c;
    }

    @Override // java.util.Map
    public final Set keySet() {
        vr vrVar = this.X;
        if (vrVar != null) {
            return vrVar;
        }
        vr vrVar2 = new vr(this);
        this.X = vrVar2;
        return vrVar2;
    }

    public final boolean l(Collection collection) {
        int i = this.c;
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (!collection.contains(f(i2))) {
                g(i2);
            }
        }
        return i != this.c;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.c);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        xr xrVar = this.Y;
        if (xrVar != null) {
            return xrVar;
        }
        xr xrVar2 = new xr(this);
        this.Y = xrVar2;
        return xrVar2;
    }
}
