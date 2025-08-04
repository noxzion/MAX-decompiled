package defpackage;

/* loaded from: classes2.dex */
public final class iva extends u2 {
    public static final iva c = new iva(8);

    public static a34 Z1(long j, long j2, boolean z) {
        StringBuilder sbJ = m4b.j(":chats?id=", j, "&type=", z ? "local" : "server");
        sbJ.append("&message_id=");
        sbJ.append(j2);
        return new a34(sbJ.toString());
    }
}
