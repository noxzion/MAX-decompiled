package defpackage;

/* loaded from: classes2.dex */
public enum bt {
    UNKNOWN("UNKNOWN"),
    /* JADX INFO: Fake field, exist only in values array */
    ADDED("ADDED"),
    /* JADX INFO: Fake field, exist only in values array */
    REMOVED("REMOVED"),
    /* JADX INFO: Fake field, exist only in values array */
    MOVED("MOVED"),
    UPDATED("UPDATED"),
    /* JADX INFO: Fake field, exist only in values array */
    LIST_UPDATED("LIST_UPDATED");

    public static final bt[] o = values();
    public final String a;

    bt(String str) {
        this.a = str;
    }
}
