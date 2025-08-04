package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class y53 extends AbstractSet {
    public final /* synthetic */ int a;
    public final /* synthetic */ b63 b;

    public /* synthetic */ y53(b63 b63Var, int i) {
        this.a = i;
        this.b = b63Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.a) {
            case 0:
                this.b.clear();
                break;
            default:
                this.b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.a) {
            case 0:
                b63 b63Var = this.b;
                Map mapB = b63Var.b();
                if (mapB != null) {
                    return mapB.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iD = b63Var.d(entry.getKey());
                    if (iD != -1 && am7.j(b63Var.j()[iD], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.b.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                b63 b63Var = this.b;
                Map mapB = b63Var.b();
                return mapB != null ? mapB.entrySet().iterator() : new x53(b63Var, 1);
            default:
                b63 b63Var2 = this.b;
                Map mapB2 = b63Var2.b();
                return mapB2 != null ? mapB2.keySet().iterator() : new x53(b63Var2, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.a) {
            case 0:
                b63 b63Var = this.b;
                Map mapB = b63Var.b();
                if (mapB != null) {
                    return mapB.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!b63Var.f()) {
                        int iC = b63Var.c();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = b63Var.a;
                        Objects.requireNonNull(obj2);
                        int iM = lp.M(key, value, iC, obj2, b63Var.h(), b63Var.i(), b63Var.j());
                        if (iM != -1) {
                            b63Var.e(iM, iC);
                            b63Var.Y--;
                            b63Var.X += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                b63 b63Var2 = this.b;
                Map mapB2 = b63Var2.b();
                return mapB2 != null ? mapB2.keySet().remove(obj) : b63Var2.g(obj) != b63.y0;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.a) {
        }
        return this.b.size();
    }
}
