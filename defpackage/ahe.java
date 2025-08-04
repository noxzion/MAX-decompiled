package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ahe {
    public static final /* synthetic */ ahe[] X;
    public static final ahe a;
    public static final ahe b;
    public static final ahe c;
    public static final ahe o;

    static {
        ahe aheVar = new ahe("PHOTO", 0);
        a = aheVar;
        ahe aheVar2 = new ahe("GIF", 1);
        b = aheVar2;
        ahe aheVar3 = new ahe("VIDEO", 2);
        c = aheVar3;
        ahe aheVar4 = new ahe("AUDIO", 3);
        o = aheVar4;
        X = new ahe[]{aheVar, aheVar2, aheVar3, aheVar4};
    }

    public static ahe valueOf(String str) {
        return (ahe) Enum.valueOf(ahe.class, str);
    }

    public static ahe[] values() {
        return (ahe[]) X.clone();
    }
}
