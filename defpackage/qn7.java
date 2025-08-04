package defpackage;

/* loaded from: classes.dex */
public enum qn7 implements phb {
    REASON_UNKNOWN(0),
    MESSAGE_TOO_OLD(1),
    CACHE_FULL(2),
    PAYLOAD_TOO_BIG(3),
    MAX_RETRIES_REACHED(4),
    INVALID_PAYLOD(5),
    SERVER_ERROR(6);

    public final int a;

    qn7(int i) {
        this.a = i;
    }

    @Override // defpackage.phb
    public final int a() {
        return this.a;
    }
}
