package defpackage;

import kotlinx.coroutines.internal.Symbol;

/* loaded from: classes.dex */
public abstract class j47 {
    public static final Symbol a = new Symbol("COMPLETING_ALREADY");
    public static final Symbol b = new Symbol("COMPLETING_WAITING_CHILDREN");
    public static final Symbol c = new Symbol("COMPLETING_RETRY");
    public static final Symbol d = new Symbol("TOO_LATE_TO_CANCEL");
    public static final Symbol e = new Symbol("SEALED");
    public static final yv4 f = new yv4(false);
    public static final yv4 g = new yv4(true);

    public static final Object a(Object obj) {
        jv6 jv6Var;
        kv6 kv6Var = obj instanceof kv6 ? (kv6) obj : null;
        return (kv6Var == null || (jv6Var = kv6Var.a) == null) ? obj : jv6Var;
    }
}
