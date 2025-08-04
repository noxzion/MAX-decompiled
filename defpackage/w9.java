package defpackage;

/* loaded from: classes2.dex */
public final class w9 {
    public final is4 a;

    public w9(is4 is4Var) {
        this.a = is4Var;
    }

    public final void a(ks4 ks4Var) {
        ps4 ps4Var = (ps4) ks4Var;
        ps4Var.a.remove(this.a);
        ps4Var.invalidate();
    }
}
