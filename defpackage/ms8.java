package defpackage;

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ms8 {
    public static final /* synthetic */ ms8[] X;
    public static final HashMap a;
    public static final ms8 b;
    public static final ms8 c;
    public static final ms8 o;

    static {
        ms8 ms8Var = new ms8("UNKNOWN", 0);
        b = ms8Var;
        ms8 ms8Var2 = new ms8("EDITED", 1);
        ms8 ms8Var3 = new ms8("REMOVED", 2);
        c = ms8Var3;
        ms8 ms8Var4 = new ms8("DELAYED_FIRE_ERROR", 3);
        o = ms8Var4;
        X = new ms8[]{ms8Var, ms8Var2, ms8Var3, ms8Var4};
        HashMap map = new HashMap(4);
        for (ms8 ms8Var5 : values()) {
            map.put(ms8Var5.name(), ms8Var5);
        }
        a = map;
    }

    public static ms8 valueOf(String str) {
        return (ms8) Enum.valueOf(ms8.class, str);
    }

    public static ms8[] values() {
        return (ms8[]) X.clone();
    }
}
