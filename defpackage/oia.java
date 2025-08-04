package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class oia {
    public static final /* synthetic */ oia[] X;
    public static final oia a;
    public static final oia b;
    public static final oia c;
    public static final oia o;

    static {
        oia oiaVar = new oia("Loading", 0);
        a = oiaVar;
        oia oiaVar2 = new oia("PartialSuccess", 1);
        b = oiaVar2;
        oia oiaVar3 = new oia("Success", 2);
        c = oiaVar3;
        oia oiaVar4 = new oia("Error", 3);
        o = oiaVar4;
        X = new oia[]{oiaVar, oiaVar2, oiaVar3, oiaVar4};
    }

    public static oia valueOf(String str) {
        return (oia) Enum.valueOf(oia.class, str);
    }

    public static oia[] values() {
        return (oia[]) X.clone();
    }
}
