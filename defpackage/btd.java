package defpackage;

import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public final class btd {
    public final pk a;
    public final zsd b;
    public final qmc c;
    public final lce d;

    public btd(pk pkVar, zsd zsdVar, qmc qmcVar, lce lceVar) {
        this.a = pkVar;
        this.b = zsdVar;
        this.c = qmcVar;
        this.d = lceVar;
    }

    public final ho5 a(String str) {
        bm9 bm9Var = new bm9((dfa) null, 10);
        if (r1g.p(str)) {
            throw new IllegalStateException("token cannot be null");
        }
        bm9Var.s(ApiProtocol.KEY_TOKEN, str);
        mhd mhdVar = new mhd(new phd(((gy9) this.a).L(bm9Var, this.c).h(new mb1(13, atd.class)).h(new xsd(13)).h(new xsd(14)), new sic(13, this), 0), new xsd(15), 1);
        lce lceVar = this.d;
        lceVar.getClass();
        return mhdVar.j(new ice(lceVar, 3, 0));
    }
}
