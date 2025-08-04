package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ce6 {
    public static final ce6 a;
    public static final /* synthetic */ ce6[] b;

    static {
        ce6 ce6Var = new ce6("ONE_VIDEO_TIMEOUT", 0);
        a = ce6Var;
        b = new ce6[]{ce6Var};
    }

    public static ce6 valueOf(String str) {
        return (ce6) Enum.valueOf(ce6.class, str);
    }

    public static ce6[] values() {
        return (ce6[]) b.clone();
    }
}
