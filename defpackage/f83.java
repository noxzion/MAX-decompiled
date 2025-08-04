package defpackage;

import java.util.Set;

/* loaded from: classes.dex */
public interface f83 {
    default Object a(Class cls) {
        return f(pjb.a(cls));
    }

    default Set b(pjb pjbVar) {
        return (Set) d(pjbVar).get();
    }

    default jib c(Class cls) {
        return e(pjb.a(cls));
    }

    jib d(pjb pjbVar);

    jib e(pjb pjbVar);

    default Object f(pjb pjbVar) {
        jib jibVarE = e(pjbVar);
        if (jibVarE == null) {
            return null;
        }
        return jibVarE.get();
    }
}
