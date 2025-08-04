package defpackage;

/* loaded from: classes.dex */
public interface zqe {
    void a(cre creVar);

    void b();

    void c(cre creVar);

    default void d(cre creVar) {
        a(creVar);
    }

    default void e(cre creVar) {
        c(creVar);
    }

    void f();

    void g(cre creVar);
}
