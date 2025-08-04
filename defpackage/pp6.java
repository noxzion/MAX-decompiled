package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class pp6 extends qw5 {
    public final Object X;
    public final /* synthetic */ int o = 1;

    public pp6(lr6 lr6Var) {
        super(lr6Var);
        this.X = new AtomicBoolean(false);
    }

    @Override // defpackage.qw5, java.lang.AutoCloseable
    public void close() {
        switch (this.o) {
            case 1:
                if (!((AtomicBoolean) this.X).getAndSet(true)) {
                    super.close();
                    break;
                }
                break;
            default:
                super.close();
                break;
        }
    }

    public pp6(lr6 lr6Var, qp6 qp6Var) {
        super(lr6Var);
        this.X = new WeakReference(qp6Var);
        a(new op6(0, this));
    }
}
