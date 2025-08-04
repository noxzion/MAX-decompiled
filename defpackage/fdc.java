package defpackage;

import android.media.AudioManager;

/* loaded from: classes.dex */
public final class fdc {
    public final r7e a = new r7e(new k6b(28));
    public final r7e b;
    public edc c;

    public fdc(t97 t97Var, t97 t97Var2) {
        this.b = new r7e(new k61(t97Var, this, t97Var2, 8));
    }

    public final cg1 a() {
        return (cg1) this.b.getValue();
    }

    public final void b() {
        this.c = edc.END;
        cg1 cg1VarA = a();
        if (((AudioManager) cg1VarA.d.getValue()).getRingerMode() != 2) {
            return;
        }
        cg1VarA.a(cg1VarA.b.a, false);
    }

    public final void c() {
        edc edcVar = this.c;
        if (edcVar == edc.END || edcVar == edc.BUSY) {
            this.c = null;
        } else {
            this.c = null;
            a().c();
        }
    }
}
