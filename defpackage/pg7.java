package defpackage;

/* loaded from: classes2.dex */
public interface pg7 {
    default boolean g(pg7 pg7Var) {
        return getItemId() == pg7Var.getItemId();
    }

    long getItemId();

    int l();

    default Object n(Object obj) {
        return null;
    }

    default boolean t(Object obj) {
        return equals(obj);
    }
}
