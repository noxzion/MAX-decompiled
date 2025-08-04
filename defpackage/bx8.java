package defpackage;

import java.io.IOException;
import java.util.List;

/* loaded from: classes2.dex */
public final class bx8 extends u2 {
    public static final bx8 c = new bx8(8);

    public static a34 Z1(List list, boolean z) throws IOException {
        return new a34(":chats/forward?messages_ids=" + o23.c0(list, ",", null, null, null, 62) + "&show_ext_sharing=" + z);
    }

    public static a34 b2(long j, long j2, String str, ak4 ak4Var) {
        int iOrdinal = ak4Var.ordinal();
        StringBuilder sbK = hr1.k(j, ":dialogs/share-media?msg_id=", "&attach_id=");
        sbK.append(j2);
        sbK.append("&local_attach_id=");
        sbK.append(str);
        sbK.append("&cause_ordinal=");
        sbK.append(iOrdinal);
        return new a34(sbK.toString());
    }

    public static a34 c2(long j, bff bffVar, Long l, String str) {
        StringBuilder sb = new StringBuilder();
        StringBuilder sbK = hr1.k(j, ":webapp:root?bot_id=", "&entry_point=");
        sbK.append(bffVar.a);
        sb.append(sbK.toString());
        sb.append("&chat_id=" + l);
        if (str != null) {
            sb.append("&start_param=".concat(str));
        }
        return new a34(sb.toString());
    }

    public final a34 a2(long j) {
        return new a34(us8.j(j, ":chats?id=", "&type=local"));
    }
}
