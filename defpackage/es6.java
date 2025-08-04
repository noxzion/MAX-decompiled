package defpackage;

import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class es6 extends n1 implements ot6, uze, Iterable {
    public static final es6 b = new es6(new uze[0]);
    public final uze[] a;

    public es6(uze[] uzeVarArr) {
        this.a = uzeVarArr;
    }

    @Override // defpackage.uze
    public final String a() {
        uze[] uzeVarArr = this.a;
        if (uzeVarArr.length == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        sb.append(uzeVarArr[0].a());
        for (int i = 1; i < uzeVarArr.length; i++) {
            sb.append(",");
            sb.append(uzeVarArr[i].a());
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // defpackage.n1, defpackage.uze
    public final es6 c() {
        return this;
    }

    @Override // defpackage.uze
    public final int e() {
        return 7;
    }

    @Override // defpackage.uze
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uze)) {
            return false;
        }
        uze uzeVar = (uze) obj;
        boolean z = uzeVar instanceof es6;
        uze[] uzeVarArr = this.a;
        if (z) {
            return Arrays.equals(uzeVarArr, ((es6) uzeVar).a);
        }
        int iE = ((n1) uzeVar).e();
        if (iE == 0) {
            throw null;
        }
        if (iE != 7) {
            return false;
        }
        es6 es6VarC = uzeVar.c();
        if (uzeVarArr.length != es6VarC.a.length) {
            return false;
        }
        Iterator it = es6VarC.iterator();
        for (uze uzeVar2 : uzeVarArr) {
            ds6 ds6Var = (ds6) it;
            if (!ds6Var.hasNext() || !uzeVar2.equals(ds6Var.next())) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 1;
        int i = 0;
        while (true) {
            uze[] uzeVarArr = this.a;
            if (i >= uzeVarArr.length) {
                return iHashCode;
            }
            iHashCode = (iHashCode * 31) + uzeVarArr[i].hashCode();
            i++;
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ds6(this.a, 0);
    }

    @Override // defpackage.n1
    /* renamed from: r */
    public final es6 c() {
        return this;
    }

    public final String toString() {
        uze[] uzeVarArr = this.a;
        if (uzeVarArr.length == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        uze uzeVar = uzeVarArr[0];
        if (sxe.g(((n1) uzeVar).e())) {
            sb.append(uzeVar.a());
        } else {
            sb.append(uzeVar.toString());
        }
        for (int i = 1; i < uzeVarArr.length; i++) {
            sb.append(",");
            uze uzeVar2 = uzeVarArr[i];
            if (sxe.g(((n1) uzeVar2).e())) {
                sb.append(uzeVar2.a());
            } else {
                sb.append(uzeVar2.toString());
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
