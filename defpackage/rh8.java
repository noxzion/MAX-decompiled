package defpackage;

/* loaded from: classes2.dex */
public abstract class rh8 implements pg7 {
    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        if (!(pg7Var instanceof rh8)) {
            return false;
        }
        rh8 rh8Var = (rh8) pg7Var;
        return j() == rh8Var.j() && h() == rh8Var.h();
    }

    public abstract long h();

    public abstract long j();
}
