package defpackage;

/* loaded from: classes.dex */
public final class k4a implements dm4 {
    public final String a = k4a.class.getName();
    public final t97 b;
    public final t97 c;
    public final t97 d;

    public k4a(t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.b = t97Var;
        this.c = t97Var2;
        this.d = t97Var3;
    }

    @Override // defpackage.dm4
    public final j4a a(j4a j4aVar, Long l) {
        if (!(j4aVar instanceof j4a)) {
            return j4aVar;
        }
        return new j4a(j4aVar.a, j4aVar.b, j4aVar.c, j4aVar.d, l, j4aVar.f, j4aVar.g);
    }

    @Override // defpackage.dm4
    public final j4a b(long j, nzc nzcVar) {
        k4a k4aVar;
        h97 h97Var;
        Long lValueOf;
        String str = nzcVar.b;
        Long lValueOf2 = null;
        if (str == null || str.length() == 0) {
            k4aVar = this;
            h97Var = null;
        } else {
            h97 h97Var2 = new h97(str, fu7.u(nzcVar.d));
            k4aVar = this;
            h97Var = h97Var2;
        }
        t97 t97Var = k4aVar.c;
        Long l = nzcVar.e;
        if (l != null) {
            vo8 vo8VarJ = ((to8) t97Var.getValue()).j(j, l.longValue());
            lValueOf = vo8VarJ != null ? Long.valueOf(vo8VarJ.b) : null;
        } else {
            lValueOf = null;
        }
        Long l2 = nzcVar.f;
        if (l2 != null) {
            vo8 vo8VarJ2 = ((to8) t97Var.getValue()).j(j, l2.longValue());
            if (vo8VarJ2 != null) {
                lValueOf2 = Long.valueOf(vo8VarJ2.b);
            }
        }
        return new j4a(nzcVar.a, h97Var, lValueOf, lValueOf2, Long.valueOf(nzcVar.g), true, 64);
    }

    @Override // defpackage.dm4
    public final j4a c(j4a j4aVar) {
        return j4aVar;
    }

    @Override // defpackage.dm4
    public final byte[] d(j4a j4aVar) {
        return am4.b(j4aVar);
    }

    @Override // defpackage.dm4
    public final j4a e(byte[] bArr) {
        return am4.a(bArr, (g15) this.b.getValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0105  */
    @Override // defpackage.dm4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.nzc f(defpackage.j4a r11) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k4a.f(j4a):nzc");
    }
}
