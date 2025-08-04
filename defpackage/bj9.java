package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class bj9 implements u26 {
    public final /* synthetic */ rj9 a;

    public bj9(rj9 rj9Var) {
        this.a = rj9Var;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof bj9) && (obj instanceof u26)) {
            return hhd.f(getFunctionDelegate(), ((u26) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.u26
    public final n26 getFunctionDelegate() {
        return new x26(1, 0, rj9.class, this.a, "selectAvatar", "selectAvatar(Lone/me/login/common/avatars/NeuroAvatarModel;)V");
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
