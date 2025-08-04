package defpackage;

/* loaded from: classes.dex */
public abstract class zr {
    public static final int a;

    static {
        Object kccVar;
        try {
            kccVar = o0e.G(System.getProperty("kotlinx.serialization.json.pool.size"));
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (kccVar instanceof kcc) {
            kccVar = null;
        }
        Integer num = (Integer) kccVar;
        a = num != null ? num.intValue() : 2097152;
    }
}
