package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public interface bv2 {
    public static final av2 m = av2.a;

    default Object d(long j, Continuation continuation) {
        return ez3.D(new ik5(((aw2) this).m(j), 2), continuation);
    }
}
