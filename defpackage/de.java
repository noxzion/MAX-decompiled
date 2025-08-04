package defpackage;

/* loaded from: classes.dex */
public abstract class de {
    public static final qmc a;

    static {
        try {
            qmc qmcVar = (qmc) new be(0).call();
            if (qmcVar == null) {
                throw new NullPointerException("Scheduler Callable returned null");
            }
            a = qmcVar;
        } catch (Throwable th) {
            throw i15.f(th);
        }
    }

    public static qmc a() {
        qmc qmcVar = a;
        if (qmcVar != null) {
            return qmcVar;
        }
        throw new NullPointerException("scheduler == null");
    }
}
