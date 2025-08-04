package defpackage;

/* loaded from: classes2.dex */
public interface va9 {
    default boolean b() {
        nb9 nb9Var = (nb9) this;
        return (nb9Var.x || nb9Var.w || ((Number) nb9Var.H.a.getValue()).floatValue() != 1.0f) ? false : true;
    }
}
