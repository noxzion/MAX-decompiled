package defpackage;

import java.util.Collections;

/* loaded from: classes2.dex */
public final class va7 extends g34 {
    public static final va7 b;
    public static final c34 c;
    public static final c34 d;
    public static final c34 e;

    static {
        va7 va7Var = new va7();
        b = va7Var;
        c = g34.a(va7Var, ":location/show", new String[]{"lat", "lon"}, null, 0, 14);
        d = g34.a(va7Var, ":location/pick", new String[]{"request_code"}, null, 0, 14);
        e = g34.a(va7Var, ":attach/fullscreen", new String[]{"attachment_id"}, Collections.singleton("message"), 0, 12);
    }
}
