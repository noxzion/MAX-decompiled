package defpackage;

import android.os.Bundle;
import one.me.calllist.ui.callinfo.CallLinkInfoScreen;

/* loaded from: classes.dex */
public final class e61 implements z24 {
    public static final e61 a = new e61();
    public static final f61 b = f61.b;

    @Override // defpackage.z24
    public final g34 a() {
        return b;
    }

    @Override // defpackage.z24
    public final j34 b(String str, c34 c34Var, Bundle bundle) {
        i34 iVar;
        if (!b.a.contains(c34Var)) {
            return null;
        }
        f61.b.getClass();
        if (c34Var.equals(f61.c)) {
            iVar = new i(7);
        } else {
            if (!c34Var.equals(f61.d)) {
                throw new IllegalStateException(hr1.f("invalid route ", c34Var));
            }
            final String string = bundle.getString("call_link");
            final String string2 = bundle.getString("call_title");
            final Long lT0 = x87.t0("call_chat_id", bundle);
            Boolean boolS0 = x87.s0("is_link_call", bundle);
            final boolean zBooleanValue = boolS0 != null ? boolS0.booleanValue() : false;
            iVar = new i34() { // from class: d61
                @Override // defpackage.i34
                public final Object a() {
                    return new CallLinkInfoScreen(lT0, string, string2, zBooleanValue);
                }
            };
        }
        return new j34(str, c34Var, bundle, 0, null, iVar, 24);
    }
}
