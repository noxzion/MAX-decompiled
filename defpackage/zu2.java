package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes.dex */
public final class zu2 extends u2 {
    public static final zu2 c = new zu2(8);

    public static Uri Z1(zu2 zu2Var, long j, String str, Long l, Long l2, List list, String str2, Boolean bool, boolean z, int i) {
        Long l3 = (i & 4) != 0 ? null : l;
        Long l4 = (i & 8) != 0 ? null : l2;
        List list2 = (i & 16) != 0 ? null : list;
        String str3 = (i & 32) != 0 ? null : str2;
        Boolean bool2 = (i & 128) == 0 ? bool : null;
        boolean z2 = (i & 256) != 0 ? false : z;
        zu2Var.getClass();
        mn mnVar = new mn(12);
        mnVar.b = ":chats";
        mnVar.T(Long.valueOf(j), "id");
        mnVar.T(str, "type");
        if (z2) {
            mnVar.T(Boolean.TRUE, "no_anim");
        }
        if (l3 != null) {
            mnVar.T(Long.valueOf(l3.longValue()), "message_id");
        }
        if (l4 != null) {
            mnVar.T(Long.valueOf(l4.longValue()), "load_mark");
        }
        if (list2 != null) {
            ((ArrayList) mnVar.c).add("highlights=".concat(o23.c0(list2, ",", null, null, null, 62)));
        }
        if (str3 != null) {
            mnVar.T(str3, ApiProtocol.PARAM_PAYLOAD);
        }
        if (bool2 != null) {
            mnVar.T(bool2, "open_search_field");
        }
        return mnVar.u();
    }

    public static void b2(zu2 zu2Var, long j, String str, Long l, Long l2, List list, String str2, int i) {
        Long l3 = (i & 4) != 0 ? null : l;
        Long l4 = (i & 8) != 0 ? null : l2;
        List list2 = (i & 16) != 0 ? null : list;
        String str3 = (i & 32) != 0 ? null : str2;
        zu2Var.getClass();
        zu2Var.P1().c(Z1(zu2Var, j, str, l3, l4, list2, str3, null, false, 320), null);
    }

    public static a34 c2(zu2 zu2Var, long j, bff bffVar, String str, int i, int i2) {
        if ((i2 & 4) != 0) {
            str = null;
        }
        if ((i2 & 8) != 0) {
            i = 0;
        }
        zu2Var.getClass();
        StringBuilder sb = new StringBuilder(":webapp:root?bot_id=");
        sb.append(j);
        sb.append("&entry_point=");
        sb.append(bffVar.a);
        if (i != 0) {
            sb.append("&request_code=");
            sb.append(i);
        }
        if (str != null && str.length() != 0) {
            sb.append("&start_param=");
            sb.append(str);
        }
        return new a34(sb.toString());
    }

    public final a34 a2(long j) {
        return new a34(us8.j(j, ":chats?id=", "&type=local"));
    }
}
