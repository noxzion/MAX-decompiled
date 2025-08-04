package defpackage;

import android.os.Bundle;
import java.util.Iterator;
import java.util.NoSuchElementException;
import one.me.profileedit.screens.adminpermissions.ProfileEditAdminPermissionsWidget;
import one.me.webapp.rootscreen.WebAppRootScreen;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class b8b implements z24 {
    public final /* synthetic */ int a;
    public final t97 b;
    public final g34 c;

    public b8b(int i, t97 t97Var) {
        this.a = i;
        switch (i) {
            case 1:
                this.c = xif.b;
                this.b = t97Var;
                break;
            default:
                this.b = t97Var;
                this.c = e8b.b;
                break;
        }
    }

    @Override // defpackage.z24
    public final g34 a() {
        switch (this.a) {
            case 0:
                return (e8b) this.c;
            default:
                return (xif) this.c;
        }
    }

    @Override // defpackage.z24
    public final j34 b(String str, c34 c34Var, Bundle bundle) {
        i34 m6bVar;
        i34 q63Var;
        c8b c8bVar;
        i34 q63Var2;
        final bff bffVar;
        switch (this.a) {
            case 0:
                if (!((e8b) this.c).a.contains(c34Var)) {
                    return null;
                }
                e8b.b.getClass();
                if (c34Var.equals(e8b.c)) {
                    long jE0 = x87.E0("id", bundle);
                    lu7 lu7Var = d8b.b;
                    String strG0 = x87.G0("type", bundle);
                    lu7Var.getClass();
                    q63Var = new o6b(jE0, lu7.k(strG0), 1);
                } else if (c34Var.equals(e8b.d)) {
                    q63Var = new q63(x87.E0("id", bundle), 8);
                } else {
                    if (c34Var.equals(e8b.e)) {
                        long jE02 = x87.E0("id", bundle);
                        lu7 lu7Var2 = d8b.b;
                        String strG02 = x87.G0("type", bundle);
                        lu7Var2.getClass();
                        d8b d8bVarK = lu7.k(strG02);
                        if (d8bVarK == d8b.o) {
                            vqc vqcVar = (vqc) ((xzc) this.b.getValue());
                            vqcVar.getClass();
                            if (!vqcVar.m(PmsKey.f1accountnicknameenabled, false)) {
                                return null;
                            }
                        }
                        ns7 ns7Var = c8b.b;
                        String strG03 = x87.G0("flow", bundle);
                        ns7Var.getClass();
                        Iterator it = c8b.X.iterator();
                        do {
                            u1 u1Var = (u1) it;
                            if (!u1Var.hasNext()) {
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                            c8bVar = (c8b) u1Var.next();
                        } while (!hhd.f(c8bVar.a, strG03));
                        m6bVar = new m6b(jE02, d8bVarK, c8bVar);
                    } else {
                        if (!c34Var.equals(e8b.f)) {
                            udd.s(b8b.class.getName(), "invalid route " + c34Var, new IllegalArgumentException("invalid route " + c34Var));
                            return null;
                        }
                        final long jE03 = x87.E0("chat_id", bundle);
                        final long jE04 = x87.E0("contact_id", bundle);
                        final String strG04 = x87.G0("permissions_type", bundle);
                        m6bVar = new i34() { // from class: a8b
                            @Override // defpackage.i34
                            public final Object a() {
                                b7b b7bVar;
                                b7b.b.getClass();
                                Iterator it2 = b7b.Y.iterator();
                                do {
                                    u1 u1Var2 = (u1) it2;
                                    if (!u1Var2.hasNext()) {
                                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                    }
                                    b7bVar = (b7b) u1Var2.next();
                                } while (!hhd.f(b7bVar.a, strG04));
                                return new ProfileEditAdminPermissionsWidget(jE03, jE04, b7bVar);
                            }
                        };
                    }
                    q63Var = m6bVar;
                }
                return new j34(str, c34Var, bundle, 1, null, q63Var, 16);
            default:
                if (!((xif) this.c).a.contains(c34Var)) {
                    return null;
                }
                h34 h34Var = new h34();
                xif.b.getClass();
                if (c34Var.equals(xif.c)) {
                    h34Var = new h34(new vif(0), new vif(1));
                    final long jE05 = x87.E0("bot_id", bundle);
                    qr4 qr4Var = bff.c;
                    String strG05 = x87.G0("entry_point", bundle);
                    qr4Var.getClass();
                    Iterator it2 = bff.y0.iterator();
                    do {
                        u1 u1Var2 = (u1) it2;
                        if (!u1Var2.hasNext()) {
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        bffVar = (bff) u1Var2.next();
                    } while (!hhd.f(bffVar.a, strG05));
                    final Long lT0 = x87.t0("chat_id", bundle);
                    final String string = bundle.getString("start_param");
                    Boolean boolS0 = x87.s0("is_fullscreen", bundle);
                    final boolean zBooleanValue = boolS0 != null ? boolS0.booleanValue() : ((i03) ((f03) this.b.getValue())).g.getBoolean("app.toggle.webapp_fullscreen", false);
                    String string2 = bundle.getString("request_code");
                    Integer numValueOf = string2 != null ? Integer.valueOf(Integer.parseInt(string2)) : null;
                    final int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                    q63Var2 = new i34() { // from class: wif
                        @Override // defpackage.i34
                        public final Object a() {
                            return new WebAppRootScreen(jE05, bffVar, lT0, string, zBooleanValue, iIntValue);
                        }
                    };
                } else if (c34Var.equals(xif.d)) {
                    q63Var2 = new g8d(7);
                } else {
                    if (!c34Var.equals(xif.e)) {
                        throw new IllegalStateException(hr1.f("invalid route ", c34Var));
                    }
                    q63Var2 = new q63(x87.E0("bot_id", bundle), 11);
                }
                return new j34(str, c34Var, bundle, 1, h34Var, q63Var2);
        }
    }
}
