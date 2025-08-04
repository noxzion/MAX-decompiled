package defpackage;

/* loaded from: classes2.dex */
public final class sua extends taf {
    public final rya A0;
    public final t0c B0;
    public final t0c C0;
    public final l05 D0;
    public final tc6 X;
    public final k40 Y;
    public final t0c Z;
    public final rua b;
    public final tva c;
    public final oue o;
    public final zqd w0;
    public final s0c x0;
    public final t0c y0;
    public final s0c z0;

    public sua(pae paeVar, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7, t97 t97Var8, t97 t97Var9, t97 t97Var10, va9 va9Var, t97 t97Var11, rua ruaVar) {
        tva tvaVar;
        s0c s0cVar;
        t0c t0cVar;
        zqd zqdVar;
        grd grdVar;
        this.b = ruaVar;
        zqd zqdVar2 = ruaVar.b;
        if (zqdVar2 == null) {
            tvaVar = null;
        } else {
            tvaVar = new tva(zqdVar2, paeVar, t97Var2, (kp2) t97Var3.getValue(), t97Var11, this.a);
        }
        this.c = tvaVar;
        zqd zqdVar3 = ruaVar.b;
        oue oueVar = zqdVar3 != null ? new oue(zqdVar3, this.a, (ap3) t97Var4.getValue(), paeVar, t97Var9, t97Var5, t97Var6, t97Var11) : null;
        this.o = oueVar;
        tc6 tc6Var = (zqdVar3 == null || !((kb5) ((jb5) t97Var10.getValue())).q()) ? null : new tc6(this.a, paeVar, ruaVar.b, t97Var4, t97Var7, t97Var8);
        this.X = tc6Var;
        k40 k40Var = new k40(va9Var, this.a, t97Var9);
        this.Y = k40Var;
        this.Z = new t0c((tvaVar == null || (grdVar = tvaVar.h) == null) ? hrd.a(null) : grdVar);
        this.w0 = (oueVar == null || (zqdVar = oueVar.i) == null) ? hrd.a(null) : zqdVar;
        this.x0 = (s0c) k40Var.X;
        this.y0 = (tc6Var == null || (t0cVar = tc6Var.f) == null) ? new t0c(hrd.a(vc6.a)) : t0cVar;
        this.z0 = (tc6Var == null || (s0cVar = tc6Var.h) == null) ? new s0c(icd.b(0, 0, 0, 7)) : s0cVar;
        rya ryaVar = new rya(paeVar, (v40) qua.a.getAccessor().c(v40.class), va9Var, this.a);
        this.A0 = ryaVar;
        this.B0 = new t0c(ryaVar.d);
        this.C0 = ryaVar.e;
        this.D0 = new l05(0);
    }
}
