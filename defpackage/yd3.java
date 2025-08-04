package defpackage;

import android.os.Bundle;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class yd3 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public yd3(t97 t97Var, xzc xzcVar) {
        this.a = xzcVar;
        this.b = t97Var;
        this.c = new AtomicInteger(0);
        this.d = new AtomicReference(wd3.b);
        this.e = new r7e(new xd3(0));
        this.f = new r7e(new nl1(18, this));
    }

    public static se8 d(kya kyaVar, ws6 ws6Var, se8 se8Var, qje qjeVar) {
        vje vjeVarX0 = kyaVar.x0();
        int iB = kyaVar.B();
        Object objM = vjeVarX0.q() ? null : vjeVarX0.m(iB);
        int iB2 = (kyaVar.n() || vjeVarX0.q()) ? -1 : vjeVarX0.f(iB, qjeVar).b(oze.S(kyaVar.k()) - qjeVar.g());
        for (int i = 0; i < ws6Var.size(); i++) {
            se8 se8Var2 = (se8) ws6Var.get(i);
            if (e(se8Var2, objM, kyaVar.n(), kyaVar.o0(), kyaVar.O(), iB2)) {
                return se8Var2;
            }
        }
        if (ws6Var.isEmpty() && se8Var != null) {
            if (e(se8Var, objM, kyaVar.n(), kyaVar.o0(), kyaVar.O(), iB2)) {
                return se8Var;
            }
        }
        return null;
    }

    public static boolean e(se8 se8Var, Object obj, boolean z, int i, int i2, int i3) {
        if (!se8Var.a.equals(obj)) {
            return false;
        }
        int i4 = se8Var.b;
        return (z && i4 == i && se8Var.c == i2) || (!z && i4 == -1 && se8Var.e == i3);
    }

    public void a(String str, String str2) {
        Map map = (Map) this.f;
        if (map == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map.put(str, str2);
    }

    public void b(jn jnVar, se8 se8Var, vje vjeVar) {
        if (se8Var == null) {
            return;
        }
        if (vjeVar.b(se8Var.a) != -1) {
            jnVar.I(se8Var, vjeVar);
            return;
        }
        vje vjeVar2 = (vje) ((zs6) this.c).get(se8Var);
        if (vjeVar2 != null) {
            jnVar.I(se8Var, vjeVar2);
        }
    }

    public i90 c() {
        String strG = ((String) this.a) == null ? " transportName" : "";
        if (((cx4) this.c) == null) {
            strG = strG.concat(" encodedPayload");
        }
        if (((Long) this.d) == null) {
            strG = hr1.g(strG, " eventMillis");
        }
        if (((Long) this.e) == null) {
            strG = hr1.g(strG, " uptimeMillis");
        }
        if (((Map) this.f) == null) {
            strG = hr1.g(strG, " autoMetadata");
        }
        if (strG.isEmpty()) {
            return new i90((String) this.a, (Integer) this.b, (cx4) this.c, ((Long) this.d).longValue(), ((Long) this.e).longValue(), (Map) this.f);
        }
        throw new IllegalStateException("Missing required properties:".concat(strG));
    }

    public void f(vje vjeVar) {
        jn jnVarA = zs6.a();
        if (((ws6) this.b).isEmpty()) {
            b(jnVarA, (se8) this.e, vjeVar);
            if (!am7.j((se8) this.f, (se8) this.e)) {
                b(jnVarA, (se8) this.f, vjeVar);
            }
            if (!am7.j((se8) this.d, (se8) this.e) && !am7.j((se8) this.d, (se8) this.f)) {
                b(jnVarA, (se8) this.d, vjeVar);
            }
        } else {
            for (int i = 0; i < ((ws6) this.b).size(); i++) {
                b(jnVarA, (se8) ((ws6) this.b).get(i), vjeVar);
            }
            if (!((ws6) this.b).contains((se8) this.d)) {
                b(jnVarA, (se8) this.d, vjeVar);
            }
        }
        this.c = jnVarA.k();
    }

    public yd3(fza fzaVar, w1d w1dVar, eya eyaVar, ws6 ws6Var, Bundle bundle, f2d f2dVar) {
        this.a = fzaVar;
        this.b = w1dVar;
        this.c = eyaVar;
        this.d = ws6Var;
        this.e = bundle == null ? Bundle.EMPTY : bundle;
        this.f = f2dVar;
    }
}
