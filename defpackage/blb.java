package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public final class blb implements ls9 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ blb(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void b(Throwable th) {
    }

    private final void c(Throwable th) {
    }

    @Override // defpackage.ls9
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                ((rf3) this.b).accept(obj);
                return;
            case 1:
                ((y5c) this.b).b.v((Boolean) obj);
                return;
            default:
                ua0 ua0Var = (ua0) obj;
                if (ua0Var == null) {
                    throw new IllegalArgumentException("StreamInfo can't be null");
                }
                h2f h2fVar = (h2f) this.b;
                if (h2fVar.v == 3) {
                    return;
                }
                Objects.toString(h2fVar.r);
                ua0Var.toString();
                ua0 ua0Var2 = h2fVar.r;
                h2fVar.r = ua0Var;
                va0 va0Var = h2fVar.g;
                va0Var.getClass();
                int i = ua0Var2.a;
                Set set = ua0.e;
                boolean zContains = set.contains(Integer.valueOf(i));
                int i2 = ua0Var.a;
                if ((!zContains && !set.contains(Integer.valueOf(i2)) && i != i2) || (h2fVar.z && ua0Var2.c != null && ua0Var.c == null)) {
                    h2fVar.N();
                    return;
                }
                int i3 = ua0Var2.a;
                if ((i3 != -1 && i2 == -1) || (i3 == -1 && i2 != -1)) {
                    h2fVar.H(h2fVar.s, ua0Var, va0Var);
                    Object[] objArr = {h2fVar.s.c()};
                    ArrayList arrayList = new ArrayList(1);
                    Object obj2 = objArr[0];
                    Objects.requireNonNull(obj2);
                    arrayList.add(obj2);
                    h2fVar.E(Collections.unmodifiableList(arrayList));
                    h2fVar.q();
                    return;
                }
                if (ua0Var2.b != ua0Var.b) {
                    h2fVar.H(h2fVar.s, ua0Var, va0Var);
                    Object[] objArr2 = {h2fVar.s.c()};
                    ArrayList arrayList2 = new ArrayList(1);
                    Object obj3 = objArr2[0];
                    Objects.requireNonNull(obj3);
                    arrayList2.add(obj3);
                    h2fVar.E(Collections.unmodifiableList(arrayList2));
                    Iterator it = h2fVar.a.iterator();
                    while (it.hasNext()) {
                        ((lye) it.next()).i(h2fVar);
                    }
                    return;
                }
                return;
        }
    }

    @Override // defpackage.ls9
    public final void onError(Throwable th) {
        switch (this.a) {
            case 1:
                k96 k96Var = ((y5c) this.b).b;
                k96Var.getClass();
                k96Var.v(new ta0(th));
                break;
        }
    }
}
