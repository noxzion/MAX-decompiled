package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class a7 extends AtomicReference implements xi4 {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a7(int i, Object obj) {
        super(obj);
        this.a = i;
    }

    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                try {
                    ((j6) obj).run();
                    return;
                } catch (Throwable th) {
                    throw i15.f(th);
                }
            default:
                ((Runnable) obj).run();
                return;
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        Object andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        a(andSet);
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return get() == null;
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        switch (this.a) {
            case 0:
                return "ActionDisposable(disposed=" + h() + ", " + get() + ")";
            default:
                return "RunnableDisposable(disposed=" + h() + ", " + get() + ")";
        }
    }
}
