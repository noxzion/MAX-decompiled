package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

/* loaded from: classes2.dex */
public final /* synthetic */ class esc implements Predicate {
    public final /* synthetic */ int a;
    public final /* synthetic */ List b;
    public final /* synthetic */ Collection c;
    public final /* synthetic */ Collection d;

    public /* synthetic */ esc(List list, Collection collection, Collection collection2, int i) {
        this.a = i;
        this.b = list;
        this.c = collection;
        this.d = collection2;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean zContains;
        switch (this.a) {
            case 0:
                prc prcVar = (prc) obj;
                i22 i22Var = prcVar.o;
                if (i22Var != null) {
                    zContains = ((Set) this.c).contains(Long.valueOf(i22Var.a));
                } else {
                    tf3 tf3Var = prcVar.X;
                    if (tf3Var == null) {
                        return true;
                    }
                    if (ek8.f(this.b, new f00(tf3Var.n(), 27))) {
                        return false;
                    }
                    zContains = ((Set) this.d).contains(Long.valueOf(tf3Var.n()));
                }
                return true ^ zContains;
            default:
                yib yibVar = (yib) obj;
                j22 j22Var = yibVar.a;
                if (j22Var != null) {
                    return ((List) this.c).contains(Long.valueOf(j22Var.a));
                }
                gn3 gn3Var = yibVar.c;
                if (gn3Var == null) {
                    return false;
                }
                uj3 uj3Var = gn3Var.a;
                if (ek8.f(this.b, new f00(uj3Var.a, 27))) {
                    return true;
                }
                return ((List) this.d).contains(Long.valueOf(uj3Var.a));
        }
    }
}
