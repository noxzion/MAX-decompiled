package defpackage;

/* loaded from: classes.dex */
public abstract class s54 extends zg0 {
    public final void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        m75.m("CloseableImage", "finalize: %s %x still open.", getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(this)));
        try {
            close();
        } finally {
            super.finalize();
        }
    }
}
