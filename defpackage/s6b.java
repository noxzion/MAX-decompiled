package defpackage;

/* loaded from: classes2.dex */
public final class s6b extends g34 {
    public static final s6b b;
    public static final c34 c;
    public static final c34 d;
    public static final c34 e;
    public static final c34 f;
    public static final c34 g;
    public static final c34 h;
    public static final c34 i;
    public static final c34 j;

    static {
        s6b s6bVar = new s6b();
        b = s6bVar;
        c = g34.a(s6bVar, ":profile/avatars", new String[]{"id", "type"}, null, 0, 14);
        d = g34.a(s6bVar, ":profile", new String[]{"id", "type"}, null, 0, 14);
        e = g34.a(s6bVar, ":profile/attaches", new String[]{"id"}, null, 0, 14);
        f = g34.a(s6bVar, ":profile/members", new String[]{"id", "type"}, null, 0, 14);
        g = g34.a(s6bVar, ":profile/invite", new String[]{"id"}, null, 0, 14);
        h = g34.a(s6bVar, ":profile/add-admins", new String[]{"chat_id"}, null, 0, 14);
        i = g34.a(s6bVar, ":profile/add-members", new String[]{"chat_id"}, null, 0, 14);
        j = g34.a(s6bVar, ":profile/change-owner", new String[]{"chat_id"}, null, 0, 14);
    }
}
