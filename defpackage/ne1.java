package defpackage;

/* loaded from: classes.dex */
public interface ne1 {
    default boolean a() {
        return s().a;
    }

    boolean b();

    boolean e();

    boolean f();

    boolean g();

    le1 getId();

    boolean h();

    boolean i();

    boolean isConnected();

    default boolean isScreenCaptureEnabled() {
        return p().a;
    }

    boolean k();

    default boolean l() {
        return a() || isScreenCaptureEnabled();
    }

    default boolean m() {
        return i() || e();
    }

    boolean n();

    boolean o();

    t8f p();

    int r();

    t8f s();

    boolean t();
}
