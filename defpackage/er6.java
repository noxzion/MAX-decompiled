package defpackage;

/* loaded from: classes.dex */
public final class er6 implements o3e {
    public final /* synthetic */ fr6 a;
    public final /* synthetic */ tr6 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ sr6 d;

    public er6(fr6 fr6Var, tr6 tr6Var, Object obj) {
        sr6 sr6Var = sr6.FULL_FETCH;
        this.a = fr6Var;
        this.b = tr6Var;
        this.c = obj;
        this.d = sr6Var;
    }

    @Override // defpackage.o3e
    public final Object get() {
        return this.a.b(this.b, this.c, this.d, null, null);
    }

    public final String toString() {
        jg8 jg8VarX = at7.X(this);
        jg8VarX.h(this.b.b, "uri");
        return jg8VarX.toString();
    }
}
