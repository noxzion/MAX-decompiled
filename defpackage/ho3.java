package defpackage;

import android.os.Bundle;
import one.me.main.MainScreen;

/* loaded from: classes.dex */
public final class ho3 implements z24 {
    public final /* synthetic */ int a;
    public final t97 b;

    public /* synthetic */ ho3(int i, t97 t97Var) {
        this.a = i;
        this.b = t97Var;
    }

    @Override // defpackage.z24
    public final g34 a() {
        switch (this.a) {
            case 0:
                return io3.b;
            default:
                return (bs7) this.b.getValue();
        }
    }

    @Override // defpackage.z24
    public final j34 b(String str, final c34 c34Var, final Bundle bundle) {
        i34 eo3Var;
        switch (this.a) {
            case 0:
                if (!io3.b.a.contains(c34Var)) {
                    return null;
                }
                if (c34Var.equals(io3.c)) {
                    eo3Var = new i(9);
                } else {
                    if (!c34Var.equals(io3.d)) {
                        if (c34Var.equals(io3.e)) {
                            return new j34(str, c34Var, bundle, 0, null, new i(10), 24);
                        }
                        throw new IllegalStateException(hr1.f("unknown route ", c34Var));
                    }
                    eo3Var = new eo3(0, this);
                }
                return new j34(str, c34Var, bundle, 3, null, eo3Var, 16);
            default:
                if (!((bs7) this.b.getValue()).a.contains(c34Var)) {
                    return null;
                }
                bs7.b.getClass();
                if (c34Var.equals(bs7.c) || c34Var.equals(bs7.d) || c34Var.equals(bs7.e) || c34Var.equals(bs7.f)) {
                    return new j34(str, c34Var, bundle, 0, null, new i34() { // from class: as7
                        @Override // defpackage.i34
                        public final Object a() {
                            return new MainScreen(k34.a(c34Var.a), bundle);
                        }
                    }, 24);
                }
                throw new IllegalStateException(hr1.f("unknown route ", c34Var));
        }
    }
}
