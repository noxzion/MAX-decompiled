package defpackage;

/* loaded from: classes2.dex */
public final class ax2 {
    public final sgc a;

    public ax2(sgc sgcVar) {
        this.a = sgcVar;
    }

    public final rr3 a() {
        vgc vgcVar = (vgc) o23.X(this.a.e());
        if (vgcVar != null) {
            return vgcVar.a;
        }
        return null;
    }

    public final String b() {
        vgc vgcVar = (vgc) o23.X(this.a.e());
        if (vgcVar != null) {
            return vgcVar.b;
        }
        return null;
    }

    public final void c(String str, s16 s16Var) {
        if (hhd.f(b(), str)) {
            return;
        }
        vgc vgcVar = new vgc((rr3) s16Var.invoke(), null, null, null, false, -1);
        vgcVar.d(str);
        this.a.R(vgcVar);
    }
}
