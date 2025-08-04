package defpackage;

/* loaded from: classes.dex */
public interface zaf {
    default uaf a(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    default uaf b(Class cls, pb9 pb9Var) {
        return a(cls);
    }

    default uaf c(xy2 xy2Var, pb9 pb9Var) {
        return b(xy2Var.a(), pb9Var);
    }
}
