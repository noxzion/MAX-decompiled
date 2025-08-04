package defpackage;

/* loaded from: classes.dex */
public enum rzd implements b37 {
    CAN_WRITE_BINARY_NATIVELY,
    CAN_WRITE_FORMATTED_NUMBERS;

    public final int a = 1 << ordinal();

    rzd() {
    }

    @Override // defpackage.b37
    public final boolean a() {
        return false;
    }

    @Override // defpackage.b37
    public final int b() {
        return this.a;
    }
}
