package defpackage;

/* loaded from: classes.dex */
public final class rq2 {
    public final String a;
    public final v72 b;
    public final grd c;
    public final ik5 d;

    public rq2(String str, v72 v72Var, pae paeVar) {
        this.a = str;
        this.b = v72Var;
        grd grdVarA = hrd.a(null);
        this.c = grdVarA;
        this.d = new ik5(grdVarA, 2);
        n3a n3aVar = (n3a) paeVar;
        ez3.N(ez3.J(new ck5(new bc(((b92) v72Var).g(), 14, this), new pq2(this, null), 5), n3aVar.a()), n1g.a(n3aVar.a()));
    }

    public final ep5 a() {
        String str = this.a;
        try {
            ep5 ep5Var = (ep5) this.c.getValue();
            if (ep5Var == null && (ep5Var = (ep5) ((b92) this.b).x0.get(str)) == null) {
                throw new IllegalArgumentException(("folder " + str + " not found").toString());
            }
            return ep5Var;
        } catch (Throwable th) {
            udd.s(rq2.class.getName(), "fail to get folderValue for id " + str, th);
            throw th;
        }
    }
}
