package defpackage;

import java.util.UUID;

/* loaded from: classes.dex */
public final class r39 implements pye {
    public final fc9 a;

    public r39() {
        fc9 fc9VarC = fc9.c();
        fc9VarC.j(pye.m0, new ks1());
        fc9VarC.j(qq6.z, 34);
        fc9VarC.j(gde.d0, s39.class);
        fc9VarC.j(gde.c0, s39.class.getCanonicalName() + "-" + UUID.randomUUID());
        this.a = fc9VarC;
    }

    @Override // defpackage.q0c
    public final ia3 getConfig() {
        return this.a;
    }

    @Override // defpackage.pye
    public final rye t() {
        return rye.Y;
    }
}
