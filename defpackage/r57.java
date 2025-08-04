package defpackage;

/* loaded from: classes.dex */
public final class r57 {
    public static final r57 d = new r57();
    public final t57 a;
    public final hk9 b;
    public final u5g c;

    public r57() {
        t57 t57Var = new t57();
        hk9 hk9Var = ct0.c;
        this.a = t57Var;
        this.b = hk9Var;
        this.c = new u5g(12);
    }

    public final Object a(l77 l77Var, String str) {
        ope opeVar = !this.a.o ? new ope(str) : new b0e(str);
        Object objU = new b9(this, yuf.c, opeVar, l77Var.d(), (mv0) null).u(l77Var);
        if (opeVar.m() == 10) {
            return objU;
        }
        ope.v(opeVar, "Expected EOF after parsing, but had " + ((String) opeVar.c).charAt(opeVar.b - 1) + " instead", 0, null, 6);
        throw null;
    }

    public final String b(l77 l77Var, Object obj) {
        char[] cArr;
        og0 og0Var = new og0((char) 0, 9);
        t12 t12Var = t12.c;
        synchronized (t12Var) {
            lr lrVar = (lr) t12Var.b;
            cArr = null;
            char[] cArr2 = (char[]) (lrVar.isEmpty() ? null : lrVar.k());
            if (cArr2 != null) {
                t12Var.a -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        og0Var.c = cArr;
        try {
            new ur3(this.a.e ? new m83(og0Var, this) : new xp0(og0Var), this, yuf.c, new ur3[yuf.w0.getSize()]).l(l77Var, obj);
            return og0Var.toString();
        } finally {
            og0Var.A();
        }
    }
}
