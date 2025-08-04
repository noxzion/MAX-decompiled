package defpackage;

/* loaded from: classes.dex */
public final class j61 extends u2 {
    public static final j61 c = new j61(8);

    public final void Z1(Long l, String str, CharSequence charSequence) {
        StringBuilder sb = new StringBuilder(":call-history-info?is_link_call=true");
        j61 j61Var = c;
        if (str != null) {
            j61Var.getClass();
            sb.append("&call_link=".concat(str));
        }
        if (charSequence != null) {
            j61Var.getClass();
            sb.append("&call_title=" + ((Object) charSequence));
        }
        if (l != null) {
            j61Var.getClass();
            sb.append("&call_chat_id=" + l);
        }
        P1().b(sb.toString(), null);
    }

    public final void a2(long j, long j2) {
        P1().b(wn6.k(hr1.k(j, ":chats?id=", "&type=local&message_id="), j2, "&highlight_message=true"), null);
    }
}
