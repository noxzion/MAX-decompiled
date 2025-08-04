package defpackage;

/* loaded from: classes2.dex */
public final class b70 extends ibe {
    /* JADX WARN: Illegal instructions before constructor call */
    public b70(int i) {
        short s = 1;
        if (i != 1) {
            s = 2;
            if (i != 2) {
                throw null;
            }
        }
        super("registration_failed", 3, llc.b(new wia("reason", Short.valueOf(s))));
    }
}
