package defpackage;

/* loaded from: classes.dex */
public final class v3e implements p3e {
    public static final d93 c = new d93(5);
    public volatile p3e a;
    public Object b;

    @Override // defpackage.p3e
    public final Object get() {
        p3e p3eVar = this.a;
        d93 d93Var = c;
        if (p3eVar != d93Var) {
            synchronized (this) {
                try {
                    if (this.a != d93Var) {
                        Object obj = this.a.get();
                        this.b = obj;
                        this.a = d93Var;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.b;
    }

    public final String toString() {
        Object obj = this.a;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == c) {
            obj = "<supplier that returned " + this.b + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
