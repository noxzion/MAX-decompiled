package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class red {
    public static final /* synthetic */ red[] X;
    public static final red a;
    public static final red b;
    public static final red c;
    public static final red o;

    static {
        red redVar = new red("LOADING", 0);
        a = redVar;
        red redVar2 = new red("CONTENT", 1);
        b = redVar2;
        red redVar3 = new red("CONTENT_SEARCH", 2);
        c = redVar3;
        red redVar4 = new red("EMPTY_SEARCH", 3);
        o = redVar4;
        X = new red[]{redVar, redVar2, redVar3, redVar4};
    }

    public static red valueOf(String str) {
        return (red) Enum.valueOf(red.class, str);
    }

    public static red[] values() {
        return (red[]) X.clone();
    }
}
