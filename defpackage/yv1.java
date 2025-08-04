package defpackage;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.Symbol;

/* loaded from: classes.dex */
public interface yv1 extends Continuation {
    void c(ju3 ju3Var);

    boolean cancel(Throwable th);

    void d(u16 u16Var);

    void e(Object obj, k26 k26Var);

    boolean isActive();

    boolean isCancelled();

    Symbol j(Throwable th);

    Symbol l(Object obj, k26 k26Var);

    void q(Object obj);
}
