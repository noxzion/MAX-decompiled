package defpackage;

/* loaded from: classes.dex */
public final class gyf {
    public static final r7e c = new r7e(new vif(10));
    public final String a = gyf.class.getName();
    public final Throwable b;

    public gyf() {
        if (fyf.a.get() != null) {
            throw new ClassCastException();
        }
        try {
            System.loadLibrary("gleff");
            th = null;
        } catch (Throwable th) {
            th = th;
            udd.s(this.a, "failed to load gl-effects library with system loader", th);
        }
        this.b = th;
    }
}
