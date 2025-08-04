package defpackage;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class c31 implements z24 {
    public static final c31 a = new c31();
    public static final d31 b = d31.b;

    @Override // defpackage.z24
    public final g34 a() {
        return b;
    }

    @Override // defpackage.z24
    public final j34 b(String str, c34 c34Var, Bundle bundle) {
        int i;
        if (!b.a.contains(c34Var)) {
            return null;
        }
        d31.b.getClass();
        if (c34Var.equals(d31.d)) {
            String strV = at7.V(x87.G0("link", bundle));
            boolean zX = am7.x(x87.s0("video_enabled", bundle));
            boolean zX2 = am7.x(x87.s0("microphone_enabled", bundle));
            Boolean boolS0 = x87.s0("front_camera_enabled", bundle);
            return new j34(str, c34Var, bundle, 0, new h34(new b31(2, 0), new b31(2, 1)), new w21(strV, zX, zX2, boolS0 != null ? boolS0.booleanValue() : true, am7.x(x87.s0("is_new", bundle))), 8);
        }
        if (c34Var.equals(d31.c)) {
            long jE0 = x87.E0("opponent_id", bundle);
            boolean zX3 = am7.x(x87.s0("video_enabled", bundle));
            Boolean boolS02 = x87.s0("microphone_enabled", bundle);
            return new j34(str, c34Var, bundle, 0, new h34(new b31(2, 0), new b31(2, 1)), new x21(jE0, zX3, boolS02 != null ? boolS02.booleanValue() : true, 0), 8);
        }
        if (c34Var.equals(d31.e)) {
            return new j34(str, c34Var, bundle, 0, new h34(new b31(2, 0), new b31(2, 1)), new x21(x87.E0("chat_id", bundle), am7.x(x87.s0("video_enabled", bundle)), am7.x(x87.s0("microphone_enabled", bundle)), 1), 8);
        }
        if (c34Var.equals(d31.g)) {
            String string = bundle.getString("place");
            String str2 = true ^ (string == null || h0e.c0(string)) ? string : null;
            if (str2 == null) {
                str2 = "OTHER";
            }
            if (str2 == null) {
                throw new NullPointerException("Name is null");
            }
            if (str2.equals("PIP")) {
                i = 1;
            } else if (str2.equals("FIRST")) {
                i = 2;
            } else {
                if (!str2.equals("OTHER")) {
                    throw new IllegalArgumentException("No enum constant one.me.calls.ui.deeplink.CallDeepLinkFactory.Place.".concat(str2));
                }
                i = 3;
            }
            return new j34(str, c34Var, bundle, 0, new h34(new b31(i, 0), new b31(i, 1)), new y21(), 8);
        }
        if (c34Var.equals(d31.k)) {
            return new j34(str, c34Var, bundle, 0, new h34(new a01(5), new a01(6)), new i(3), 8);
        }
        if (c34Var.equals(d31.f)) {
            return new j34(str, c34Var, bundle, 0, new h34(new b31(3, 0), new b31(3, 1)), new z21(x87.E0("chat_id", bundle), x87.G0("call_name", bundle), bundle.getString("call_avatar"), x87.B0("video_enabled", bundle)), 8);
        }
        if (c34Var.equals(d31.h)) {
            return new j34(str, c34Var, bundle, 0, null, new v21(at7.V(x87.G0("link", bundle)), 0), 24);
        }
        if (c34Var.equals(d31.i)) {
            return new j34(str, c34Var, bundle, 0, null, new i(4), 24);
        }
        if (c34Var.equals(d31.j)) {
            return new j34(str, c34Var, bundle, 0, null, new i(5), 24);
        }
        if (c34Var.equals(d31.m)) {
            return new j34(str, c34Var, bundle, 0, new h34(new b31(3, 0), new b31(3, 1)), new a31(bundle), 8);
        }
        if (c34Var.equals(d31.l)) {
            return new j34(str, c34Var, bundle, 0, null, new i(6), 24);
        }
        throw new IllegalStateException(hr1.f("invalid route ", c34Var));
    }
}
