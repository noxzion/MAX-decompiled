package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class vn5 implements of3 {
    public static final vn5 a;
    public static final /* synthetic */ vn5[] b;

    static {
        vn5 vn5Var = new vn5("INSTANCE", 0);
        a = vn5Var;
        b = new vn5[]{vn5Var};
    }

    public static vn5 valueOf(String str) {
        return (vn5) Enum.valueOf(vn5.class, str);
    }

    public static vn5[] values() {
        return (vn5[]) b.clone();
    }

    @Override // defpackage.of3
    public final void accept(Object obj) {
        ((d1e) obj).i(Long.MAX_VALUE);
    }
}
