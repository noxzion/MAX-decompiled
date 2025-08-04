package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class c2e {
    public static final b2e Companion;
    public static final c2e X;
    public static final c2e Y;
    public static final /* synthetic */ c2e[] Z;
    public static final t97 a;
    public static final c2e b;
    public static final c2e c;
    public static final c2e o;

    static {
        c2e c2eVar = new c2e("UPDATED", 0);
        b = c2eVar;
        c2e c2eVar2 = new c2e("REMOVED", 1);
        c = c2eVar2;
        c2e c2eVar3 = new c2e("CLEARED", 2);
        o = c2eVar3;
        c2e c2eVar4 = new c2e("OPENED", 3);
        X = c2eVar4;
        c2e c2eVar5 = new c2e("AUTHORIZED", 4);
        Y = c2eVar5;
        Z = new c2e[]{c2eVar, c2eVar2, c2eVar3, c2eVar4, c2eVar5};
        Companion = new b2e();
        a = ez3.O(2, new opd(9));
    }

    public static c2e valueOf(String str) {
        return (c2e) Enum.valueOf(c2e.class, str);
    }

    public static c2e[] values() {
        return (c2e[]) Z.clone();
    }
}
