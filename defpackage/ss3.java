package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class ss3 {
    public static final Set a = Collections.unmodifiableSet(EnumSet.of(ts1.o, ts1.X, ts1.Y, ts1.Z));
    public static final Set b = Collections.unmodifiableSet(EnumSet.of(us1.o, us1.a));
    public static final Set c;
    public static final Set d;

    static {
        ss1 ss1Var = ss1.X;
        ss1 ss1Var2 = ss1.o;
        ss1 ss1Var3 = ss1.a;
        Set setUnmodifiableSet = Collections.unmodifiableSet(EnumSet.of(ss1Var, ss1Var2, ss1Var3));
        c = setUnmodifiableSet;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) setUnmodifiableSet);
        enumSetCopyOf.remove(ss1Var2);
        enumSetCopyOf.remove(ss1Var3);
        d = Collections.unmodifiableSet(enumSetCopyOf);
    }
}
