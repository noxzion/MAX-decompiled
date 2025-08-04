package defpackage;

/* loaded from: classes2.dex */
public enum t14 {
    DISABLED(0),
    /* JADX INFO: Fake field, exist only in values array */
    LOGS(1),
    FILE_LOGS(2),
    DEV_OPTIONS_MENU(3);

    public static final t14[] X = values();
    public final int a;

    t14(int i) {
        this.a = i;
    }

    public static t14 a(int i) {
        for (t14 t14Var : X) {
            if (t14Var.a == i) {
                return t14Var;
            }
        }
        return DISABLED;
    }
}
