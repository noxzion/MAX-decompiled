package defpackage;

/* loaded from: classes2.dex */
public final class ct6 extends n1 implements ot6, uze {
    public static final ct6 b = new ct6(new uze[0]);
    public final uze[] a;

    public ct6(uze[] uzeVarArr) {
        this.a = uzeVarArr;
    }

    public static void x(StringBuilder sb, uze uzeVar) {
        if (sxe.g(((n1) uzeVar).e())) {
            sb.append(uzeVar.a());
        } else {
            sb.append(uzeVar.toString());
        }
    }

    @Override // defpackage.uze
    public final String a() {
        uze[] uzeVarArr = this.a;
        if (uzeVarArr.length == 0) {
            return "{}";
        }
        StringBuilder sbL = hr1.l("{");
        uze uzeVar = uzeVarArr[0];
        if (sxe.g(((n1) uzeVar).e())) {
            sbL.append(uzeVar.a());
        } else {
            m1.x(sbL, uzeVar.toString());
        }
        sbL.append(":");
        sbL.append(uzeVarArr[1].a());
        for (int i = 2; i < uzeVarArr.length; i += 2) {
            sbL.append(",");
            uze uzeVar2 = uzeVarArr[i];
            if (sxe.g(((n1) uzeVar2).e())) {
                sbL.append(uzeVar2.a());
            } else {
                m1.x(sbL, uzeVar2.toString());
            }
            sbL.append(":");
            sbL.append(uzeVarArr[i + 1].a());
        }
        sbL.append("}");
        return sbL.toString();
    }

    @Override // defpackage.uze
    public final int e() {
        return 8;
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
        int iE = ((n1) uzeVar).e();
        if (iE == 0) {
            throw null;
        }
        if (iE != 8) {
            return false;
        }
        ct6 ct6VarG = uzeVar.g();
        bt6 bt6Var = new bt6(this.a);
        ct6VarG.getClass();
        return bt6Var.equals(new bt6(ct6VarG.a));
    }

    @Override // defpackage.n1, defpackage.uze
    public final ct6 g() {
        return this;
    }

    public final int hashCode() {
        int i = 0;
        int iHashCode = 0;
        while (true) {
            uze[] uzeVarArr = this.a;
            if (i >= uzeVarArr.length) {
                return iHashCode;
            }
            iHashCode += uzeVarArr[i + 1].hashCode() ^ uzeVarArr[i].hashCode();
            i += 2;
        }
    }

    public final String toString() {
        uze[] uzeVarArr = this.a;
        if (uzeVarArr.length == 0) {
            return "{}";
        }
        StringBuilder sbL = hr1.l("{");
        x(sbL, uzeVarArr[0]);
        sbL.append(":");
        x(sbL, uzeVarArr[1]);
        for (int i = 2; i < uzeVarArr.length; i += 2) {
            sbL.append(",");
            x(sbL, uzeVarArr[i]);
            sbL.append(":");
            x(sbL, uzeVarArr[i + 1]);
        }
        sbL.append("}");
        return sbL.toString();
    }

    @Override // defpackage.n1
    /* renamed from: w */
    public final ct6 g() {
        return this;
    }
}
