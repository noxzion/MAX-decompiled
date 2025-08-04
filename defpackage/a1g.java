package defpackage;

/* loaded from: classes.dex */
public final class a1g implements c1g {
    public static final Object c = new Object();
    public volatile c1g a;
    public volatile Object b;

    public static c1g a(c1g c1gVar) {
        if (c1gVar instanceof a1g) {
            return c1gVar;
        }
        a1g a1gVar = new a1g();
        a1gVar.b = c;
        a1gVar.a = c1gVar;
        return a1gVar;
    }

    @Override // defpackage.c1g
    public final Object n() {
        Object objN = this.b;
        Object obj = c;
        if (objN == obj) {
            synchronized (this) {
                try {
                    objN = this.b;
                    if (objN == obj) {
                        objN = this.a.n();
                        Object obj2 = this.b;
                        if (obj2 != obj && obj2 != objN) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj2 + " & " + objN + ". This is likely due to a circular dependency.");
                        }
                        this.b = objN;
                        this.a = null;
                    }
                } finally {
                }
            }
        }
        return objN;
    }
}
