package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class f62 {
    public static final f62 h;
    public final long a;
    public final List b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;

    static {
        List listAsList = Arrays.asList(c62.a, c62.b, c62.c);
        e62 e62Var = new e62();
        e62Var.a = 0L;
        e62Var.c = 0L;
        e62Var.d = 0L;
        e62Var.b = listAsList;
        e62Var.f = 0L;
        e62Var.g = 0L;
        h = new f62(e62Var);
    }

    public f62(e62 e62Var) {
        this.a = e62Var.a;
        List list = e62Var.b;
        this.b = list != null ? Collections.unmodifiableList(list) : Collections.emptyList();
        this.c = e62Var.c;
        this.d = e62Var.d;
        this.e = e62Var.e;
        this.f = e62Var.f;
        this.g = e62Var.g;
    }

    public final e62 a() {
        e62 e62Var = new e62();
        e62Var.a = this.a;
        e62Var.b = new ArrayList(this.b);
        e62Var.c = this.c;
        e62Var.d = this.d;
        e62Var.e = this.e;
        e62Var.f = this.f;
        e62Var.g = this.g;
        return e62Var;
    }

    public final String toString() throws IOException {
        String string;
        StringBuilder sb = new StringBuilder("ChatSettings{dontDisturbUntil=");
        sb.append(this.a);
        sb.append(", options=");
        List list = this.b;
        if (list == null) {
            string = "[]";
        } else {
            xz6 xz6Var = new xz6(7);
            StringBuilder sb2 = new StringBuilder();
            o23.a0(list, sb2, ",", "[", "]", -1, "...", xz6Var);
            string = sb2.toString();
        }
        sb.append(string);
        sb.append(", lastNotifMark=");
        sb.append(this.c);
        sb.append(", lastNotifMessageId=");
        sb.append(this.d);
        sb.append(", favoriteIndex=");
        sb.append(this.e);
        sb.append(", hideMyLiveLocationPanelBeforeTime=");
        sb.append(this.f);
        sb.append(", hideLiveLocationPanelBeforeTime=");
        return m4b.i(sb, this.g, '}');
    }
}
