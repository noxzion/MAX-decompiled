package defpackage;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class r62 implements z24 {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t62 d = t62.b;

    public r62(t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.a = t97Var3;
        this.b = t97Var;
        this.c = t97Var2;
    }

    @Override // defpackage.z24
    public final g34 a() {
        return this.d;
    }

    @Override // defpackage.z24
    public final j34 b(String str, c34 c34Var, Bundle bundle) {
        Bundle bundle2;
        q62 q62Var;
        if (!this.d.a.contains(c34Var)) {
            return null;
        }
        if (c34Var.equals(t62.c)) {
            wia wiaVar = new wia("id", Long.valueOf(x87.E0("id", bundle)));
            qr4 qr4Var = s62.b;
            String strG0 = x87.G0("type", bundle);
            qr4Var.getClass();
            q62Var = new q62(jjd.j(wiaVar, new wia("type", qr4.r(strG0)), new wia("load_mark", x87.t0("load_mark", bundle)), new wia("message_id", x87.t0("message_id", bundle)), new wia("highlights", bundle.containsKey("highlights") ? h0e.q0(x87.G0("highlights", bundle), new String[]{","}, true, 4) : null), new wia("highlight_message", x87.s0("highlight_message", bundle)), new wia("from_forward", x87.s0("from_forward", bundle)), new wia("forward_msg_ids", x87.u0("forward_msg_ids", bundle)), new wia("forward_attach_id", x87.t0("forward_attach_id", bundle)), new wia("is_forward_attach", x87.s0("is_forward_attach", bundle))), 0);
        } else {
            if (!c34Var.equals(t62.d)) {
                throw new IllegalStateException(hr1.f("invalid route ", c34Var));
            }
            if (((vqc) ((xzc) this.b.getValue())).u()) {
                i22 i22Var = (i22) ((qkc) this.a.getValue()).a.getValue();
                if (i22Var == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                bundle2 = new Bundle();
                bundle2.putLong("id", i22Var.a);
                bundle2.putParcelable("type", s62.c);
            } else {
                bundle2 = new Bundle();
                bundle2.putLong("id", 1L);
                bundle2.putParcelable("type", s62.c);
            }
            q62Var = new q62(bundle2, 1);
        }
        return new j34(str, c34Var, bundle, 0, ((kb5) ((jb5) this.c.getValue())).t() ? new h34(new p22(6), new p22(7)) : new h34(), q62Var, 8);
    }
}
