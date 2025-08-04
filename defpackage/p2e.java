package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class p2e {
    public static final p2e X;
    public static final /* synthetic */ p2e[] Y;
    public static final p2e a;
    public static final p2e b;
    public static final p2e c;
    public static final p2e o;

    static {
        p2e p2eVar = new p2e("TAGS", 0);
        a = p2eVar;
        p2e p2eVar2 = new p2e("CONTACT_TAGS", 1);
        b = p2eVar2;
        p2e p2eVar3 = new p2e("COMMANDS", 2);
        c = p2eVar3;
        p2e p2eVar4 = new p2e("DESCRIPTION", 3);
        o = p2eVar4;
        p2e p2eVar5 = new p2e("UNKNOWN", 4);
        X = p2eVar5;
        Y = new p2e[]{p2eVar, p2eVar2, p2eVar3, p2eVar4, p2eVar5};
    }

    public static p2e valueOf(String str) {
        return (p2e) Enum.valueOf(p2e.class, str);
    }

    public static p2e[] values() {
        return (p2e[]) Y.clone();
    }
}
