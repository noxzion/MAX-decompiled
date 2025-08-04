package defpackage;

import android.os.Bundle;
import one.me.chats.forward.ForwardPickerScreen;

/* loaded from: classes2.dex */
public final class t7d implements z24 {
    public final /* synthetic */ int a;
    public final g34 b;

    public t7d(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = gf4.b;
                break;
            case 2:
                this.b = fv5.b;
                break;
            case 3:
                this.b = y07.b;
                break;
            case 4:
                this.b = lp7.b;
                break;
            case 5:
                this.b = nq9.b;
                break;
            case 6:
                this.b = uad.b;
                break;
            default:
                this.b = u7d.b;
                break;
        }
    }

    @Override // defpackage.z24
    public final g34 a() {
        switch (this.a) {
            case 0:
                return (u7d) this.b;
            case 1:
                return (gf4) this.b;
            case 2:
                return (fv5) this.b;
            case 3:
                return (y07) this.b;
            case 4:
                return (lp7) this.b;
            case 5:
                return (nq9) this.b;
            default:
                return (uad) this.b;
        }
    }

    @Override // defpackage.z24
    public final j34 b(String str, c34 c34Var, Bundle bundle) {
        i iVar;
        i iVar2;
        switch (this.a) {
            case 0:
                if (!((u7d) this.b).a.contains(c34Var)) {
                    return null;
                }
                u7d.b.getClass();
                if (c34Var.equals(u7d.c)) {
                    return new j34(str, c34Var, bundle, 1, new h34(new vfc(13), new vfc(14)), new i(29));
                }
                udd.s(t7d.class.getName(), "invalid route " + c34Var, new IllegalArgumentException("invalid route " + c34Var));
                return null;
            case 1:
                if (!((gf4) this.b).a.contains(c34Var)) {
                    return null;
                }
                if (c34Var.equals(gf4.c) || c34Var.equals(gf4.g)) {
                    iVar = new i(11);
                } else if (c34Var.equals(gf4.d)) {
                    iVar = new i(12);
                } else if (c34Var.equals(gf4.h)) {
                    iVar = new i(13);
                } else if (c34Var.equals(gf4.i)) {
                    iVar = new i(14);
                } else if (c34Var.equals(gf4.e)) {
                    iVar = new i(15);
                } else {
                    if (!c34Var.equals(gf4.f)) {
                        throw new IllegalStateException(hr1.f("Unknown route=", c34Var));
                    }
                    iVar = new i(16);
                }
                return new j34(str, c34Var, bundle, 0, (c34Var.equals(gf4.i) || c34Var.equals(gf4.h)) ? h34.c : new h34(), iVar, 8);
            case 2:
                if (!((fv5) this.b).a.contains(c34Var)) {
                    return null;
                }
                if (!c34Var.equals(fv5.c)) {
                    throw new IllegalStateException(hr1.f("invalid route ", c34Var));
                }
                final long[] jArrF0 = x87.F0("messages_ids", bundle);
                final Long lT0 = x87.t0("attach_id", bundle);
                Boolean boolS0 = x87.s0("is_forward_attach", bundle);
                final boolean zBooleanValue = boolS0 != null ? boolS0.booleanValue() : false;
                Boolean boolS02 = x87.s0("show_ext_sharing", bundle);
                final boolean zBooleanValue2 = boolS02 != null ? boolS02.booleanValue() : false;
                return new j34(str, c34Var, bundle, 1, null, new i34() { // from class: ev5
                    @Override // defpackage.i34
                    public final Object a() {
                        return new ForwardPickerScreen(jArrF0, lT0, zBooleanValue, zBooleanValue2);
                    }
                }, 16);
            case 3:
                if (!((y07) this.b).a.contains(c34Var)) {
                    return null;
                }
                y07.b.getClass();
                if (c34Var.equals(y07.c)) {
                    return new j34(str, c34Var, bundle, 1, null, new i(19), 16);
                }
                if (c34Var.equals(y07.d)) {
                    return new j34(str, c34Var, bundle, 1, new h34(new fs5(19), new fs5(20)), new i(20));
                }
                throw new IllegalStateException(hr1.f("invalid route ", c34Var));
            case 4:
                ((lp7) this.b).getClass();
                if (c34Var.equals(lp7.c)) {
                    return new j34(str, c34Var, bundle, 0, new h34(new ib7(9), new ib7(10)), new i(22), 8);
                }
                return null;
            case 5:
                if (!((nq9) this.b).a.contains(c34Var)) {
                    return null;
                }
                if (c34Var.equals(nq9.c)) {
                    iVar2 = new i(25);
                } else if (c34Var.equals(nq9.d)) {
                    iVar2 = new i(26);
                } else if (c34Var.equals(nq9.e)) {
                    iVar2 = new i(27);
                } else {
                    if (!c34Var.equals(nq9.f)) {
                        throw new IllegalStateException("Unknown route".toString());
                    }
                    iVar2 = new i(28);
                }
                return new j34(str, c34Var, bundle, 0, null, iVar2, 24);
            default:
                if (!((uad) this.b).a.contains(c34Var)) {
                    return null;
                }
                uad.b.getClass();
                if (c34Var.equals(uad.c)) {
                    return new j34(str, c34Var, bundle, 1, null, new q62(bundle, 8), 16);
                }
                throw new IllegalStateException(hr1.f("invalid route ", c34Var));
        }
    }
}
