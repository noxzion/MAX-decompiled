package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class gze {
    public final Boolean a;
    public final Long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final Boolean h;
    public final Integer i;
    public final Integer j;
    public final Integer k;
    public final Boolean l;
    public final Boolean m;
    public final Boolean n;
    public final int o;
    public final int p;
    public final fze q;
    public final int r;
    public final int s;
    public final Boolean t;
    public final Boolean u;
    public final int v;

    public gze(eze ezeVar) {
        this.a = ezeVar.a;
        this.b = ezeVar.b;
        this.c = ezeVar.c;
        this.d = ezeVar.d;
        this.e = ezeVar.e;
        this.f = ezeVar.f;
        this.g = ezeVar.g;
        this.h = ezeVar.h;
        this.i = ezeVar.i;
        this.j = ezeVar.j;
        this.k = ezeVar.k;
        this.l = ezeVar.l;
        this.m = ezeVar.m;
        this.n = ezeVar.n;
        this.o = ezeVar.o;
        this.p = ezeVar.p;
        this.q = ezeVar.q;
        this.r = ezeVar.r;
        this.s = ezeVar.s;
        this.t = ezeVar.t;
        this.u = ezeVar.u;
        this.v = ezeVar.v;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gze.class != obj.getClass()) {
            return false;
        }
        gze gzeVar = (gze) obj;
        return Objects.equals(this.a, gzeVar.a) && Objects.equals(this.b, gzeVar.b) && Objects.equals(this.c, gzeVar.c) && Objects.equals(this.d, gzeVar.d) && Objects.equals(this.e, gzeVar.e) && Objects.equals(this.f, gzeVar.f) && Objects.equals(this.g, gzeVar.g) && Objects.equals(this.h, gzeVar.h) && Objects.equals(this.i, gzeVar.i) && Objects.equals(this.j, gzeVar.j) && Objects.equals(this.k, gzeVar.k) && Objects.equals(this.l, gzeVar.l) && Objects.equals(this.m, gzeVar.m) && Objects.equals(this.n, gzeVar.n) && this.o == gzeVar.o && this.p == gzeVar.p && this.q == gzeVar.q && this.r == gzeVar.r && this.s == gzeVar.s && Objects.equals(this.t, gzeVar.t) && Objects.equals(this.u, gzeVar.u) && this.v == gzeVar.v;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, hr1.a(this.o), hr1.a(this.p), this.q, hr1.a(this.r), hr1.a(this.s), this.t, this.u, hr1.a(this.v));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserSettings{pushNewContacts=");
        sb.append(this.a);
        sb.append(", dontDustirbUntil=");
        sb.append(this.b);
        sb.append(", dialogsPushNotification='");
        sb.append(this.c);
        sb.append("', chatsPushNotification='");
        sb.append(this.d);
        sb.append("', pushSound='");
        sb.append(this.e);
        sb.append("', dialogsPushSound='");
        sb.append(this.f);
        sb.append("', chatsPushSound='");
        sb.append(this.g);
        sb.append("', hiddenOnline=");
        sb.append(this.h);
        sb.append(", led=");
        sb.append(this.i);
        sb.append(", dialogsLed=");
        sb.append(this.j);
        sb.append(", chatsLed=");
        sb.append(this.k);
        sb.append(", vibration=");
        sb.append(this.l);
        sb.append(", dialogsVibration=");
        sb.append(this.m);
        sb.append(", chatsVibration=");
        sb.append(this.n);
        sb.append(", chatsInvite=");
        sb.append(sxe.t(this.o));
        sb.append(", incomingCall=");
        sb.append(sxe.t(this.p));
        sb.append(", inactiveTtl=");
        sb.append(this.q);
        sb.append(", groupChatCallNotificationStatus=");
        int i = this.r;
        sb.append(i != 1 ? i != 2 ? "null" : "OFF" : "ON");
        sb.append(", suggestStickersStatus=");
        int i2 = this.s;
        sb.append(i2 != 1 ? i2 != 2 ? "null" : "OFF" : "ON");
        sb.append(", audioTranscriptionEnabled=");
        sb.append(this.t);
        sb.append(", safeMode=");
        sb.append(this.u);
        sb.append(", searchByPhone=");
        sb.append(sxe.t(this.v));
        sb.append("}");
        return sb.toString();
    }
}
