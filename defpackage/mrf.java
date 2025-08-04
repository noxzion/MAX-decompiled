package defpackage;

/* loaded from: classes2.dex */
public final class mrf {
    public final jc9 a = new jc9(1);
    public final jc9 b = new jc9(1);

    public final taf a(Class cls) {
        String strH = rf0.h("one.me.sdk.arch.ViewModelStore:key:", cls.getCanonicalName());
        jc9 jc9Var = this.a;
        taf tafVar = (taf) jc9Var.f(strH);
        if (cls.isInstance(tafVar)) {
            Object objCast = cls.cast(tafVar);
            if (objCast != null) {
                return (taf) objCast;
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        jc9 jc9Var2 = this.b;
        Object objF = jc9Var2.f(strH);
        if (objF == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        taf tafVarA = ((saf) objF).a(cls);
        jc9Var.k(strH, tafVarA);
        return tafVarA;
    }
}
