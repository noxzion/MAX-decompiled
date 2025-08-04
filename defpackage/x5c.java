package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class x5c {
    public static final x5c X;
    public static final x5c Y;
    public static final x5c Z;
    public static final x5c a;
    public static final x5c b;
    public static final x5c c;
    public static final x5c o;
    public static final x5c w0;
    public static final x5c x0;
    public static final /* synthetic */ x5c[] y0;

    static {
        x5c x5cVar = new x5c("CONFIGURING", 0);
        a = x5cVar;
        x5c x5cVar2 = new x5c("PENDING_RECORDING", 1);
        b = x5cVar2;
        x5c x5cVar3 = new x5c("PENDING_PAUSED", 2);
        c = x5cVar3;
        x5c x5cVar4 = new x5c("IDLING", 3);
        o = x5cVar4;
        x5c x5cVar5 = new x5c("RECORDING", 4);
        X = x5cVar5;
        x5c x5cVar6 = new x5c("PAUSED", 5);
        Y = x5cVar6;
        x5c x5cVar7 = new x5c("STOPPING", 6);
        Z = x5cVar7;
        x5c x5cVar8 = new x5c("RESETTING", 7);
        w0 = x5cVar8;
        x5c x5cVar9 = new x5c("ERROR", 8);
        x0 = x5cVar9;
        y0 = new x5c[]{x5cVar, x5cVar2, x5cVar3, x5cVar4, x5cVar5, x5cVar6, x5cVar7, x5cVar8, x5cVar9};
    }

    public static x5c valueOf(String str) {
        return (x5c) Enum.valueOf(x5c.class, str);
    }

    public static x5c[] values() {
        return (x5c[]) y0.clone();
    }
}
