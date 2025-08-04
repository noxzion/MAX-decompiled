package defpackage;

/* loaded from: classes.dex */
public abstract class is0 {
    public static final s5c a;
    public static final ThreadLocal b;

    static {
        boolean zEquals;
        try {
            zEquals = "true".equals(System.getProperty("com.fasterxml.jackson.core.util.BufferRecyclers.trackReusableBuffers"));
        } catch (SecurityException unused) {
            zEquals = false;
        }
        a = zEquals ? cie.a : null;
        b = new ThreadLocal();
    }
}
